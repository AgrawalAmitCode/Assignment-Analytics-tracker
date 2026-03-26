# Analytics Tracker - 
It is a real-time analytics platform that ingests user events, processes them using a scalable architecture, and provides live insights such as active users, top pages, and user sessions.
The system is designed with **extensibility, performance, and clean architecture principles**, making it easy to scale and add new analytics features in the future.

---

## Architecture

The system follows a modular, event-driven design:

```
Client → /events API → Event Controller
                         ↓
                  Processing Engine
                         ↓
            Event Processors (Strategy Pattern)
                         ↓
                       Redis
                         ↓
                  /analytics API
                         ↓
                  React Dashboard
```

## Tech Stack

| Layer      | Technology             |
| ---------- | ---------------------- |
| Backend    | Spring Boot (Java 17)  |
| Frontend   | React (Vite)           |
| Data Store | Redis                  |
| DevOps     | Docker, Docker Compose |

---

## 📡 API Documentation

### 1️⃣ Ingest Event

**POST** `/events`

#### Request Body

```json
{
  "timestamp": "2024-03-15T14:30:00Z",
  "user_id": "user1",
  "event_type": "page_view",
  "page_url": "/home",
  "session_id": "sess1"
}
```

---

### 2️⃣ Get Analytics

**GET** `/analytics`

#### Query Parameters

| Param  | Description                    |
| ------ | ------------------------------ |
| userId | User ID to fetch session count |
| top    | Number of top pages to return  |

#### Example

```
http://localhost:8080/analytics?userId=user1&top=5
```

#### Sample Response

```json
{
  "activeUsers": 3,
  "topPages": ["/home", "/products"],
  "sessions": 2
}
```

---

## ⚙️ How to Run the Project

### 🔹 Prerequisites

* Java 17
* Maven
* Docker & Docker Compose

---

### 🔹 Step 1: Clone Repository

```bash
git clone <your-repo-url>
cd analyticsTracker
```

---

### 🔹 Step 2: Build Backend

```bash
mvn clean package
```

---

### 🔹 Step 3: Start Application (Recommended)

```bash
docker-compose up --build
```

---

### 🔹 Step 4: Restart Backend (First-time Redis sync fix)

```bash
docker restart analytics-backend
```

---

## 🌐 Application URLs

| Service       | URL                             |
| ------------- | ------------------------------- |
| Backend API   | http://localhost:8080           |
| Analytics API | http://localhost:8080/analytics |
| Frontend UI   | http://localhost:5173           |

---

## 🧪 Testing the System

### Send Sample Event

```bash
curl -X POST http://localhost:8080/events \
-H "Content-Type: application/json" \
-d '{
  "timestamp": "2024-03-15T14:30:00Z",
  "user_id": "user1",
  "event_type": "page_view",
  "page_url": "/home",
  "session_id": "sess1"
}'
```
## 🚀 Future Improvements

* Kafka-based event streaming
* WebSocket-based real-time UI updates
* Sliding window analytics using Redis ZSET
* User authentication & role-based access
* Historical analytics storage

---