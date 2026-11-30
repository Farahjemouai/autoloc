package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    // @Around : intercepte toutes les méthodes du package service
    @Around("execution(* tn.esprit.autoloc.services.impl.*.*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        long startTime = System.currentTimeMillis();

        // Exécuter la méthode
        Object result = joinPoint.proceed();

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        logger.info("Temps d'exécution de {} : {} ms", methodName, duration);

        // Signaler si le temps dépasse 1000 ms
        if (duration > 1000) {
            logger.warn("ATTENTION : La méthode {} a dépassé 1000 ms ! ({}ms)", methodName, duration);
        }

        return result;
    }
}
