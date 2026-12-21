# Домашнее задание 2.1. Автоматизация тестирования мобильных приложений

## 1. Android Studio

Android Studio установлена на ПК. Лекционный проект `lesson_sample_app` собрался в GitHub Actions и запустился на эмуляторе Android 12. Проверку APK на телефоне и запуск по USB пропустил, потому что Android-телефона у меня нет.

## 2. Экран с вкладками

Добавил тест Espresso в проект `hw_app`. Тест выполняет три шага.

1. Открывает приложение и проверяет, что выбрана `TAB 1` и видно `Page: 1`.
2. Нажимает на `TAB 2`.
3. Проверяет, что выбрана `TAB 2` и видно `Page: 2`.

**Результат — один тест прошёл на эмуляторе Android 12.** [Код теста](hw_app/app/src/androidTest/java/com/netology/tabbedapplication/TabsTest.java) · [Результат запуска](https://github.com/kiryasafonov90-code/mqa-2-1-espresso/actions/runs/50733570775)

Тест написан вручную. Локальный эмулятор не запустился, поэтому ручную проверку и запись через Espresso Test Recorder выполнить не удалось.

<details>
<summary>Как запустить тест на Windows</summary>

Откройте `hw_app` в Android Studio. Для проекта нужны JDK 11, Android SDK Platform 31, Build-Tools 30.0.2 и запущенный эмулятор. Из каталога `hw_app` выполните команду.

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest '-Pandroid.testInstrumentationRunnerArguments.class=com.netology.tabbedapplication.TabsTest'
```

</details>

[Исходные проекты Нетологии](https://github.com/netology-code/mqa-homeworks/tree/mqa-video/2.1%20auto)
