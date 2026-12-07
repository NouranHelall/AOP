package org.example;

import org.springframework.aop.framework.ProxyFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public InventoryServiceImpl inventoryServiceImpl() {
        return new InventoryServiceImpl();
    }

    @Bean
    public BeforeMethod beforeMethod() {
        return new BeforeMethod();
    }

    @Bean
    public AfterMethod afterMethod() {
        return new AfterMethod();
    }

    @Bean
    public ThrowsMethod throwsMethod() {
        return new ThrowsMethod();
    }

    @Bean
    public AroundMethod aroundMethod() {
        return new AroundMethod();
    }

    @Bean(name = "inventoryService")
    public ProxyFactoryBean inventoryService(InventoryServiceImpl target) {

        ProxyFactoryBean factory = new ProxyFactoryBean();

        factory.setTarget(target);
        factory.setInterfaces(InventoryService.class);

        factory.setInterceptorNames(
                "beforeMethod",
                "afterMethod",
                "throwsMethod",
                "aroundMethod"
        );

        return factory;
    }
}
