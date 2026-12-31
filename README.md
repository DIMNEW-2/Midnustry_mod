# DIMNEW Overlay

Основа Java-мода для **Mindustry v160.9**. После запуска игры в правом нижнем углу экрана показывается надпись **by DIMNEW**. Слой не перехватывает клики и не создаёт копию при загрузке новой карты.

## Требования

- Mindustry v160.9 или новее (сборка настроена на API v160.9).
- JDK 17 или новее.
- Интернет при первом запуске: Gradle Wrapper скачает Gradle, а сборка — `dependencies.jar` из релиза Mindustry.

## Сборка

```bash
./gradlew jar
```

В Windows:

```bat
gradlew.bat jar
```

Готовый мод будет здесь:

```text
build/libs/dimnew-overlay.jar
```

## Установка

1. Скопируйте `dimnew-overlay.jar` в папку `mods` в данных Mindustry.
2. Запустите игру и включите мод **DIMNEW Overlay**, если он не включён автоматически.
3. Перезапустите игру, если мод был добавлен во время её работы.

## Где менять мод

- Текст и положение надписи: `src/main/java/dimnew/DimnewMod.java`.
- Название, автор и минимальную версию игры: `mod.json`.
- Версию API для компиляции: `compileOnly 'Anuken:Mindustry:v160.9'` в `build.gradle`.

Для другого угла замените, например, `creditOverlay.bottom().right()` на `creditOverlay.top().left()`.

Новые блоки, предметы и юниты регистрируются в методе `loadContent()` класса `DimnewMod`.
