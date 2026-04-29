package com.sun5hine.bieyun.utils;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class DoubaoAiService {

    @Value("${doubao.api-key}")
    private String apiKey;

    @Value("${doubao.api-url}")
    private String apiUrl;

    @Value("${doubao.model:doubao-seed-1-8-251228}")
    private String model;

    @Value("${doubao.timeout:30000}")
    private int timeout;

    private final HttpClient httpClient;
    private final Gson gson;

    public DoubaoAiService() {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        this.gson = new Gson();
    }

    /**
     * 调用豆包AI接口
     * @param systemPrompt 系统提示词
     * @param userMessage 用户消息
     * @return AI返回的内容
     */
    public String chat(String systemPrompt, String userMessage) {
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);

            List<Map<String, Object>> input = new ArrayList<>();

            if (systemPrompt != null && !systemPrompt.isEmpty()) {
                Map<String, Object> systemMsg = new HashMap<>();
                systemMsg.put("role", "system");
                systemMsg.put("content", systemPrompt);
                input.add(systemMsg);
            }

            Map<String, Object> userMsg = new HashMap<>();
            userMsg.put("role", "user");
            userMsg.put("content", userMessage);
            input.add(userMsg);

            requestBody.put("input", input);

            String jsonBody = gson.toJson(requestBody);

            log.info("========== 调用豆包AI ==========");
            log.info("模型: {}", model);
            log.info("URL: {}", apiUrl);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .timeout(Duration.ofMillis(timeout))
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = httpClient.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            log.info("响应状态码: {}", response.statusCode());
            
            if (response.statusCode() == 200) {
                JsonObject jsonResponse = JsonParser.parseString(response.body())
                        .getAsJsonObject();

                String content = parseResponseContent(jsonResponse);

                log.info("AI响应成功: {}", content.substring(0, Math.min(100, content.length())));
                return content;
            } else {
                log.error("AI调用失败，状态码: {}, 响应: {}", response.statusCode(), response.body());
                throw new RuntimeException("AI调用失败: " + response.statusCode() + ", " + response.body());
            }

        } catch (Exception e) {
            log.error("调用豆包AI异常", e);
            throw new RuntimeException("AI服务异常: " + e.getMessage());
        }
    }

    /**
     * 解析 /responses API 的返回内容
     */
    private String parseResponseContent(JsonObject jsonResponse) {
        JsonArray output = jsonResponse.getAsJsonArray("output");
        
        for (JsonElement element : output) {
            JsonObject item = element.getAsJsonObject();
            String type = item.get("type").getAsString();
            
            if ("message".equals(type)) {
                JsonElement content = item.get("content");
                if (content.isJsonArray()) {
                    JsonArray contentArray = content.getAsJsonArray();
                    for (JsonElement contentItem : contentArray) {
                        JsonObject contentObj = contentItem.getAsJsonObject();
                        if ("output_text".equals(contentObj.get("type").getAsString())) {
                            return contentObj.get("text").getAsString();
                        }
                    }
                }
            }
        }
        
        throw new RuntimeException("无法解析AI响应内容");
    }

    /**
     * 解析AI返回的JSON格式响应
     * @param aiResponse AI原始响应
     * @return 解析后的Map
     */
    public Map<String, Object> parseAiResponse(String aiResponse) {
        try {
            String jsonStr = extractJson(aiResponse);
            return gson.fromJson(jsonStr, Map.class);
        } catch (Exception e) {
            log.error("解析AI响应失败", e);
            throw new RuntimeException("解析AI响应失败");
        }
    }

    /**
     * 从文本中提取JSON
     */
    private String extractJson(String text) {
        int start = text.indexOf("{");
        int end = text.lastIndexOf("}");
        if (start != -1 && end != -1) {
            return text.substring(start, end + 1);
        }
        return text;
    }
}
