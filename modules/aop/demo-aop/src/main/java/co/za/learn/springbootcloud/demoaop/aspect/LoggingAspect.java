package co.za.learn.springbootcloud.demoaop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

//@Component
@Aspect
@Slf4j
public class LoggingAspect {

    @Before("execution(* co.za.learn.springbootcloud.demoaop.service.GreetingService.*(..))")
    public void logBeforeGreetingService(JoinPoint joinPoint) {
//        log.info("LoggingAspect: Before executing GreetingService.getGreeting()");
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getMethod().getName();
        Object[] args = joinPoint.getArgs();
        if ("getGreeting".equals(methodName)) {
            log.info("Hello {}", args[0]);
        }
        if ("farewell".equals(methodName)) {
            log.info("Farewell, {}", args[0]);
        }

    }

//    @Before("execution(public * co.za.learn.springbootcloud.demoaop.service.GreetingService.Farewell(..))")
//    public void logBeforeFarewellService() {
//        log.info("LoggingAspect: Before executing GreetingService.Farewell()");
//    }

}
