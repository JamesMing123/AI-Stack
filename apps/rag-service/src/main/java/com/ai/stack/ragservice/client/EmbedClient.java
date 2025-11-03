package com.ai.stack.ragservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@Component
public class EmbedClient {

    private final RestTemplate restTemplate;

    @Value("${embed.worker.url:http://localhost:5000/embed}") // 默认调用 Python embed-worker
    private String embedWorkerUrl;

    public EmbedClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @SuppressWarnings("unchecked")
    public List<Double> embed(String text) {
        Map<String, Object> body = Map.of("texts", List.of(text)); // ✅ 改成 texts
        ResponseEntity<Map> response = restTemplate.postForEntity(embedWorkerUrl, body, Map.class);

        Map<String, Object> data = response.getBody();
        if (data == null || !data.containsKey("vectors")) {
            throw new RuntimeException("Embed worker returned invalid response");
        }

        List<List<Double>> vectors = (List<List<Double>>) data.get("vectors");
        return vectors.get(0); // 取第一个向量
    }
}
