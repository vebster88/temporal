# Temporal Java Example

Простейший пример использования Temporal с Workflow и Activity на Java.

## Структура проекта

- `HelloWorkflow.java` - интерфейс Workflow
- `HelloWorkflowImpl.java` - реализация Workflow, которая вызывает Activity
- `GreetingActivities.java` - интерфейс Activity
- `GreetingActivitiesImpl.java` - реализация Activity
- `HelloWorker.java` - Worker, который регистрирует Workflow и Activity

## Требования

- Java 11 или выше
- Maven 3.6+
- Temporal CLI или Docker (для запуска Temporal сервера)

## Установка и запуск

1. Установите Temporal CLI или запустите Temporal сервер через Docker:
   ```bash
   temporal server start-dev
   ```

2. Скомпилируйте проект:
   ```bash
   mvn clean compile
   ```

3. Запустите приложение:
   ```bash
   mvn exec:java
   ```

## Результат

После запуска вы должны увидеть:
```
Workflow result: Hello, Temporal!
```

