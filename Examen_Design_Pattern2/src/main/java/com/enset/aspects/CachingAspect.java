package com.enset.aspects;

import com.enset.model.Agent;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.util.HashMap;
import java.util.Map;

@Aspect
public class CachingAspect {

    private final Map<String, Object> cache = new HashMap<>();

    @Around("execution(* *(..)) && @annotation(com.enset.aspects.Cachable)")
    public Object manageCache(ProceedingJoinPoint joinPoint) throws Throwable {
        String key = buildKey(joinPoint.getTarget(), joinPoint.getSignature().getName());

        if (cache.containsKey(key)) {
            System.out.println("[AOP @Cachable] CACHE HIT pour " + key);
            return cache.get(key);
        }

        System.out.println("[AOP @Cachable] CACHE MISS pour " + key + " -> Calcul en cours...");
        Object result = joinPoint.proceed();
        cache.put(key, result);
        return result;
    }

    @After("execution(* com.enset.model.Agent.addTransaction(..))")
    public void invalidateCache(JoinPoint joinPoint) {
        String key = buildKey(joinPoint.getTarget(), "getMaxTransaction");
        if (cache.remove(key) != null) {
            System.out.println("[AOP @Cachable] Cache invalidé pour " + key + " (nouvelle transaction ajoutée)");
        }
    }

    private String buildKey(Object target, String methodName) {
        String targetId = (target instanceof Agent agent) ? agent.getNom() : String.valueOf(System.identityHashCode(target));
        return targetId + "::" + methodName;
    }
}