# ВАЖНО: Gradle Wrapper JAR

Для работы автоматической сборки необходим файл `gradle-wrapper.jar`.

## Как получить gradle-wrapper.jar:

### Вариант 1: Скачать напрямую
Скачайте файл по ссылке:
https://github.com/gradle/gradle/raw/master/gradle/wrapper/gradle-wrapper.jar

И поместите его в папку: `LoaderApp/gradle/wrapper/gradle-wrapper.jar`

### Вариант 2: Сгенерировать локально (если есть Gradle)
```bash
cd LoaderApp
gradle wrapper
```

### Вариант 3: GitHub Actions сам скачает (рекомендуется)
Если вы загрузите проект без этого файла, первая сборка может упасть,
но вы можете добавить в workflow автоматическое скачивание.

## Размер файла
Примерно 60 КБ - очень маленький файл.

## Зачем он нужен?
Gradle Wrapper позволяет запускать сборку без предустановленного Gradle.
Он автоматически скачивает нужную версию Gradle при первом запуске.
