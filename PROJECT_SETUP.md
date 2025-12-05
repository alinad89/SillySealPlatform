# Quick Start Guide

## For First-Time Setup

```bash
./scripts/first-time-setup.sh
```

Then start the backend:

```bash
./gradlew bootRun
```

## For Subsequent Starts

```bash
docker-compose up -d

./gradlew bootRun
```

## Common Issues & Solutions

### Issue: 401 Unauthorized when creating developers

```bash
./scripts/setup-keycloak.sh
# Restart backend
```

### Issue: Service account doesn't exist

```bash
./scripts/setup-keycloak.sh
```

### Issue: Missing test users

```bash
./scripts/create-test-users.sh
```
