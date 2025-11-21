package com.ai.stack.ragservice.api;

import com.ai.stack.ragservice.client.EmbedClient;
import com.ai.stack.ragservice.service.RagMemoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/rag")
public class RagController {

    private final EmbedClient embedClient;
    private final RagMemoryService ragMemoryService;

    public RagController(EmbedClient embedClient, RagMemoryService ragMemoryService) {
        this.embedClient = embedClient;
        this.ragMemoryService = ragMemoryService;
    }

    // 保存文本
    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestParam String text) {
        List<Double> vec = embedClient.embed(text);
        ragMemoryService.save(text, vec);
        return ResponseEntity.ok("Saved text: " + text + " | dim=" + vec.size());
    }

    // 查看当前库中保存的内容
    @GetMapping("/list")
    public ResponseEntity<Set<String>> list() {
        return ResponseEntity.ok(ragMemoryService.allKeys());
    }

    @GetMapping("/embed-demo")
    public ResponseEntity<String> embedDemo(@RequestParam String text) {
        List<Double> vec = embedClient.embed(text);
        return ResponseEntity.ok("Got embedding, dimension = " + vec.size());
    }

    @GetMapping("/search")
    public ResponseEntity<String> search(@RequestParam String text) {
        // 1. 调用 Python 服务生成输入文本的向量
        List<Double> queryVec = embedClient.embed(text);

        // 2. 在内存库中找出最相似的文本
        String best = ragMemoryService.mostSimilar(text, queryVec);

        // 3. 返回匹配结果
        return ResponseEntity.ok("Most similar to \"" + text + "\": " + best);
    }

}
