package org.yuzarsif.excersize_01;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class EmailNotificationService implements NotificationService {
    @Override
    public void send(String msg) {
        System.out.println("sending email " + msg);
    }
}
