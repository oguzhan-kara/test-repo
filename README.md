# NAR Developer Tools - Demo Repository

**⚠️ WARNING: This repository contains INTENTIONAL security vulnerabilities for testing purposes.**

## Purpose

This demo repository is used to showcase NAR AI Hub's **Developer Tools** capabilities:
- ✅ Security vulnerability scanning (OWASP Top 10)
- ✅ Code quality analysis
- ✅ Test generation
- ✅ Repository health assessment

## Intentional Issues

This codebase intentionally includes:

### 🔴 Critical Security Issues
- SQL Injection vulnerability
- Hardcoded credentials
- Command Injection
- Insecure deserialization
- Weak randomness for security operations

### 🟡 Code Quality Issues
- Methods exceeding 50 lines (complexity)
- Missing unit tests
- Poor error handling (printStackTrace)
- System.out.println instead of logging

### 📊 Expected Results

When scanned with NAR Developer Tools:
- **Security Grade:** D (Critical vulnerabilities)
- **Code Quality Score:** 45/100
- **Test Coverage:** 0%
- **Maintainability:** Low

## How to Test

```bash
# Using NAR AI Hub Developer Tools
curl -X POST http://localhost:8888/api/agent/execute \
  -H "Content-Type: application/json" \
  -d '{
    "agentName": "developer-assistant",
    "userMessage": "Analyze https://github.com/oguzhan-kara/test-repo",
    "provider": "claude"
  }'
```

## DO NOT Use in Production

⚠️ This code is for **DEMONSTRATION ONLY**. Never use this code in production systems.

---

**NAR AI Hub** - Energy Intelligence Platform with Developer Tools
