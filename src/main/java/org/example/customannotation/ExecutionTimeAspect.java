package org.example.customannotation;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTimeAspect {

    @Around("@annotation(ExecutionTime)")
    public Object executionTime(ProceedingJoinPoint pjp) throws Throwable{
        long startTime=System.currentTimeMillis();
        Object result=pjp.proceed();

        System.out.println(pjp.getSignature()+" took "+(System.currentTimeMillis()-startTime)+" ms");
        return result;
    }
}
