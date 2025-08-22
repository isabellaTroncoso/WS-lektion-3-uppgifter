package com.testing.WebService_Uppgifter_Lektion_3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // markerar som web service-controller
public class CounterController {
    @GetMapping("/counter") // GET http://localhost:8080/counter
    public Counter getCounter() {
        // Returnera ett Counter-objekt (exempelvärden)
        return new Counter(1, 0);
    }
}
