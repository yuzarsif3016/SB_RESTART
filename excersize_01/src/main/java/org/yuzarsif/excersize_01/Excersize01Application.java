package org.yuzarsif.excersize_01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Excersize01Application {

    public static void main(String[] args) {
        ApplicationContext container = SpringApplication.run(Excersize01Application.class, args);
        NotificationManager manager = container.getBean(NotificationManager.class);
        manager.sendNotification("Hey You got a mail");
    }

}
