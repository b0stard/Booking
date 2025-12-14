package com.example.demo.outbox;

import com.example.demo.model.OutboxMessage;
import com.example.demo.repository.OutboxRepository;
import jakarta.transaction.Transactional;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OutboxPublisher {
    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    public OutboxPublisher(OutboxRepository outboxRepository,
                           KafkaTemplate<String, String> kafkaTemplate) {
        this.outboxRepository = outboxRepository;
        this.kafkaTemplate = kafkaTemplate;
    }
    @Transactional
    public void publishPendingEvents() {
        List<OutboxMessage> pendingMessages = outboxRepository.findByProcessedFalse();
        if (pendingMessages.isEmpty()) {
            return;
        }
        for (OutboxMessage message : pendingMessages) {
            kafkaTemplate.send(message.getEventType(), message.getPayload());
            message.setProcessed(true);
        }
        outboxRepository.saveAll(pendingMessages);
    }
}
