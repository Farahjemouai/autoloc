package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // @Before : s'exécute avant chaque méthode de la couche service
    @Before("execution(* tn.esprit.autoloc.services.impl.*.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();
        logger.info("==> Appel de la méthode : {}", methodName);
        logger.info("==> Paramètres : {}", Arrays.toString(args));
    }

    // @After : s'exécute après chaque méthode de la couche service
    @After("execution(* tn.esprit.autoloc.services.impl.*.*(..))")
    public void logAfterMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info("<== Fin d'exécution de la méthode : {}", methodName);
    }
}
