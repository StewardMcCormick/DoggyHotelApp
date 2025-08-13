package com.mccormick.bookingmanagementservice.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class LoggingAspect {

	@Pointcut("execution(public com.mccormick.bookingmanagementservice.*.* *(..))")
	public void publicMethod() {}

	@Pointcut("within(com.mccormick.bookingmanagementservice.service.*)")
	public void serviceMethod() {}

	@Pointcut("within(com.mccormick.bookingmanagementservice.controller.*)")
	public void controllerMethod() {}

	@Pointcut("within(com.mccormick.bookingmanagementservice.*)")
	public void anyMethod() {}

	@Around("serviceMethod() && publicMethod()")
	public Object aroundServicePublicMethod(ProceedingJoinPoint pjp) throws Throwable {
		String methodName = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();
		log.info("Method {} called with args {}", methodName, Arrays.toString(args));

		long startTime = System.currentTimeMillis();
		Object result = pjp.proceed();
		long endTime = System.currentTimeMillis();

		log.info("Exit method {}, execution time: {} ms", methodName, endTime - startTime);
		log.info("Method {} execution result: {}", methodName, result);

		return result;
	}

	@Around("controllerMethod()")
	public Object aroundControllerMethod(ProceedingJoinPoint pjp) throws Throwable {
		String signature = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();
		ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

		assert attributes != null;
		HttpServletRequest request = attributes.getRequest();
		log.info("NEW REQUEST: controller: {}, on address: {}, IP: {}, HTTP Method: {}",
				signature, request.getRequestURI(), request.getRemoteHost(),
				request.getMethod());
		log.info("With params: {}", Arrays.toString(args));

		return pjp.proceed(args);
	}

	@AfterThrowing(value = "publicMethod()", throwing = "ex")
	public void afterThrowing(JoinPoint jp, Exception ex) {
		log.error("error");
	}
}
