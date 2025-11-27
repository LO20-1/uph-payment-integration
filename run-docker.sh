docker build . -t uph-payment-integration-base-image
docker build -f payment-service/Dockerfile . -t uph-payment-integration-payment-service
docker compose down 
docker compose up -d