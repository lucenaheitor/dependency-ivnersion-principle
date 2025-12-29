package heitor.dependencyinjecion.controller;

import heitor.dependencyinjecion.service.ExempleService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exemple")
public class ExempleController {

    private final ExempleService exempleService;

    public ExempleController(ExempleService exempleService) {
        this.exempleService = exempleService;
    }

    @GetMapping
    public String executeService() {
        return exempleService.performAction();
    }
}
