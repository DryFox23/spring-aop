package bernadinusnaisau.aop.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class LogAspect {

    @Pointcut("target(bernadinusnaisau.aop.CallService)")
    public void callServiceMethod() {
    }

    @Before("callServiceMethod()")
    public void beforeHelloServiceMethod() {
        log.info("Before Call Service Method");
    }
}
