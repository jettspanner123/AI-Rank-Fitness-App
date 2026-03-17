#!/bin/bash

export ACENDLY_DATABASE_NAME="db_acendly"
export ACENDLY_DATABASE_URL="jdbc:postgresql://localhost:5432/$ACENDLY_DATABASE_NAME"
export ACENDLY_DATABASE_USERNAME="postgres"
export ACENDLY_DATABASE_PASSWORD="123456"
export ACENDLY_ENV="dev"
export ACENDLY_JWT_SECRET_KEY="3d32da8832dfb66d77e7a99c0a8f103860a72388e2397e32c261548233a80237966ad8d525e60d869276d0d92f8d1ed4dace98cef8bfda6356d973a7e6019d53"

# shellcheck disable=SC2028
echo "============================================"
echo "Acendly Dev Environment Variables Setup Script"
echo "============================================"
echo ""
echo "✅ ACENDLY_DATABASE_NAME set"
echo "✅ ACENDLY_DATABASE_URL set"
echo "✅ ACENDLY_DATABASE_USERNAME set"
echo "✅ ACENDLY_DATABASE_PASSWORD set"
echo "✅ ACENDLY_ENV set"
echo "✅ ACENDLY_JWT_SECRET_KEY set"