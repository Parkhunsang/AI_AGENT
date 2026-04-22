package com.aiautomation.demo.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aiautomation.demo.dto.GenerateRequest;
import com.aiautomation.demo.dto.GenerateResponse;
import com.aiautomation.demo.service.GenerationService;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/generate")
public class GenerateController {

    private final GenerationService generationService;

    public GenerateController(GenerationService generationService) {
        this.generationService = generationService;
    }

    @PostMapping
    public GenerateResponse generate(@Valid @RequestBody GenerateRequest request) {
        return generationService.generate(request);
    }
}
