# Task: Transport Models for User

## Date: 2026-04-13

## Task Description
Создать транспортные модели для сущности User с полями id, name, age в соответствии с инвариантами стека и правилами CQRS.

## Research Summary
- Проект находится на начальной стадии разработки
- Сущность User не определена
- Транспортные модели отсутствуют
- Требуется создание всей структуры с нуля

## Plan
Создать сущность User и все необходимые транспортные модели (DTO) для CRUD операций и поиска.

## Что реализовано

### Сущность
- `src/main/kotlin/com/example/user/domain/User.kt` - сущность User с полями id, name, age

### Транспортные модели

#### CreatableUser
- `src/main/kotlin/com/example/user/dto/creatable/CreatableUser.kt`
- Поля: name (обязательное), age (обязательное)
- id не используется (формируется на бэкенде)

#### UpdatableUser
- `src/main/kotlin/com/example/user/dto/updatable/UpdatableUser.kt`
- Поля: id (обязательное), name (необязательное), age (необязательное)

#### UserResponseDto
- `src/main/kotlin/com/example/user/dto/response/UserResponseDto.kt`
- Поля: id, name, age (все обязательные и не nullable)

#### GetUserIdQuery
- `src/main/kotlin/com/example/user/dto/query/GetUserIdQuery.kt`
- Поле: getUserId (обязательное)

#### ListUsersQuery
- `src/main/kotlin/com/example/user/dto/query/ListUsersQuery.kt`
- Поля: getUserId, name, age (необязательные), page, pageSize (с дефолтными значениями)

#### CreateUserCommand
- `src/main/kotlin/com/example/user/dto/command/CreateUserCommand.kt`
- Поле: createUser (объект CreatableUser)

#### UpdateUserCommand
- `src/main/kotlin/com/example/user/dto/command/UpdateUserCommand.kt`
- Поле: updateUser (объект UpdatableUser)

#### DeleteUserIdCommand
- `src/main/kotlin/com/example/user/dto/command/DeleteUserIdCommand.kt`
- Поле: deleteUserId (обязательное)

#### Ответы
- `src/main/kotlin/com/example/user/dto/response/CreateUserResponseDto.kt`
- `src/main/kotlin/com/example/user/dto/response/ReadUserResponseDto.kt`
- `src/main/kotlin/com/example/user/dto/response/UpdateUserResponseDto.kt`
- `src/main/kotlin/com/example/user/dto/response/DeleteUserIdResponseDto.kt`
- `src/main/kotlin/com/example/user/dto/response/ListUsersResponseDto.kt`

## Требования к реализации
- Все классы аннотированы `@Serializable`
- Все поля аннотированы `@SerialName` с camelCase
- Необязательные поля имеют тип nullable со значением null по умолчанию
- Не использованы spread поля объектов сущности напрямую в командах
- Все ответы имеют поле messageType

## Проблемы и откаты
- Не было

## Статус: Done
