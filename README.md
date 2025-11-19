# Temporal Java Example

Простейший пример использования Temporal с Workflow и Activity на Java.

## Структура проекта

- `HelloWorkflow.java` - интерфейс Workflow
- `HelloWorkflowImpl.java` - реализация Workflow, которая вызывает Activity
- `GreetingActivities.java` - интерфейс Activity
- `GreetingActivitiesImpl.java` - реализация Activity
- `HelloWorker.java` - Worker, который регистрирует Workflow и Activity и обрабатывает задачи
- `HelloClient.java` - Client, который запускает Workflow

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

3. **Запустите Worker** (в отдельном терминале):
   ```powershell
   mvn exec:java "-Dexec.mainClass=HelloWorker"
   ```
   Worker будет слушать задачи из очереди `hello-task-queue`.

4. **Запустите Client** (в другом терминале):
   ```powershell
   mvn exec:java "-Dexec.mainClass=HelloClient"
   ```
   Client запустит Workflow и выведет результат.

**Примечание:** В PowerShell обязательно используйте кавычки вокруг параметра `-Dexec.mainClass`, иначе параметр не будет передан в Maven.

## Результат

После запуска Client вы должны увидеть:
```
Workflow result: Hello, Temporal and OMS team!
```

**Важно:** Worker должен быть запущен до запуска Client, иначе Workflow не сможет выполниться.

