package com.mccormick.bookingservice.aspect;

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

@Aspect
@Component
@Slf4j
public class LoggingAspect {

	@Pointcut("execution(public com.mccormick.bookingservice.*.* *(..))")
	public void publicApplicationMethod() {}

	@Pointcut("within(com.mccormick.bookingservice.controller.*)")
	public void controllerMethod() {}

	@Pointcut("within(com.mccormick.bookingservice.service.*)")
	public void serviceMethod() {}

	@Pointcut("within(com.mccormick.bookingservice.client.*)")
	public void clientMethod() {}

	@Around("serviceMethod()")
	public Object aroundServicePublicMethod(ProceedingJoinPoint pjp) throws Throwable {
		String signature = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();
		log.info("Method {} called with args {}", signature, Arrays.toString(args));

		long startTime = System.currentTimeMillis();
		Object result = pjp.proceed();
		long endTime = System.currentTimeMillis();

		log.info("Exit method {}, execution time: {} ms, \n" +
				"\texecution result: {}", signature, endTime - startTime, result);

		return result;
	}

	@Around("controllerMethod()")
	public Object aroundControllerMethod(ProceedingJoinPoint pjp) throws Throwable {
		String signature = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();
		ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

		assert attributes != null;
		HttpServletRequest request = attributes.getRequest();
		log.info("NEW REQUEST RECEIVED: controller: {}, on address: {}, IP: {}, HTTP Method: {} \n" +
						"\tWith params: {}",
				signature, request.getRequestURI(), request.getRemoteHost(),
				request.getMethod(), Arrays.toString(args));
		return pjp.proceed(args);
	}

	@Around("clientMethod()")
	public Object aroundClientMethod(ProceedingJoinPoint pjp) throws Throwable {
		String signature = pjp.getSignature().toShortString();
		Object[] args = pjp.getArgs();

		log.info("NEW REQUEST SENT: client: {}, With params: {}",
				signature, Arrays.toString(args));

		return pjp.proceed(args);
	}

	@AfterThrowing(value = "publicApplicationMethod()", throwing = "ex")
	public void afterThrowingAnyPublicApplicationMethod(JoinPoint jp, Exception ex) throws Throwable {
		String signature = jp.getSignature().toShortString();
		log.error("Method {} threw an exception: {}", signature, ex.toString());
	}
}
