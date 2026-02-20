package HSBV.AccountOrg.controller;

import HSBV.AccountOrg.dto.AccountOrgDto;
import HSBV.AccountOrg.entity.Greeting;
import HSBV.AccountOrg.service.MathService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.atomic.AtomicLong;

import static HSBV.AccountOrg.converter.NumberConverter.isNumeric;


@RestController
@RequestMapping("/users")
public class UserController {

    public static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    private static MathService mathService;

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

    @RequestMapping("/math/sum/{num1}/{num2}")
    public Double sum(
            @PathVariable(name = "num1") String num1,
            @PathVariable(name = "num2" String num2) throws Exception {
        if (!isNumeric(num1) || !isNumeric(num2)) throw  new IllegalArgumentException("PON UN NUMERO WEY")

        return MathService
    }

