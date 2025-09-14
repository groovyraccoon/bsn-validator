package com.example.bsn_validator;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bsn")
public class BsnValidatorController {

    @GetMapping("/validate")
    public ValidationResponse validateBsn(@RequestParam(required = false) String bsn) {
        if (bsn == null) {
            bsn = "";
        }
        boolean isValid = BsnValidator.isValid(bsn);
        return new ValidationResponse(bsn, isValid);
    }
}
