# Домашнее задание 2.1. Автоматизация тестирования мобильных приложений

## Задача 2. Экран с вкладками

Тест `TabsTest` открывает `MainActivity`, проверяет, что `TAB 1` выбрана и виден текст `Page: 1`, нажимает `TAB 2` и проверяет, что она выбрана и виден текст `Page: 2`.

[Код теста](hw_app/app/src/androidTest/java/com/netology/tabbedapplication/TabsTest.java)

GitHub Actions собрал оба проекта, запустил лекционное приложение на эмуляторе Android 12 (API 31) и успешно выполнил один тест `TabsTest`. [Результат запуска](https://github.com/kiryasafonov90-code/mqa-2-1-espresso/actions/runs/50733570775)

Тест Espresso написан вручную. Ручная проверка и запись в Espresso Test Recorder остались открытыми. При локальной попытке запуска эмулятор сообщил, что аппаратное ускорение недоступно.

## Как запустить

Понадобятся JDK 11, Android SDK Platform 31, Android SDK Build-Tools 30.0.2 и запущенный эмулятор с API 23 или выше. В Android Studio откройте каталог `hw_app` как отдельный проект и установите JDK 11 в настройках Gradle. В Windows из каталога `hw_app` выполните:

```powershell
.\gradlew.bat :app:assembleDebug :app:assembleDebugAndroidTest
.\gradlew.bat :app:connectedDebugAndroidTest '-Pandroid.testInstrumentationRunnerArguments.class=com.netology.tabbedapplication.TabsTest'
```

Для ручной проверки откройте приложение, проверьте начальное состояние `TAB 1` / `Page: 1`, нажмите `TAB 2` и проверьте `Page: 2`. Для записи сценария используйте меню Android Studio **Run → Record Espresso Test**.

## Задача 1. Android Studio

Android Studio установлена. Лекционный проект находится в `lesson_sample_app`. Установка APK и запуск через USB на физическом Android-устройстве остались открытыми из-за отсутствия телефона.

Исходные проекты — [Нетология, ветка mqa-video](https://github.com/netology-code/mqa-homeworks/tree/mqa-video/2.1%20auto).
