package org.example;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;

public class AroundMethod implements MethodInterceptor {

    @Override
    public Object invoke(MethodInvocation invocation) throws Throwable {

        long start = System.currentTimeMillis();

        try {
            System.out.println("Around Before: " + invocation.getMethod().getName());
            return invocation.proceed();
        } finally {
            long end = System.currentTimeMillis();
            System.out.println("Around After: " + invocation.getMethod().getName());
            System.out.println("Execution Time: " + (end - start) + " ms");
        }
    }
}
