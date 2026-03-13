package com.example.productservice.controller;

import com.example.productservice.dto.EligibilityRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/products/retail/current-accounts")
public class ProductController {

    @GetMapping
    public ResponseEntity<Map<String, String>> getProducts() {
        return ResponseEntity.ok(Collections.singletonMap("productId", "08"));
    }

    @PostMapping("/{productId}/eligibility")
    public ResponseEntity<Map<String, Object>> checkEligibility(
            @PathVariable String productId,
            @RequestBody EligibilityRequest request) {
        return ResponseEntity.ok(Map.of(
            "productId", productId,
            "customerId", request.getCustomerId(),
            "income", request.getIncome(),
            "residencyStatus", request.getResidencyStatus(),
            "eligible", true
        ));
    }

}
