package com.aiautomation.demo.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.aiautomation.demo.dto.AgentStep;
import com.aiautomation.demo.dto.GenerateRequest;
import com.aiautomation.demo.dto.GenerateResponse;
import com.aiautomation.demo.dto.GeneratedFile;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class GenerationService {

    private static final Logger log = LoggerFactory.getLogger(GenerationService.class);

    private final MockGenerationService mockGenerationService;
    private final ObjectMapper objectMapper;
    private final HttpClient httpClient;
    private final String model;

    public GenerationService(
            MockGenerationService mockGenerationService,
            ObjectMapper objectMapper,
            @Value("${app.openai.model}") String model
    ) {
        this.mockGenerationService = mockGenerationService;
        this.objectMapper = objectMapper;
        this.model = model;
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    public GenerateResponse generate(GenerateRequest request) {
        String apiKey = System.getenv("OPENAI_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            log.info("OPENAI_API_KEY가 없어 mock 응답을 반환합니다.");
            GenerateResponse mockResponse = mockGenerationService.generateMock(request);
            mockResponse.setNotice("\uC2E4\uC81C API \uD0A4\uAC00 \uC5C6\uC5B4 mock \uC751\uB2F5\uC744 \uD45C\uC2DC \uC911\uC785\uB2C8\uB2E4.");
            return mockResponse;
        }

        try {
            log.info("OpenAI API 호출을 시작합니다. model={}, promptLength={}", model, request.getPrompt().length());
            String prompt = buildPrompt(request);
            String rawText = callOpenAi(apiKey, prompt);
            log.info("OpenAI API 응답을 성공적으로 수신했습니다.");
            GenerateResponse response = normalize(parseModelResponse(rawText));
            response.setMock(false);
            response.setNotice("");
            return response;
        } catch (Exception exception) {
            log.warn("OpenAI API 호출에 실패해 mock 응답으로 fallback 합니다. reason={}", exception.getMessage());
            GenerateResponse mockResponse = mockGenerationService.generateMock(request);
            if (exception.getMessage() != null && exception.getMessage().contains("insufficient_quota")) {
                mockResponse.setNotice("\uC624\uD508AI API quota\uAC00 \uBD80\uC871\uD574 mock \uC751\uB2F5\uC744 \uD45C\uC2DC \uC911\uC785\uB2C8\uB2E4.");
            } else {
                mockResponse.setNotice("\uC624\uD508AI API \uD638\uCD9C\uC5D0 \uC2E4\uD328\uD574 mock \uC751\uB2F5\uC744 \uD45C\uC2DC \uC911\uC785\uB2C8\uB2E4.");
            }
            return mockResponse;
        }
    }

    private String buildPrompt(GenerateRequest request) {
        return """
                You are an AI UI automation agent for web publishers.
                Break the task into five steps:
                1. Requirement analysis
                2. UI structure design
                3. Component decomposition
                4. Code generation
                5. Code cleanup

                Return JSON only with this shape:
                {
                  "summary": "short summary",
                  "steps": [{ "name": "string", "output": "string" }],
                  "componentName": "string",
                  "code": "string",
                  "files": [{ "filename": "string", "content": "string", "language": "string" }]
                }

                User request: %s
                Framework: %s
                Styling: %s
                """.formatted(request.getPrompt(), request.getFramework(), request.getStyling());
    }

    private String callOpenAi(String apiKey, String prompt) throws IOException, InterruptedException {
        Map<String, Object> payload = Map.of(
                "model", model,
                "messages", List.of(
                        Map.of("role", "system", "content", "Return valid JSON only."),
                        Map.of("role", "user", "content", prompt)
                ),
                "temperature", 0.2
        );

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("https://api.openai.com/v1/chat/completions"))
                .timeout(Duration.ofSeconds(60))
                .header("Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(payload)))
                .build();

        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("OpenAI API request failed: " + response.statusCode() + ", body=" + response.body());
        }

        JsonNode root = objectMapper.readTree(response.body());
        JsonNode contentNode = root.path("choices").path(0).path("message").path("content");
        if (contentNode.isMissingNode() || contentNode.asText().isBlank()) {
            throw new IOException("OpenAI response content is empty.");
        }
        return contentNode.asText();
    }

    private GenerateResponse parseModelResponse(String rawText) throws IOException {
        String json = extractJson(rawText);
        JsonNode root = objectMapper.readTree(json);

        GenerateResponse response = new GenerateResponse();
        response.setSummary(root.path("summary").asText(""));
        response.setComponentName(readComponentName(root));
        response.setCode(root.path("code").asText(""));

        List<AgentStep> steps = objectMapper.convertValue(
                root.path("steps"),
                new TypeReference<List<AgentStep>>() {
                }
        );
        response.setSteps(steps);

        List<GeneratedFile> files = objectMapper.convertValue(
                root.path("files"),
                new TypeReference<List<GeneratedFile>>() {
                }
        );
        response.setFiles(files);
        return response;
    }

    private String readComponentName(JsonNode root) {
        String camelCase = root.path("componentName").asText("");
        if (!camelCase.isBlank()) {
            return camelCase;
        }
        return root.path("component_name").asText("GeneratedComponent");
    }

    private GenerateResponse normalize(GenerateResponse response) {
        if (response.getSummary() == null || response.getSummary().isBlank()) {
            response.setSummary(
                    "\uC790\uBC14 \uBC31\uC5D4\uB4DC\uC5D0\uC11C \uC0DD\uC131\uD55C \uCEF4\uD3EC\uB10C\uD2B8 \uACB0\uACFC\uC785\uB2C8\uB2E4."
            );
        }

        if (response.getComponentName() == null || response.getComponentName().isBlank()) {
            response.setComponentName("GeneratedComponent");
        }

        if (response.getCode() == null) {
            response.setCode("");
        }

        if (response.getSteps() == null || response.getSteps().isEmpty()) {
            response.setSteps(List.of(
                    new AgentStep(
                            "\uC694\uAD6C\uC0AC\uD56D \uBD84\uC11D",
                            "\uC694\uCCAD \uB0B4\uC6A9\uC744 \uD655\uC778\uD558\uACE0 \uC0DD\uC131 \uC900\uBE44\uB97C \uB9C8\uCCE4\uC2B5\uB2C8\uB2E4."
                    ),
                    new AgentStep(
                            "\uCF54\uB4DC \uC0DD\uC131",
                            "\uC694\uCCAD\uD55C UI \uCEF4\uD3EC\uB10C\uD2B8 \uACB0\uACFC\uB97C \uC0DD\uC131\uD588\uC2B5\uB2C8\uB2E4."
                    )
            ));
        }

        if (response.getFiles() == null || response.getFiles().isEmpty()) {
            response.setFiles(List.of(
                    new GeneratedFile(response.getComponentName() + ".jsx", response.getCode(), "jsx")
            ));
        }

        return response;
    }

    private String extractJson(String rawText) {
        int start = rawText.indexOf('{');
        int end = rawText.lastIndexOf('}');
        if (start < 0 || end < 0 || start >= end) {
            return rawText;
        }
        return rawText.substring(start, end + 1);
    }
}
