package com.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
public class SecurityAspect {

    @Pointcut("execution(* com.enset.core.NeuralNetwork.train(..)) || execution(* com.enset.core.NeuralNetwork.fit(..))")
    public void securedOperations() {}

    @Around("securedOperations()")
    public Object checkAuthorization(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        System.out.println("[AOP Security] Vérification des droits pour " + methodName + "() | Utilisateur : " + SecurityContext.getUsername());

        if (SecurityContext.hasRole("ADMIN")) {
            System.out.println("[AOP Security] Accès autorisé.");
            return joinPoint.proceed();
        } else {
            throw new SecurityException("[AOP Security] Accès refusé : le rôle ADMIN est requis pour appeler " + methodName + "().");
        }
    }
}