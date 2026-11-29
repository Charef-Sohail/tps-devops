package com.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class LoggingAspect {

    @Around("execution(* *(..)) && @annotation(com.enset.aspects.Log)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String signature = joinPoint.getSignature().toShortString();
        long start = System.nanoTime();

        Object result = joinPoint.proceed();

        long durationMicros = (System.nanoTime() - start) / 1_000;
        System.out.println("[AOP @Log] Méthode : " + signature + " | Durée : " + durationMicros + " µs");
        return result;
    }
}