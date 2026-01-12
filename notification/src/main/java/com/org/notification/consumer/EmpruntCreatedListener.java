package com.org.notification.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.org.notification.events.EmpruntCreatedEvent;

@Component
public class EmpruntCreatedListener {
    private static final Logger log = LoggerFactory.getLogger(EmpruntCreatedListener.class);

    @KafkaListener(topics = "${app.kafka.topic.emprunt-created}", groupId = "notification-service",
            containerFactory = "kafkaListenerContainerFactory")
    public void onEmpruntCreated(EmpruntCreatedEvent event) {
        log.info("[Notification] Emprunt created: id={}, userId={}, bookId={}, type={}, ts={}",
                event.getEmpruntId(), event.getUserId(), event.getBookId(), event.getEventType(), event.getTimestamp());
    }
}
