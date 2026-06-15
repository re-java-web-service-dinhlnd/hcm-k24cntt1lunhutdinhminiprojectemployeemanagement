package com.re.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.re.controller.*.*(..))")
    public void logBeforeAllMethodInController(JoinPoint joinPoint){
        log.info("Phương thức được gọi: {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(value = "execution(* com.re.service.*.*(..))", returning = "result")
    public void logAfterReturnMethodInService(JoinPoint joinPoint, Object result){
        log.info("Phương thức thực thi: {}", joinPoint.getSignature().getName());

        log.info("Kết quả trả về: {}", result != null ? result.toString() : null);
    }

    @Around("execution(* com.re.controller.*.*(..))")
    public Object logAroundAllMethodInController(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = proceedingJoinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        log.info("Thời gian thực thi phương thức {} là: {}", proceedingJoinPoint.getSignature().getName(), executionTime);

        return result;
    }
}
