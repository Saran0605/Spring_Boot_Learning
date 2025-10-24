package demo.tutorial;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
    //creating an endpoint
    @GetMapping("/hello")
    String sayHello (){
        return "Hello World";
    }
    @GetMapping("/getHii")
    String message(){
        return "HIII";
    }

}
