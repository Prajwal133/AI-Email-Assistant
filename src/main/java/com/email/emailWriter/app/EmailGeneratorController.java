package com.email.emailWriter.app;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@AllArgsConstructor
@CrossOrigin("*")    
public class EmailGeneratorController {

    @Autowired
    private final EmailGeneratorService emailGeneratorService;

    @PostMapping("generate")
    public ResponseEntity<String> generateEmail(@RequestBody EmailRequest req) {
        String response = emailGeneratorService.generateEmailReply(req);
        return ResponseEntity.ok(response);
    }
}
