package HSBV.AccountOrg.controller;

import HSBV.AccountOrg.entity.Greeting;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.concurrent.atomic.AtomicLong;


@RestController
@RequestMapping("/users")
public class UserController {

    public static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    String item = "Coffee";
    double price = 2.50;
    String receipt = String.format(
            """
            Item: %s
            Price: $%.2f
            """,
            item, price
    );

    @RequestMapping("/greeting")
    public Greeting greeting(
            @RequestParam(name = "name", defaultValue = "world")
            String name){
        return new Greeting(counter.incrementAndGet(), String.format(template, name));
    }

    @RequestMapping("/lambda")
    public Greeting lambda(
            @RequestParam(name = "lambda", defaultValue = "() -> {}") String lambda
    ){
        return new Greeting(counter.incrementAndGet(), lambda);
    }
}
