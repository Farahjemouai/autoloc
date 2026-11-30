package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    // @AfterThrowing : intercepte toutes les exceptions du package service
    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.services.impl.*.*(..))",
            throwing = "exception"
    )
    public void handleException(JoinPoint joinPoint, Exception exception) {
        String methodName = joinPoint.getSignature().getName();
        logger.error("Exception dans la méthode : {}", methodName);
        logger.error("Type de l'exception : {}", exception.getClass().getName());
        logger.error("Message d'erreur : {}", exception.getMessage());
    }
}
