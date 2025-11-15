# 🚀 Spring Boot + Auth0 SSO Demo (OAuth2 Login)

This project demonstrates how to integrate **Auth0 Authentication** with **Spring Boot 3 + Spring Security 6** using OAuth2 login.  
It includes secure endpoints, SSO login flow, and global logout using Auth0’s `/v2/logout`.

---

## 📦 Requirements
- Java 17+
- Gradle
- Auth0 Developer Account

---

## 🛠 Setup Instructions

### **1️⃣ Clone the repository**

```bash
git clone https://github.com/YOUR_USERNAME/springboot-auth0-sso-demo.git
```
```bash
cd springboot-auth0-sso-demo
```

### **2️⃣ Configure Auth0 Properties**

### **Inside:**
```bash
src/main/resources/
```


### **you will find:**
```bash
application-sample.properties
```

### **👉 Rename it to:**
```bash
application.properties
```

### **👉 Then fill in your Auth0 details:**
```bash
spring.security.oauth2.client.registration.auth0.client-id=YOUR_CLIENT_ID
spring.security.oauth2.client.registration.auth0.client-secret=YOUR_CLIENT_SECRET
spring.security.oauth2.client.provider.auth0.issuer-uri=YOUR_ISSUER_URI
```


- ✔ This file is gitignored in the repo
- ✔ Users must rename and fill it with their own Auth0 values
- ✔ Required for the application to run

---

### **Application will start at:**

```bash
http://localhost:8080
```
---

## 🔐 Endpoints
Endpoint	Description
- `/`	Public page
- `/secure`	Protected endpoint (requires Auth0 login)
- `/auth0logout`	Global logout (logs out from Auth0 and all apps using same tenant)

---

## 🚪 Login Flow

- Visit `/secure`
- Redirected to Auth0 Universal Login
- After successful login, user returns to the application authenticated

---

## 🚪 Logout Flow

Calling `/auth0logout` will:
- Clear Spring Boot session
- Call Auth0 `/v2/logout`
- Logout from all applications using the same Auth0 tenant (global SSO logout)
- Redirect user back to home page `/`

---

## 🧩 Tech Stack

- Spring Boot 3.2+
- Spring Security 6
- Auth0 OAuth2 Login
- Java 17
- Gradle
