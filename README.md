# CS-305: Artemis Financial Secure Software Portfolio

This repository contains two secure software artifacts developed for Artemis Financial as part of SNHU’s CS-305 course.

## 🔐 Client Summary

**Client:** Artemis Financial  
**Objective:** Improve the security of a financial planning web application.  
Artemis Financial needed to protect sensitive customer data and ensure secure communication via HTTPS and modern encryption standards. The company requested a vulnerability assessment and a refactored, secure software solution.

## 🧪 Project Artifacts

- **Project One:** [Vulnerability Assessment Report](./Project-One-Vulnerability-Assessment/Artemis_Financial_Vulnerability_Assessment_Report.pdf)
- **Project Two:** [Practices for Secure Software Report](./Project-Two-Secure-Software-Practices/Artemis_Secure_Software_Report.pdf)

---

## 🧠 Reflection

### 🔍 What did the client need?
Artemis Financial needed help identifying vulnerabilities in their current application and implementing industry best practices for secure communication, file integrity, and encryption.

### ✅ What did I do well?
I effectively used OWASP Dependency-Check and manual code inspection to identify risks, such as outdated libraries, input validation issues, and misconfigurations. I refactored the code to implement AES-256 encryption and secure HTTPS communication using Java Keytool.

### 😓 What was challenging or helpful?
Configuring HTTPS with a self-signed certificate and adding Subject Alternative Names (SAN) to make the browser trust the certificate was tricky but insightful.

### 🔒 How did I increase security?
- Introduced HTTPS (port 8443) and SHA-256 hashing
- Suppressed only verified low-risk CVEs
- Performed static testing using Maven and OWASP tools

### 🛠️ How did I ensure functionality?
After refactoring, I ran the application, validated the hash endpoint, and checked HTTPS connectivity. The OWASP report confirmed no new vulnerabilities were introduced.

### 🧰 Tools Used
- Java Keytool
- OWASP Dependency-Check
- SHA-256 hash via Java MessageDigest
- Maven, Spring Boot, and self-signed SSL setup

### 📁 What would I show future employers?
- My ability to secure a Spring Boot web app using SSL and AES-256
- CVE analysis and mitigation using OWASP tools
- Functional implementation and documentation of secure coding practices
