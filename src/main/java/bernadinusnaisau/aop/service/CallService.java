package bernadinusnaisau.aop.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class CallService {

    public String sayHello(String name) {
        log.info("Call Hello " + name);
        return "Hello " + name;
    }

    public String sayBye(String name) {
        log.info("Call Bye " + name);
        return "Bye " + name;
    }

    public String hello(String firstName, String lastName) {
        log.info("hello " + firstName + " " + lastName);
        return "hello " + firstName + " " + lastName;
    }
}
