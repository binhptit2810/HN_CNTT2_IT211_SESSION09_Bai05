package com.attraction.session09_bai05.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Aspect
@Component
@Slf4j
public class SystemFailureMonitorAspect {

    @AfterThrowing(
            pointcut = "execution(* com.attraction.session09_bai05.service.OrderService.*(..))",
            throwing = "e"
    )
    public void monitorSystemFailure(Exception e) {

        String requestId = UUID.randomUUID().toString();

        try {

            MDC.put("requestId", requestId);

            log.error(
                    "Hệ thống gặp lỗi nghiêm trọng: {}",
                    e.getMessage(),
                    e
            );

        } finally {

            MDC.clear();

        }

    }

}