package org.example;

import org.springframework.aop.ThrowsAdvice;
import java.lang.reflect.Method;

public class ThrowsMethod implements ThrowsAdvice {

    public void afterThrowing(Method method, Object[] args, Object target, IllegalStateException ex) {
        System.out.println("Exception in: " + method.getName());
        System.out.println("Exception: " + ex.getMessage());
    }
}
