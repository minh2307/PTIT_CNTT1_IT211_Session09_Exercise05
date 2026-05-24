package com.example.ss09ex05.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
public class SystemFailureMonitorAspect {
    private static final Logger log = LoggerFactory.getLogger(SystemFailureMonitorAspect.class);

    @AfterThrowing(pointcut = "execution(* com.example.ss09ex05.service.OrderService.*(..))")
    public void monitorSystemFailure(JoinPoint joinPoint, Throwable ex) {
        try {
            MDC.put("requestId", UUID.randomUUID().toString());
            
            log.error("[TRẠM GÁC LỖI AOP] Lỗi nghiêm trọng xảy ra tại: {} - Chi tiết: {}", 
                      joinPoint.getSignature().toShortString(), 
                      ex.getMessage(), 
                      ex);
        } finally {
            MDC.clear();
        }
    }
}
