package com.tecsup.evaluacion02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Before("execution(* com.tecsup.evaluacion02.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        logger.info("Inicio de ejecución: " + joinPoint.getSignature().getName());
    }

    @After("execution(* com.tecsup.evaluacion02.service.*.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        logger.info("Finalización de ejecución: " + joinPoint.getSignature().getName());
    }
}
