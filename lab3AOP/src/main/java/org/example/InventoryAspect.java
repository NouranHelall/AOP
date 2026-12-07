package org.example;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class InventoryAspect {

    // @Before("execution(* org.example.InventoryService.*(..))")
    // public void before() {
    //     System.out.println("Before Method");
    // }

    // @AfterReturning(
    //         pointcut = "execution(* org.example.InventoryService.*(..))",
    //         returning = "result"
    // )
    // public void afterReturning(Object result) {
    //     System.out.println("After Returning: " + result);
    // }

    // @AfterThrowing(
    //         pointcut = "execution(* org.example.InventoryService.*(..))",
    //         throwing = "ex"
    // )
    // public void afterThrowing(Exception ex) {
    //     System.out.println("After Throwing: " + ex.getMessage());
    // }

    // @After("execution(* org.example.InventoryService.*(..))")
    // public void after() {
    //     System.out.println("After Method");
    // }

    @Around("execution(* org.example.InventoryService.*(..))")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {

        System.out.println("Before Method");

        try {
            Object result = joinPoint.proceed();

            System.out.println("After Returning: " + result);

            return result;

        } catch (Exception ex) {

            System.out.println("After Throwing: " + ex.getMessage());

            throw ex;

        } finally {

            System.out.println("After Method");

        }
    }
}
