package com.library.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class LoggingAspect {

    @Around("execution(* com.library.service.BookService.service(..))")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        System.out.println("Method Started");

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println("Method Finished");

        System.out.println("Execution Time : " + (end - start) + " ms");

        return result;
    }
}
