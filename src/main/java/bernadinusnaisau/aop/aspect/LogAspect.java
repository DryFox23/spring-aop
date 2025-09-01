package bernadinusnaisau.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LogAspect {

    @Pointcut("target(bernadinusnaisau.aop.CallService)")
    public void callServiceMethod() {
    }

    @Before("callServiceMethod()")
    public void beforeHelloServiceMethod(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getName();
        String methodName = joinPoint.getSignature().getName();
        log.info("Before " + className + "." + methodName);
    }

    @After("callServiceMethod()")
    public void afterCallServiceMethod() {
        log.info("After Call Service Method");
    }

    @Around("callServiceMethod()")
    public Object performanceCallServiceMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        log.info("Performance Call Service Method: " + (end - start) + " ms");
        return result;
    }

    @Around("callServiceMethod()")
    public Object callAllServiceMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        try {
            log.info("Around Before Call Service Method");
            return joinPoint.proceed(joinPoint.getArgs());
        }catch (Throwable throwable){
            log.info("Error After Call Service Method");
         throw throwable;
        }finally {
            log.info("Around Finally Call Service Method");
        }
    }

    @Pointcut("execution(* bernadinusnaisau.aop.CallService.*(String))")
    public void callServiceWithString() {
    }

    @Before("callServiceWithString()")
    public void logStringParam(JoinPoint joinPoint) {
        String value = (String) joinPoint.getArgs()[0];
        log.info("Call StringParam " + value);
    }


}
