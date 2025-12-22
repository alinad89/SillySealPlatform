#!/usr/bin/env bash
set -euo pipefail

RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

echo ""
echo -e "${BLUE}=========================================="
echo "  SillySeal Platform - First Time Setup"
echo -e "==========================================${NC}"
echo ""

echo -e "${YELLOW}Checking prerequisites...${NC}"

if ! command -v docker >/dev/null 2>&1; then
  echo -e "${RED}Error: Docker is not installed.${NC}"
  echo "Please install Docker from https://www.docker.com/get-started"
  exit 1
fi

if ! command -v jq >/dev/null 2>&1; then
  echo -e "${RED}Error: jq is not installed.${NC}"
  echo "Install it with:"
  echo "  macOS: brew install jq"
  echo "  Linux: apt-get install jq or yum install jq"
  exit 1
fi

echo -e "${GREEN}✓ Prerequisites OK${NC}"
echo ""

# Start infrastructure
echo -e "${YELLOW}Starting infrastructure services (Docker Compose)...${NC}"
docker-compose up -d

echo "Waiting for services to be ready..."
sleep 10

# Wait for Keycloak
echo "Waiting for Keycloak to start (this may take 30-60 seconds)..."
MAX_RETRIES=30
RETRY=0
while [ $RETRY -lt $MAX_RETRIES ]; do
  if curl -s -f http://localhost:8180 > /dev/null 2>&1; then
    echo -e "${GREEN}✓ Keycloak is ready${NC}"
    break
  fi
  RETRY=$((RETRY+1))
  echo -n "."
  sleep 2
done

if [ $RETRY -eq $MAX_RETRIES ]; then
  echo -e "${RED}Error: Keycloak failed to start${NC}"
  exit 1
fi

echo ""

echo -e "${YELLOW}Checking if Keycloak realm needs to be imported...${NC}"

ADMIN_TOKEN=$(curl -s -X POST "http://localhost:8180/realms/master/protocol/openid-connect/token" \
  -d "grant_type=password" \
  -d "client_id=admin-cli" \
  -d "username=admin" \
  -d "password=admin" | jq -r '.access_token // empty')

if [ -z "$ADMIN_TOKEN" ]; then
  echo -e "${RED}Error: Failed to get admin token${NC}"
  exit 1
fi

REALM_EXISTS=$(curl -s -o /dev/null -w "%{http_code}" \
  "http://localhost:8180/admin/realms/sillyseal" \
  -H "Authorization: Bearer $ADMIN_TOKEN")

if [ "$REALM_EXISTS" != "200" ]; then
  echo -e "${YELLOW}Realm doesn't exist. Please import it manually:${NC}"
  echo ""
  echo "1. Open: http://localhost:8180/admin"
  echo "2. Login: admin / admin"
  echo "3. Click realm dropdown → Create Realm"
  echo "4. Browse and select: keycloak/realm-export.json"
  echo "5. Click Create"
  echo ""
  read -p "Press Enter after importing the realm..."
  echo ""
else
  echo -e "${GREEN}✓ Realm already exists${NC}"
  echo ""
fi

# Setup Keycloak service account
echo -e "${YELLOW}Setting up Keycloak service account...${NC}"
./scripts/setup-keycloak.sh

echo ""

# Create test users
echo -e "${YELLOW}Creating test users...${NC}"
./scripts/create-test-users.sh

echo ""

# Check for .env file
if [ ! -f .env ]; then
  echo -e "${YELLOW}Creating .env file...${NC}"

  # Get the client secret
  CLIENT_SECRET=$(curl -s -X GET "http://localhost:8180/admin/realms/sillyseal/clients?clientId=spring-admin" \
    -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.[0].id')

  CLIENT_SECRET=$(curl -s -X GET "http://localhost:8180/admin/realms/sillyseal/clients/$CLIENT_SECRET/client-secret" \
    -H "Authorization: Bearer $ADMIN_TOKEN" | jq -r '.value')

  cat > .env << EOF
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5122/platform_db
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres

# Cloudinary (replace with your actual credentials)
CLOUDINARY_CLOUD_NAME=dummy
CLOUDINARY_API_KEY=dummy
CLOUDINARY_API_SECRET=dummy

# Keycloak
KEYCLOAK_CLIENT_SECRET=$CLIENT_SECRET

# RabbitMQ
RABBITMQ_HOST=localhost
RABBITMQ_PORT=6000
RABBITMQ_USERNAME=user
RABBITMQ_PASSWORD=password
EOF

  echo -e "${GREEN}✓ .env file created${NC}"
  echo -e "${YELLOW}⚠ Remember to update Cloudinary credentials in .env${NC}"
else
  echo -e "${GREEN}✓ .env file already exists${NC}"
fi

echo ""
echo -e "${BLUE}=========================================="
echo -e "${GREEN}  ✓ Setup Complete!${NC}"
echo -e "${BLUE}==========================================${NC}"
echo ""
echo "Next steps:"
echo ""
echo "1. Start the backend:"
echo -e "   ${YELLOW}./gradlew bootRun${NC}"
echo ""
echo "2. Or open in your IDE and run SillySealPlatformApplication"
echo ""
echo "3. The backend will be available at:"
echo "   http://localhost:8080"
echo ""
echo "Test users:"
echo "   Admin:     test/test"
echo "   Developer: developer/developer"
echo ""
echo "Services:"
echo "   Keycloak:  http://localhost:8180 (admin/admin)"
echo "   RabbitMQ:  http://localhost:15672 (guest/guest)"
echo ""
