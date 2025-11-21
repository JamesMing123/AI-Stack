package com.ai.stack.ragservice.util;

import java.util.List;

public class VectorUtils {
    // 计算余弦相似度
    public static double cosineSimilarity(List<Double> a, List<Double> b) {
        if (a.size() != b.size()) throw new IllegalArgumentException("Vector dimensions differ 向量维度不同!");
        double dot = 0.0, normA = 0.0, normB = 0.0;
        for (int i = 0; i < a.size(); i++) {
            dot += a.get(i) * b.get(i);            // 点积 = 各维度相乘后求和
            normA += Math.pow(a.get(i), 2);       // A的平方和
            normB += Math.pow(b.get(i), 2);       // B的平方和
        }

        // 3. 余弦相似度公式：dot / (|A| * |B|)
        return dot / (Math.sqrt(normA) * Math.sqrt(normB) + 1e-9);
    }
}
