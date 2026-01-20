package com.slot.admindoctor.messaging;

import com.slot.admindoctor.event.SlotNotificationEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class SlotNotificationListener {

    @RabbitListener(queues = "slot.notification.queue")
    public void receiveNotification(String message) {
        System.out.println("📩 Doctor received async message:");
        System.out.println(message);
    }
}