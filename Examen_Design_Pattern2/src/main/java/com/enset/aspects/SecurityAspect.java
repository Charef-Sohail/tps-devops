package com.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.util.Arrays;

@Aspect
public class SecurityAspect {

    @Around("execution(* *(..)) && @annotation(securedBy)")
    public Object secure(ProceedingJoinPoint joinPoint, SecuredBy securedBy) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        String[] requiredRoles = securedBy.roles();

        if (!SecurityContext.isAuthenticated()) {
            throw new SecurityException("[AOP @SecuredBy] Accès refusé à " + methodName
                    + " : utilisateur non authentifié.");
        }

        boolean authorized = Arrays.stream(requiredRoles).anyMatch(SecurityContext::hasRole);
        if (!authorized) {
            throw new SecurityException("[AOP @SecuredBy] Accès refusé à " + methodName
                    + " pour '" + SecurityContext.getUsername()
                    + "' | Rôles requis : " + Arrays.toString(requiredRoles));
        }

        System.out.println("[AOP @SecuredBy] Accès autorisé à " + methodName
                + " pour '" + SecurityContext.getUsername() + "'");
        return joinPoint.proceed();
    }
}