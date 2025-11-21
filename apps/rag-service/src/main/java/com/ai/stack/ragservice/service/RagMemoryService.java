package com.ai.stack.ragservice.service;

import com.ai.stack.ragservice.util.VectorUtils;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class RagMemoryService {

    // 内存向量数据库（模拟）
    private final Map<String, List<Double>> memory = new ConcurrentHashMap<>();

    public void save(String text, List<Double> embedding) {
        memory.put(text, embedding);
    }

    public List<Double> get(String text) {
        return memory.get(text);
    }

    public Set<String> allKeys() {
        return memory.keySet();
    }
    
    public String mostSimilar(String query, List<Double> queryVec) {
        double bestScore = -1.0;
        String bestText = null;
        
        // 遍历所有已保存的文本及其向量
        for (Map.Entry<String, List<Double>> entry : memory.entrySet()) {
            double score = VectorUtils.cosineSimilarity(queryVec, entry.getValue());
            if (score > bestScore) {
                bestScore = score;
                bestText = entry.getKey();
            }
        }
        // 返回匹配度最高的文本
        return bestText == null ? "No match" : bestText + " (score=" + bestScore + ")";
    }
    
}
