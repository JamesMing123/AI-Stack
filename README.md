# 🧠 AI-Stack RAG System (Java + FastAPI)

> Retrieval-Augmented Generation 微服务示例项目  
> Retrieval-Augmented Generation (RAG) microservice demo project

---

## 📖 项目简介 | Project Overview

**AI-Stack RAG** 是一个由 Java Spring Boot 与 Python FastAPI 组成的多语言 AI 微服务系统。  
该项目展示了如何通过 REST API 实现跨语言调用、文本向量化（embedding）、内存向量数据库和语义检索（semantic search）。

AI-Stack RAG is a bilingual (Java + Python) microservice system demonstrating:
- RESTful cross-language communication
- Text embeddings via FastAPI
- In-memory vector database
- Cosine similarity–based semantic search

---

## 🧱 技术栈 | Tech Stack

| 模块 | 技术 | 说明 |
|------|------|------|
| 后端服务 | **Spring Boot 3 + Java 21** | 核心 REST 服务 |
| 向量计算 | **FastAPI + NumPy** | 提供 embedding 接口 |
| 向量存储 | **ConcurrentHashMap (Java)** | 模拟内存向量数据库 |
| 通信协议 | **HTTP / JSON** | Java 调 Python |
| 构建工具 | Maven / Docker | 可容器化部署 |

---

## ⚙️ 运行步骤 | Run Locally

### 🐍 1. 启动 Python embed-worker
```bash
cd apps/embed-worker
pip install -r requirements.txt
python app.py
````

打开浏览器访问：

```
http://localhost:5000/docs
```

---

### ☕ 2. 启动 Java rag-service

```bash
cd apps/rag-service
mvn spring-boot:run
```

或在 IntelliJ IDEA 中运行 `RagServiceApplication.java`
访问：

```
http://localhost:8081/api/rag/embed-demo?text=hello
```

---

## 📂 目录结构 | Directory Structure

```
AI-Stack/
├── apps/
│   ├── embed-worker/          # FastAPI 向量服务
│   │   ├── app.py
│   │   ├── requirements.txt
│   │   └── Dockerfile
│   └── rag-service/           # Java 主服务
│       ├── src/
│       │   ├── controller/
│       │   ├── service/
│       │   ├── client/
│       │   └── util/
│       └── pom.xml
└── infra/
    └── docker-compose.yml
```

---

## 📡 接口说明 | API Overview

| 模块         | 接口                    | 方法   | 说明           |
| ---------- | --------------------- | ---- | ------------ |
| FastAPI    | `/embed`              | POST | 生成文本向量       |
| FastAPI    | `/health`             | GET  | 健康检查         |
| SpringBoot | `/api/rag/embed-demo` | GET  | 调试 Python 连接 |
| SpringBoot | `/api/rag/save`       | POST | 保存文本向量       |
| SpringBoot | `/api/rag/list`       | GET  | 查看所有存储文本     |
| SpringBoot | `/api/rag/search`     | GET  | 相似度搜索        |

---

## 🔍 示例请求 | Example

**POST** `http://localhost:8081/api/rag/save?text=hello world`
**GET** `http://localhost:8081/api/rag/search?text=hi`

Response:

```
Most similar to "hi": hello world (score=0.84)
```

---

## 🚀 未来规划 | Roadmap

* [ ] 向量数据库 Milvus / FAISS 集成
* [ ] Redis 缓存层
* [ ] OpenAI / Ollama 接入生成式回答
* [ ] Docker Compose 一键部署
* [ ] 前端 Vue3 可视化界面

---

## 🤝 作者 | Author

**郑明铭 (James Mingming Zheng)**
📍 Shanghai, China
GitHub: [@MingmingZheng](https://github.com/)
Email: jamesmingming123@gmail.com

---

⭐ 如果你觉得这个项目对你有帮助，欢迎点个 Star 支持！

