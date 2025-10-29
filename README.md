# MinNthService

Java Spring Boot сервис для поиска N-го минимального числа из XLSX файла.

## 📝 Описание

Сервис:

- Принимает путь к локальному XLSX файлу и число N
- В файле в первом столбце должны быть целые числа
- Возвращает N-ое минимальное число (по значению)
- Реализует алгоритм QuickSelect для поиска без сортировки
- Swagger UI для тестирования API

---

## 🚀 Сборка и запуск

### 1. Клонирование репозитория

```bash
git clone https://github.com/<ваш-username>/MinNthService.git
cd MinNthService
```
### 2. Сборка проекта
```bash
./gradlew build
```

### 3. Запуск приложения
```bash
./gradlew bootRun
```
После запуска сервер доступен по адресу: http://localhost:8080

---

## 🧭 Тестирование через Swagger

 **_Swagger UI:_** http://localhost:8080/swagger-ui.html

 * Выберите эндпоинт: GET /api/min-nth
 * Введите:
   + filePath — путь к XLSX файлу на вашем компьютере
   + n — номер минимального числа
 * Нажмите Execute

 **_Пример:_**

 filePath = D:\Andrey\IT\test.xlsx

 n = 10

 Swagger вернёт 10-е минимальное число по значению.

***Тестирование через curl***
```bash
curl -X GET "http://localhost:8080/api/min-nth?filePath=D:\Andrey\IT\test.xlsx&n=10" -H "accept: */*" 
```
**_Пример ответа:_**

31

## 🧰 Требования
 * Java 17+
 * Gradle (или встроенный wrapper ./gradlew)
 * Apache POI (включён в зависимости Gradle)
 * Spring Boot 3+
