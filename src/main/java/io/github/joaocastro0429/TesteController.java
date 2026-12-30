package io.github.joaocastro0429;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {
    @GetMapping("/teste")
    public String Teste(){
        return "teste 123";

    }
}
