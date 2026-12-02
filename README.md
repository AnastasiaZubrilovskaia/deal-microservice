# Deal

Микросервис для оформления кредитных заявок. Cохранение клиента и заявки в БД, получение
предложений из calculator, выбор предложения и полный расчёт через calculator.

## Требования

- JDK 21
- PostgreSQL
- Запущенный сервис `calculator` (по умолчанию `http://localhost:8000`)

База данных `deal` должна быть создана заранее. Таблицы создаёт Liquibase при запуске приложения.

## Настройка

Создаnm локальный файл `.env`:

```properties
DB_URL=jdbc:postgresql://localhost:5432/deal
DB_USER=postgres
DB_PASSWORD=password
CALCULATOR_URL=http://localhost:8000
```

## Запуск

Из корня проекта:

```powershell
.\mvnw.cmd spring-boot:run
```

## API

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Создание заявки: `POST /deal/statement`
- Выбор предложения: `POST /deal/offer/select`

Пример тела запроса для `POST /deal/statement`:

```json
{
  "amount": 400000,
  "term": 12,
  "firstName": "Ivan",
  "lastName": "Ivanov",
  "middleName": "Ivanovich",
  "birthdate": "2000-01-01",
  "passportSeries": "1234",
  "passportNumber": "567890",
  "email": "ivan@example.com"
}
```

## Тесты

```powershell
.\mvnw.cmd test
```

Процент покрытия тестами: 70%
