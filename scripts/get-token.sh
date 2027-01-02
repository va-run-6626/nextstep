#!/usr/bin/env bash
set -euo pipefail
#This script prints token for us

ISSUER=http://localhost:8082/realms/nextstep
CLIENT_ID=nextstep-web
USER_NAME=${1:-testuser}
PASSWORD=test

curl -s $ISSUER/protocol/openid-connect/token \
  -d grant_type=password \
  -d client_id="$CLIENT_ID" \
  -d username="$USER_NAME" \
  -d password="$PASSWORD" \
  | jq -r .access_token