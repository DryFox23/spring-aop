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
//
//    @Pointcut("target(bernadinusnaisau.aop.service.CallService)")
//    public void callServiceMethod() {
//    }
//
//    @Pointcut("execution(* bernadinusnaisau.aop.service.CallService.*(String))")
//    public void callStringParam() {
//    }
//
//    @Before("callServiceMethod()")
//    public void beforeHelloServiceMethod(JoinPoint joinPoint) {
//        String className = joinPoint.getTarget().getClass().getName();
//        String methodName = joinPoint.getSignature().getName();
//        log.info("Before " + className + "." + methodName);
//    }
//
//    @After("callServiceMethod()")
//    public void afterCallServiceMethod() {
//        log.info("After Call Service Method");
//    }
//
//    @Around("callServiceMethod()")
//    public Object performanceCallServiceMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        long start = System.currentTimeMillis();
//        Object result = joinPoint.proceed();
//        long end = System.currentTimeMillis();
//        log.info("Performance Call Service Method: " + (end - start) + " ms");
//        return result;
//    }
//
//    @Around("callServiceMethod()")
//    public Object callAllServiceMethod(ProceedingJoinPoint joinPoint) throws Throwable {
//        try {
//            log.info("Around Before Call Service Method");
//            return joinPoint.proceed(joinPoint.getArgs());
//        }catch (Throwable throwable){
//            log.info("Error After Call Service Method");
//         throw throwable;
//        }finally {
//            log.info("Around Finally Call Service Method");
//        }
//    }
//
//    @Before("callStringParam()")
//    public void logStringParam(JoinPoint joinPoint) {
//        String value = (String) joinPoint.getArgs()[0];
//        log.info("Call StringParam " + value);
//    }

    @Pointcut("execution(* bernadinusnaisau.aop.service.CallService*.*(..))")
    public void pointcutServicePackage(){}

    @Pointcut("bean(*Service)")
    public void pointcutServiceBean(){}

    @Pointcut("execution(public * *(..))")
    public void pointcutServiceMethod(){}

    @Pointcut("execution(public * *(String))")
    public void pointcutServiceMethodString(){}

    @Pointcut("pointcutServicePackage() && pointcutServiceBean() && pointcutServiceMethod() && pointcutServiceMethodString()")
    public void pointcutForService(){}

    @Pointcut("execution(* bernadinusnaisau.aop.service.CallService.*(String, String))")
    public void pointcutServiceUsingParamString(){}

    @After("pointcutServiceUsingParamString() && args(firstname, lastname)")
    public void executeMethodString(String firstname, String lastname) {
        log.info("Executing Method String: " + firstname + " " + lastname);
    }

    @Before("pointcutForService()")
    public void logAllPublicServiceMethod(JoinPoint joinPoint) {
        String value = (String) joinPoint.getArgs()[0];
        log.info("Call Method String: " + value);
        log.info("Log for all before service");
    }

}
