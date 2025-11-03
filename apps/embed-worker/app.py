from fastapi import FastAPI
from pydantic import BaseModel
from typing import List
import numpy as np

app = FastAPI(title="embed-worker", version="0.1.0")

class EmbedReq(BaseModel):
    texts: List[str]

class EmbedResp(BaseModel):
    vectors: List[List[float]]

def text_to_vec(t: str, dim: int = 768) -> List[float]:
    # 轻量“伪向量”：同一文本 -> 稳定向量；后续可替换真模型
    seed = (abs(hash(t)) % (2**32 - 1))
    rs = np.random.RandomState(seed)
    v = rs.randn(dim).astype(np.float32)
    v /= (np.linalg.norm(v) + 1e-9)
    return v.tolist()

@app.get("/health")
def health():
    return {"status": "UP"}

@app.post("/embed", response_model=EmbedResp)
def embed(req: EmbedReq):
    vecs = [text_to_vec(t) for t in req.texts]
    return {"vectors": vecs}


if __name__ == "__main__":
    import uvicorn
    uvicorn.run("app:app", host="0.0.0.0", port=5000, reload=True)
