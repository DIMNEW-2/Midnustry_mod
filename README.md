# DIMNEW Overlay

Основа Java-мода для **Mindustry v160.9** для ПК и Android. После запуска игры в правом нижнем углу экрана показывается надпись **by DIMNEW**. Слой не перехватывает клики и не создаёт копию при загрузке новой карты.

## Требования

- Mindustry v160.9 или новее (сборка настроена на API v160.9).
- JDK 17 или новее.
- Интернет при первом запуске: Gradle Wrapper скачает Gradle, а сборка — `dependencies.jar` из релиза Mindustry.
- Для Android-сборки нужен Android SDK с build-tools `37.0.0` и platform `android-37.0`. Путь к SDK нужно указать через `ANDROID_HOME` или `ANDROID_SDK_ROOT`.

## Сборка для ПК

```bash
./gradlew jar
```

В Windows:

```bat
gradlew.bat jar
```

Получится desktop-only файл:

```text
build/libs/dimnew-overlay-desktop.jar
```

Android SDK для этой команды не нужен.

## Сборка для ПК и Android

Для универсальной сборки нужен Android SDK. Затем выполните:

```bash
./gradlew deploy
```

В Windows:

```bat
gradlew.bat deploy
```

Команда `deploy` также собирает desktop-JAR и создаёт универсальный файл:

```text
build/libs/dimnew-overlay.jar           # ПК и Android
build/libs/dimnew-overlay-desktop.jar   # только ПК
```

Универсальный JAR содержит обычные `.class` для ПК и `classes.dex` для Android. Его можно использовать на обеих платформах. Если нужны другие версии Android SDK, переопределите свойства:

```bash
./gradlew deploy -PandroidSdkVersion=35.0 -PandroidBuildVersion=35.0.0
```

## Установка

1. ПК: скопируйте `dimnew-overlay-desktop.jar` или универсальный `dimnew-overlay.jar` в папку `mods` данных Mindustry.
2. Android: скопируйте **универсальный** `dimnew-overlay.jar` в:
   ```text
   /storage/emulated/0/Android/data/io.anuke.mindustry/files/mods/
   ```
   Desktop-only файл на Android не использовать.
3. Запустите игру и включите мод **DIMNEW Overlay**, если он не включён автоматически.
4. Перезапустите игру, если мод был добавлен во время её работы.

JAR — это архив с скомпилированными классами. Не нужно распаковывать его или переименовывать в ZIP.

## Где менять мод

- Текст и положение надписи: `src/main/java/dimnew/DimnewMod.java`.
- Название, автор и минимальную версию игры: `mod.json`.
- Версию API для компиляции: `compileOnly 'Anuken:Mindustry:v160.9'` в `build.gradle`.
- Версии Android SDK: `gradle.properties`.

Для другого угла замените, например, `creditOverlay.bottom().right()` на `creditOverlay.top().left()`.

Новые блоки, предметы и юниты регистрируются в методе `loadContent()` класса `DimnewMod`.
