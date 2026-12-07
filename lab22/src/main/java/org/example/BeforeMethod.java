
package org.example;

import org.springframework.aop.MethodBeforeAdvice;
import java.lang.reflect.Method;
import java.util.Arrays;

public class BeforeMethod implements MethodBeforeAdvice {

    @Override
    public void before(Method method, Object[] args, Object target) throws Throwable {
        System.out.println("Before: " + method.getName());
        System.out.println("Arguments: " + Arrays.toString(args));
    }
}
