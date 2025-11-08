from transformers import AutoTokenizer, AutoModel
from flask import Flask, request, jsonify
import torch

app = Flask(__name__)

# Load the model
MODEL_NAME = "nomic-ai/nomic-embed-text-v1"

tokenizer = AutoTokenizer.from_pretrained(MODEL_NAME)
model = AutoModel.from_pretrained(MODEL_NAME, trust_remote_code=True, torch_dtype=torch.float32)
model.eval()

@app.route("/embed", methods=["POST"])
def embed():
    data = request.get_json()
    texts = data.get("texts", "")

    # Tokenize and embed
    inputs = tokenizer(texts, padding=True, truncation=True, return_tensors="pt")
    with torch.no_grad():
        outputs = model(**inputs)
        embeddings = outputs.last_hidden_state.mean(dim=1)
        embeddings = torch.nn.functional.normalize(embeddings, p=2, dim=1)

    return jsonify({"embeddings": embeddings.tolist()})

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=8000)
