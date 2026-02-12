package com.codespring;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.codespring.ShoppingCart.checkOut(..))")
    public void beforeLogger(JoinPoint jp) {
        //System.out.println(jp.getSignature());
        String arg = jp.getArgs()[0].toString();
        System.out.println("Before Logging with argument: " + arg);
    }

    @After("execution(* com.codespring.ShoppingCart.checkOut(..))")
    public void afterLogger() {
        System.out.println("After logging, the result is");
    }
}
