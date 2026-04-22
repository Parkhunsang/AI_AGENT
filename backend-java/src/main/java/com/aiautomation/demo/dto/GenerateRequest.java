package com.aiautomation.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class GenerateRequest {

    @NotBlank
    private String prompt;

    private String styling = "tailwind";
    private String framework = "react";

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getStyling() {
        return styling;
    }

    public void setStyling(String styling) {
        this.styling = styling;
    }

    public String getFramework() {
        return framework;
    }

    public void setFramework(String framework) {
        this.framework = framework;
    }
}
