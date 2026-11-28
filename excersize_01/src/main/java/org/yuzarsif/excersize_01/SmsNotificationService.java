package org.yuzarsif.excersize_01;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String msg) {
        System.out.println("Sending sms " + msg);
    }
}
