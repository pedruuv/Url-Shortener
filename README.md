# URL Shortener API

A scalable URL shortener built with **Spring Boot**, featuring caching, event-driven analytics, and rate limiting.

This project simulates the architecture used by real-world URL shortening services by combining a relational database, Redis caching, and Kafka event processing.

---

# 🚀 Features

* Create shortened URLs
* Fast redirects with Redis caching
* URL analytics using Kafka events
* Rate limiting to prevent brute-force attacks
* Base62 encoding for short code generation
* Cache eviction when URLs are updated
* Expiration support for links

---

# 🏗 Architecture

```
Client
  │
  ▼
Spring Boot API
  │
  ▼
Redis Cache
  │
  ▼
PostgreSQL
  │
  ▼
Kafka Event
  │
  ▼
Analytics Consumer
```

### Flow

1. A user creates a shortened URL.
2. The API stores the original URL in PostgreSQL.
3. The ID is encoded using Base62 to generate the short code.
4. When a user accesses the short URL:

    * Redis cache is checked first.
    * If not cached, the database is queried.
5. A Kafka event is emitted for analytics tracking.
6. A consumer processes the event and updates access statistics.

---

# 🛠 Tech Stack

* Java 17
* Spring Boot
* PostgreSQL
* Redis
* Apache Kafka
* Docker

---

# 📦 API Endpoints

### Create Short URL

```
POST /urls
```

Body:

```
{
  "url": "https://example.com"
}
```

Response:

```
{
  "shortCode": "aZ91"
}
```

---

### Redirect

```
GET /{shortCode}
```

Redirects to the original URL.

---

### Update URL

```
PUT /{shortCode}
```

Body:

```
{
  "url": "https://new-url.com"
}
```

---

### Get Analytics

```
GET /analytics/{shortCode}
```

Example response:

```
{
  "shortCode": "aZ91",
  "totalAccess": 125,
  "lastAccess": "2026-03-16T14:30:00"
}
```

---

# ⚡ Performance Features

### Redis Caching

Frequently accessed URLs are cached using Redis to avoid repeated database queries.

```
@Cacheable("urls")
```

---

### Rate Limiting

Redis is also used to limit the number of requests per IP to prevent brute-force enumeration of URLs.

---

### Event-Driven Analytics

Every redirect emits a Kafka event.

```
Redirect → Kafka Event → Consumer → Database
```

This ensures analytics processing does not slow down redirects.

---

# 🔐 Short Code Generation

Short codes are generated using **Base62 encoding** of the database ID with an offset and multiplier to avoid predictable sequences.

Example:

```
ID → Base62 → Short Code
10001 → qwA
```

---

# 🐳 Running the Project

You can run the entire stack using Docker.

Example services:

* PostgreSQL
* Redis
* Kafka

```
docker compose up
```

---

# 📚 Future Improvements

* Click analytics dashboard
* Geo-location tracking
* Custom short codes
* Distributed ID generation

---

# 👨‍💻 Author

Pedro Vitor

Backend developer focused on building scalable systems with Java and Spring.
