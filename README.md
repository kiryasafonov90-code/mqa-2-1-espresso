# Домашнее задание 2.1. Автоматизация тестирования мобильных приложений

## Экран с вкладками

Тест Espresso выполняет три шага.

1. Открывает приложение и проверяет, что выбрана `TAB 1` и видно `Page: 1`.
2. Нажимает на `TAB 2`.
3. Проверяет, что выбрана `TAB 2` и видно `Page: 2`.

**Результат — один тест прошёл на эмуляторе Android 12.** [Код теста](app/src/androidTest/java/com/netology/tabbedapplication/TabsTest.java) · [Результат запуска](https://github.com/kiryasafonov90-code/mqa-2-1-espresso/actions/workflows/android.yml)

Тест написан вручную. Локальный эмулятор не запустился, поэтому ручную проверку и запись через Espresso Test Recorder выполнить не удалось.

<details>
<summary>Как запустить тест на Windows</summary>

Откройте корень репозитория в Android Studio. Для проекта нужны JDK 11, Android SDK Platform 31, Build-Tools 30.0.2 и запущенный эмулятор. Из корня репозитория выполните команду.

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest '-Pandroid.testInstrumentationRunnerArguments.class=com.netology.tabbedapplication.TabsTest'
```

</details>

[Исходный проект `hw_app` от Нетологии](https://github.com/netology-code/mqa-homeworks/tree/mqa-video/2.1%20auto/hw_app)
