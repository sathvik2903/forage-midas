package com.jpmc.midascore.foundation;

import com.jpmc.midascore.entity.Incentive;
import com.jpmc.midascore.entity.Transaction;
import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.repository.TransactionRecordRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TransactionListener {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRecordRepository transactionRecordRepository;

    @Autowired
    private RestTemplate restTemplate;

    @KafkaListener(
            topics = "${general.kafka-topic}",
            groupId = "midas-core-group"
    )
    public void listen(String message) {
        System.out.println("Received raw message: " + message);

        // Parse the message
        String[] parts = message.split(",");
        Long senderId = Long.parseLong(parts[0].trim());
        Long recipientId = Long.parseLong(parts[1].trim());
        Float amount = Float.parseFloat(parts[2].trim());

        // Validate and process transaction
        processTransaction(senderId, recipientId, amount);
    }

    private void processTransaction(Long senderId, Long recipientId, Float amount) {
        // Fetch sender and recipient from database
        UserRecord sender = userRepository.findById(senderId).orElse(null);
        UserRecord recipient = userRepository.findById(recipientId).orElse(null);

        // Validation
        if (sender == null || recipient == null) {
            System.out.println("Invalid sender or recipient. Transaction discarded.");
            return;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient balance. Transaction discarded.");
            return;
        }

        // Call Incentive API
        Transaction transaction = new Transaction(senderId, recipientId, amount);
        Incentive incentive = callIncentiveAPI(transaction);
        Float incentiveAmount = (incentive != null && incentive.getAmount() != null) ? incentive.getAmount() : 0.0f;

        // Process valid transaction
        sender.setBalance(sender.getBalance() - amount);
        recipient.setBalance(recipient.getBalance() + amount + incentiveAmount);  // Add incentive to recipient

        // Save updated balances
        userRepository.save(sender);
        userRepository.save(recipient);

        // Record transaction with incentive
        TransactionRecord record = new TransactionRecord(sender, recipient, amount, incentiveAmount);
        transactionRecordRepository.save(record);

        System.out.println("Transaction processed successfully. Incentive: " + incentiveAmount);
    }

    private Incentive callIncentiveAPI(Transaction transaction) {
        try {
            String url = "http://localhost:8080/incentive";
            Incentive incentive = restTemplate.postForObject(url, transaction, Incentive.class);
            return incentive;
        } catch (Exception e) {
            System.out.println("Error calling incentive API: " + e.getMessage());
            return null;
        }
    }
}
