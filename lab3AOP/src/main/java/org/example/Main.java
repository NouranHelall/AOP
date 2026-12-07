package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        InventoryService service =
                context.getBean(InventoryService.class);

        service.checkStock("A101");

        try {
            service.reserveStock("A101", 150);
        } catch (IllegalStateException e) {
            System.out.println("Exception caught");
        }
    }
}
