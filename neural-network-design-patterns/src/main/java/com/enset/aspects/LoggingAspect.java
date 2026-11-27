package com.enset.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;

import java.io.File;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

@Aspect
public class LoggingAspect {

    private static final Logger logger = Logger.getLogger(LoggingAspect.class.getName());

    static {
        try {
            File logDir = new File("logs");
            if (!logDir.exists()) {
                logDir.mkdirs();
            }
            // true = mode append (ajoute à la suite sans écraser les anciens logs)
            FileHandler fileHandler = new FileHandler("logs/neural-network.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            // Optionnel : passe à false si tu ne veux plus afficher ces logs dans la console
            logger.setUseParentHandlers(true);
        } catch (IOException e) {
            System.err.println("Impossible d'initialiser le fichier de logs : " + e.getMessage());
        }
    }

    // Cible uniquement les opérations clés (exclut les getters/setters répétitifs)
    @Pointcut("execution(* com.enset.core.NeuralNetwork.train(..)) || " +
            "execution(* com.enset.core.NeuralNetwork.fit(..)) || " +
            "execution(* com.enset.core.NeuralNetwork.predict(..)) || " +
            "execution(* com.enset.core.NeuralNetwork.clone(..)) || " +
            "execution(* com.enset.core.NeuralNetwork.setState(..)) || " +
            "execution(* com.enset.core.Layer+.process(..))")
    public void importantOperations() {}

    @Around("importantOperations()")
    public Object logMethodCall(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().toShortString();
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long duration = System.currentTimeMillis() - start;
        logger.info("AOP Log - Exécution de " + methodName + " | Durée : " + duration + " ms");
        return result;
    }
}