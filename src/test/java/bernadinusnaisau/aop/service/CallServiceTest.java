package bernadinusnaisau.aop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CallServiceTest {

    @Autowired
    private CallService helloService;

    @Test
    void testCallHelloService() {
        Assertions.assertEquals("Hello Bernad", helloService.sayHello("Bernad"));
        Assertions.assertEquals("hello Bernad Naisau", helloService.hello("Bernad", "Naisau"));
        Assertions.assertEquals("Bye Bernad", helloService.sayBye("Bernad"));
    }
}
