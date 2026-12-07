package org.example;

import org.springframework.aop.framework.ProxyFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {
        ApplicationContext x = new AnnotationConfigApplicationContext(AppConfig.class);
       InventoryService service =  x.getBean(InventoryService.class);

       ProxyFactory factory =  new ProxyFactory(service);
       factory.addAdvice(new BeforeMethod());


       InventoryService proxy = (InventoryService) factory.getProxy();
       proxy.checkStock("ss");



    }
}