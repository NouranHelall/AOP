package org.example;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Aspect
@Component
public class CacheAspect {

    private Map<String, Object> cache = new HashMap<>();

    @Around("@annotation(org.example.Cacheable)")
    public Object cache(ProceedingJoinPoint joinPoint) throws Throwable {

        String key = joinPoint.getSignature().toString()
                + java.util.Arrays.toString(joinPoint.getArgs());

        if (cache.containsKey(key)) {
            System.out.println("Returning From Cache");
            return cache.get(key);
        }

        Object result = joinPoint.proceed();

        cache.put(key, result);

        System.out.println("Saving In Cache");

        return result;
    }
}
