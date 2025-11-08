# 🪐 Query-Orbit

**Upload. Embed. Search. Retrieve.**  
Query-Orbit is a RAG-based document Q&A web app that retrieves relevant text using embeddings and generates precise answers with the Gemini LLM

---
### App Screenshot:

<p align="center">
  <img src="client/src/assets/1000064401.jpg" alt="Query-Orbit Screenshot" width="800">
</p>


## ⚙️ Tech Stack

**Backend:**  
- Spring Boot (Java)
- Python (Embeddings Service)
- MongoDB (Vector Store)
- JDBC (mySQL)

**Frontend:**  
- React + TailwindCSS

**AI Layer:**  
- Gemini API (LLM for response generation)

---

## 🚀 Features

- 📄 Upload and process documents  
- ✂️ Chunk and embed text semantically  
- 🧠 Store embeddings efficiently in MongoDB  
- 🔍 Search similar vectors for context  
- 💬 Generate intelligent answers using Gemini API  


---

## 🔧 Run Locally

Clone the repository:
```bash
git clone https://github.com/amiruddinsiddiqui/query-orbit.git

1️⃣ Run SpringBoot 
cd backend
mvn spring-boot:run

2️⃣ Run python for embedding
cd embedding-service-py
pip install -r requirements.txt
python embed_server.py

3️⃣ Run ReactJs 
cd frontend
npm run dev

