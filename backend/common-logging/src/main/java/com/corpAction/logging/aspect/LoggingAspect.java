package com.corpAction.logging.aspect;

import com.corpAction.logging.annotation.LogExecution;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
public class LoggingAspect {

    @Around("@annotation(com.corpAction.logging.annotation.LogExecution)")
    public Object logExecution(ProceedingJoinPoint joinPoint) throws Throwable {

        Logger logger = LoggerFactory.getLogger(
                joinPoint.getTarget().getClass()
        );

        String methodName = joinPoint.getSignature().getName();

        long startTime = System.currentTimeMillis();

        logger.info("Method {} started", methodName);

        try {

            Object result = joinPoint.proceed();

            long executionTime = System.currentTimeMillis() - startTime;

            logger.info(
                    "Method {} completed successfully in {} ms",
                    methodName,
                    executionTime
            );

            return result;

        } catch (Throwable exception) {

            long executionTime = System.currentTimeMillis() - startTime;

            logger.error(
                    "Method {} failed after {} ms",
                    methodName,
                    executionTime,
                    exception
            );

            throw exception;
        }
    }
}