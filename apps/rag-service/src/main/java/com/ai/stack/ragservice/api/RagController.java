package com.ai.stack.ragservice.api;

import com.ai.stack.ragservice.client.EmbedClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final EmbedClient embedClient;

    public RagController(EmbedClient embedClient) {
        this.embedClient = embedClient;
    }

    @GetMapping("/embed-demo")
    public ResponseEntity<String> embedDemo(@RequestParam String text) {
        List<Double> vec = embedClient.embed(text);
        return ResponseEntity.ok("Got embedding, dimension = " + vec.size());
    }
}
