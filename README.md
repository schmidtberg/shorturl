# ShortUrl Service

## Описание
Сервис коротких ссылок, реализованный на Spring Boot. Позволяет создавать короткие ссылки из длинных URL и осуществлять редиректы.

---

## Как пользоваться сервисом

API доступно по пути `/api`. Поддерживаются следующие основные команды:

- **POST /api/shorten**

  Создание короткой ссылки.

  **Тело запроса** (JSON):

{
"originalUrl": "https://example.com",
"maxClicks": 100,
"lifetimeDays": 30
}


Заголовок должен содержать: `X-User-UUID` — уникальный идентификатор пользователя.

**Ответ:**

{
"shortCode": "abc123"
}


- **GET /api/{code}**

Редирект пользователя по короткому коду `{code}` на оригинальный URL. Если короткая ссылка не найдена либо истекла, возвращается 404.

---

## Как протестировать код

1. Клонируйте репозиторий:

git clone https://github.com/yourusername/your-repository.git
cd your-repository


2. Соберите проект Maven:

mvn clean install


3. Запустите Spring Boot приложение:

mvn spring-boot:run


Приложение будет доступно по адресу `http://localhost:8080`.

4. Используйте curl или Postman для тестирования API.

Пример запроса создания короткой ссылки:

curl -X POST http://localhost:8080/api/shorten
-H "Content-Type: application/json"
-H "X-User-UUID: your-uuid"
-d '{"originalUrl":"https://example.com","maxClicks":10,"lifetimeDays":7}'


5. Проверьте редирект по короткому коду:

curl -v http://localhost:8080/api/abc123


---
Автор: Алексей Шмидтберг
Дата: 2025-11-10