# Kubernetes манифесты

В каталоге представлены примеры манифестов для развёртывания всех сервисов приложения в Kubernetes‑кластер. Файлы можно
применить с помощью команды `kubectl apply -f k8s/` из корня репозитория. Все манифесты адаптированы для демонстрации
и могут быть изменены под конкретные требования (например, использование секретов для баз данных, PVC для PostgreSQL и т.д.).

Состав:

* `postgres-deployment.yaml` — деплоймент и сервис для PostgreSQL с тремя базами данных.
* `rabbitmq-deployment.yaml` — деплоймент и сервис для RabbitMQ.
* `eureka-server-deployment.yaml` — деплоймент и сервис для сервера обнаружения Eureka.
* `gateway-service-deployment.yaml` — деплоймент и сервис API Gateway.
* `order-service-deployment.yaml` — деплоймент и сервис для Order Service.
* `carrier-service-deployment.yaml` — деплоймент и сервис для Carrier Service.
* `notification-service-deployment.yaml` — деплоймент и сервис для Notification Service.