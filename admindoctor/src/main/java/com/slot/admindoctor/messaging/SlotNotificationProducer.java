package com.slot.admindoctor.messaging;

import com.slot.admindoctor.config.RabbitMQInfraConfig;
import com.slot.admindoctor.event.SlotNotificationEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;



import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class SlotNotificationProducer {

    private final RabbitTemplate rabbitTemplate;

    public SlotNotificationProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendNotification(String message) {
        rabbitTemplate.convertAndSend(
                "slot.exchange",
                "slot.notification.key",
                message
        );
        System.out.println("📨 Notification sent: " + message);
    }
}