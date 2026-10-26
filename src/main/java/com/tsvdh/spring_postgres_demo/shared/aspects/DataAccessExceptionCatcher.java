package com.tsvdh.spring_postgres_demo.shared.aspects;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.Optional;

@Slf4j
@Aspect
@Component
public class DataAccessExceptionCatcher {

    @Around("execution(java.util.Optional com.tsvdh.spring_postgres_demo.*.service.*.*(..))")
    public Optional<?> catchAndReturnOptional(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            Object obj = joinPoint.proceed();
            if (obj instanceof Optional<?>)
                return (Optional<?>) obj;
            throw new RuntimeException("Method did not return 'Optional'");
        }
        catch (DataAccessException e) {
            log.warn(e.getMessage(), e);
            return Optional.empty();
        }
    }

    @Around("execution(Boolean com.tsvdh.spring_postgres_demo.*.service.*.*(..))")
    public boolean catchAndReturnBool(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            Object obj = joinPoint.proceed();
            if (obj instanceof Boolean)
                return (Boolean) obj;
            throw new RuntimeException("Method did not return 'Boolean'");
        }
        catch (DataAccessException e) {
            log.warn(e.getMessage(), e);
            return false;
        }
    }

    @Around("execution(java.util.Collection com.tsvdh.spring_postgres_demo.*.service.*.*(..))")
    public Collection<?> catchAndReturnCollection(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            Object obj = joinPoint.proceed();
            if (obj instanceof Collection<?>)
                return (Collection<?>) obj;
            throw new RuntimeException("Method did not return 'Collection'");
        }
        catch (DataAccessException e) {
            log.warn(e.getMessage(), e);
            return Collections.emptyList();
        }
    }
}
