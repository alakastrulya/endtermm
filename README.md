# endterm — Spring Boot REST API (приют для животных)

Учебный проект: REST API на **Spring Boot 3** с PostgreSQL, Liquibase и Docker. Предметная область — животные, компании и спонсоры.

## Сущности

| Сущность | Поля |
|---|---|
| **Animals** | id, name, type, age |
| **Company** | id, name, age, quantityOfAnimals |
| **Sponsor** | id, name, bank, company |

## API

CRUD для `/animals`, `/company`, `/sponsor`:

| Метод | Путь | Описание |
|---|---|---|
| GET | `/{ресурс}` | список |
| GET | `/{ресурс}/{id}` | по id |
| POST | `/{ресурс}` | создать |
| PUT | `/{ресурс}/{id}` | изменить |
| DELETE | `/{ресурс}/{id}` | удалить |

## Технологии

Java 17 · Spring Boot 3 (Web, Data JPA, Security) · PostgreSQL · Liquibase · Lombok · MapStruct · Docker

## Запуск

**Локально:** PostgreSQL на `localhost:5432` (база `postgres`), пароль — в `application.properties`, затем `./mvnw spring-boot:run`.

**Docker:**
```bash
./mvnw clean package -DskipTests
docker compose up --build
```
`docker-compose.yml` поднимает две PostgreSQL: основную (порт 2345) и тестовую (порт 4567).

> Заметки:
> - Spring Security подключён в `pom.xml`, но не настроен, поэтому все запросы требуют входа: логин `user`, пароль Spring печатает в консоли при старте.
> - В `application.properties` указан Liquibase changelog `db/changelog/db.changelog-master.xml`, но самого файла в репозитории нет — его нужно добавить или убрать эту настройку.
