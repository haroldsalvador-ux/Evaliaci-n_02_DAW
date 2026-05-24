package com.tecsup.evaluacion02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ErrorAspect {
    private static final Logger logger = LoggerFactory.getLogger(ErrorAspect.class);

    @AfterThrowing(pointcut = "execution(* com.tecsup.evaluacion02.service.*.*(..))", throwing = "ex")
    public void logError(JoinPoint joinPoint, Exception ex) {
        logger.error("Error en el método: " + joinPoint.getSignature().getName() + " - Mensaje: " + ex.getMessage());
    }
}
