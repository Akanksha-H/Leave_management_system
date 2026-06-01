package com.cdac.aspects;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	@Before("execution(* com.cdac.service.*.*(..))")
    public void beforeAllServicesMethods(JoinPoint jp) {
        System.out.println("Method execution started : " + jp.getSignature().getName());
    }
	@After("execution(* com.cdac.service.*.*(..))")
	public void afterAllServicesMethods(JoinPoint jp) {
		System.out.println("Method execution Completed : " +
	jp.getSignature().getName());
	}
	
	@AfterReturning(pointcut="execution(* com.cdac.service.*.*(..))",
			returning = "result")
	public void afterAllServicesMethodsSuccess(Object result) {
		System.out.println("After returning result : " +
	result);
	}
	
	@AfterThrowing(pointcut="execution(* com.cdac.service.*.*(..))",
			throwing = "ex")
	public void afterAllServicesMethodsException(Exception ex) {
		System.out.println("After throwing exception : " +
	ex.getMessage());
	}

}
