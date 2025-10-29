package org.example.minnthservice.rest;

import io.swagger.v3.oas.annotations.Operation;
import org.example.minnthservice.service.MinNthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MinNthController {

    private final MinNthService service;

    public MinNthController(MinNthService service) {
        this.service = service;
    }

    @Operation(summary = "Получить N-ое минимальное число из XLSX файла")
    @GetMapping("/min-nth")
    public int getNthMin(@RequestParam String filePath, @RequestParam int n) throws Exception {
        return service.findNthMin(filePath, n);
    }

}
