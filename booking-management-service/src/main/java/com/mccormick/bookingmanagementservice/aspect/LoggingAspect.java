package com.mccormick.bookingmanagementservice.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class LoggingAspect {

	@Pointcut("execution(public * *(..))")
	public void publicMethod() {}

	@Pointcut("within(com.mccormick.bookingmanagementservice.service.*)")
	public void serviceMethod() {}

	@Around("serviceMethod() && publicMethod()")
	public Object aroundServicePublicMethod(ProceedingJoinPoint pjp) throws Throwable {
		String methodName = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();
		log.info("Method {} called with args {}", methodName, Arrays.toString(args));

		long startTime = System.currentTimeMillis();
		Object result = pjp.proceed();
		long endTime = System.currentTimeMillis();

		log.info("Exit method {}, execution time: {}", methodName, endTime - startTime);
		log.info("Method {} execution result: {}", methodName, result);

		return result;
	}

	@AfterThrowing(value = "serviceMethod() && publicMethod()", throwing = "ex")
	public void afterThrowingServiceMethod(JoinPoint jp, Exception ex) {
		String methodName = jp.getSignature().toShortString();
		String exceptionMessage = ex.getMessage();
		log.error("Method {} threw an exception: {}", methodName, exceptionMessage);
	}
}
