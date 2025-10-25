## Сборка проекта (Quick start)

- Требования: установленная Android Studio (используем её JBR). В проекте уже задано `org.gradle.java.home=/Applications/Android Studio.app/Contents/jbr/Contents/Home` в `gradle.properties`.
- Сборка + тесты + генерация Allure и копирование отчёта в `reports/`:

```bash
cd "/Users/borodovskikhmail.ru/AndroidStudioProjects/API-diplom"
./gradlew clean test allureReport --no-daemon
rm -rf reports && mkdir -p reports && \
  cp -R build/reports/allure-report/allureReport reports/allure
```

- Просмотр Allure-отчёта:

```bash
python3 -m http.server 8787 -d "/Users/borodovskikhmail.ru/AndroidStudioProjects/API-diplom/reports"
open http://localhost:8787/allure/index.html
```

## API testing (Ktor Client) — JSONPlaceholder

### 1) Environment
- macOS, JDK 17 (используется JBR Android Studio):
  - проектная привязка: `org.gradle.java.home=/Applications/Android Studio.app/Contents/jbr/Contents/Home` в `gradle.properties`
- Gradle Wrapper: Gradle 8.10.2 (уже сгенерирован: `./gradlew`)

### 2) Навигация по проекту
- Тестовые запросы IDE HTTP Client: `jsonplaceholder/requests.http` (6 кейсов — 3 метода × успех/ошибка)
- Интеграционные тесты Ktor Client (JUnit5): `src/test/kotlin/JsonPlaceholderClientTest.kt`
- Allure отчёт: `reports/allure/index.html` (собирается автоматически задачей `allureReport`)

### 3) Зависимости (ключевые)
- Ktor Client: core, cio, content-negotiation, kotlinx-json
- JUnit5
- Allure: `io.qameta.allure` плагин + `allure-junit5`

### 4) Запуск тестов
```bash
cd "/Users/borodovskikhmail.ru/AndroidStudioProjects/API-diplom"
./gradlew clean test allureReport --no-daemon
```

После выполнения команды Allure HTML будет в `build/reports/allure-report/allureReport` и продублирован в `reports/allure`.

### 5) Просмотр отчетов
- Открыть локально через файл (может блокироваться браузером) или поднять локальный HTTP-сервер:
```bash
python3 -m http.server 8787 -d "/Users/borodovskikhmail.ru/AndroidStudioProjects/API-diplom/reports"
# затем в браузере:
open http://localhost:8787/allure/index.html
```

В проекте целевой каталог отчётов: `reports/`.

### 6) Что покрыто тестами
- 3 метода JSONPlaceholder:
  - GET `/posts/1` (успех 200) и GET несуществующего ресурса `/postz/1` (ошибка 404)
  - POST `/posts` (успех 201) и POST `/postz` (ошибка 404)
  - PUT `/posts/1` (успех 200) и PUT `/postz/1` (ошибка 404)

### 7) Примечания
- Если Gradle не запускается из-за JDK — убедитесь, что Android Studio установлена, и путь JBR актуален в `gradle.properties`.
- Для ручной проверки без тестов используйте `jsonplaceholder/requests.http` (встроенные `client.test(...)` валидируют статусы/JSON).


