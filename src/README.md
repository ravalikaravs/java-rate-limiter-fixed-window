# Fixed Window Rate Limiter in Java

This project implements a **thread-safe fixed window rate limiter** in Java.
It demonstrates how to control request flow under concurrency using
synchronization and time-based logic.

---

## Project Overview

- Allows a fixed number of requests within a given time window
- Rejects extra requests immediately
- Works correctly under multiple concurrent threads
- Uses synchronized access to prevent race conditions

This project focuses on **decision-based concurrency control**, not blocking.

---

## Key Concepts Used

- Multithreading
- Synchronization using synchronized methods
- Time-based window logic
- Shared state protection
- Concurrency testing using threads

---

## Project Structure

src
├── com.limiter
│   └── RateLimiter.java
└── com.driver
└── Main.java

---

## How the Rate Limiter Works

1. A request arrives
2. Current time is compared with the window start time
3. If the time window has expired:
    - The window is reset
    - The request counter is reset
4. If the request count is less than the allowed limit:
    - The request is accepted
5. Otherwise:
    - The request is rejected

All checks and updates are done atomically using synchronization.

---

## Example Configuration

- Maximum requests: 3
- Window size: 5 seconds

Expected behavior:
- First 3 requests → accepted
- Remaining requests in the same window → rejected
- Requests after window expiry → accepted again

---

## Sample Output

Thread-0 request is accepted  
Thread-1 request is accepted  
Thread-2 request is accepted  
Thread-3 request is rejected  
Thread-4 request is rejected

This confirms correct rate limiting under concurrency.

---

## Why synchronized is Used

The rate limiter maintains shared mutable state:
- request count
- window start time

Synchronization ensures:
- mutual exclusion
- consistent updates
- no race conditions

No wait/notify is used because requests are not blocked.

---

## Type of Rate Limiter

This implementation uses a **Fixed Window Counter** strategy.

Characteristics:
- Simple
- Fast
- Easy to reason about
- Allows bursts at window boundaries (known limitation)

---

## Learning Outcome

After completing this project, you will understand:
- How to enforce request limits under concurrency
- Why synchronization is required even without wait/notify
- How threads interact with shared control objects
- The basics of rate limiting used in backend systems

---

## Author Note

This project is part of a structured Java multithreading roadmap,
focused on building strong concurrency fundamentals.
