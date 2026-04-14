# Транспортные модели Task — 2026-04-14

## Задача
Написать транспортные модели для сущности Task с полями: id, title, description, status, priority.

## Research
- Проект пустой, Kotlin/JVM, пакет com.khan366kos
- kotlinx.serialization (@Serializable)
- Конвенции установлены с нуля

## План
14 файлов в пакете com.khan366kos.task.transport:
- enums/: TaskStatus, TaskPriority
- objects/: CreatableTask, UpdatableTask, TaskResponseDto
- queries/: GetTaskQuery, ListTasksQuery
- commands/: CreateTaskCommand, UpdateTaskCommand, DeleteTaskCommand
- responses/: CreateTaskResponseDto, ReadTaskResponseDto, UpdateTaskResponseDto, DeleteTaskResponseDto, ListTasksResponseDto

## Реализовано
Базовый путь: src/main/kotlin/com/khan366kos/task/transport/
Создано 14 файлов согласно плану.

## Статус
Done