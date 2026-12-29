# E.L.B.I

Android-проект интерфейса умного дома. В репозитории собраны пять экранов, 12 карточек для работы с комнатами и устройствами, иконки и шрифты. Интерфейс выполнен на Android Views с использованием XML и Material Components.

**Состояние проекта** — прототип с навигацией. При запуске открывается «Мой дом». Показания датчиков и статусы устройств заданы в XML. Нижнее меню переключает пять экранов. Кнопка «Назад» возвращает на главную. Приложение не подключается к хабу, не записывает звук и не выполняет сценарии.

<img src="docs/home.png" alt="Главный экран на эмуляторе Android 16" width="270" />

## Экраны

| Раздел | Разметка | Класс фрагмента |
| --- | --- | --- |
| Мой дом | [fragment_home.xml](app/src/main/res/layout/fragment_home.xml) | [HomeFragment.kt](app/src/main/java/com/example/elbi/HomeFragment.kt) |
| Устройства | [fragment_add.xml](app/src/main/res/layout/fragment_add.xml) | [AddFragment.kt](app/src/main/java/com/example/elbi/AddFragment.kt) |
| Голосовой ассистент | [fragment_elbi.xml](app/src/main/res/layout/fragment_elbi.xml) | [ElbiFragment.kt](app/src/main/java/com/example/elbi/ElbiFragment.kt) |
| Сценарии | [fragment_scenarios.xml](app/src/main/res/layout/fragment_scenarios.xml) | [ScenariosFragment.kt](app/src/main/java/com/example/elbi/ScenariosFragment.kt) |
| Настройки | [fragment_settings.xml](app/src/main/res/layout/fragment_settings.xml) | [SettingsFragment.kt](app/src/main/java/com/example/elbi/SettingsFragment.kt) |

Каждый класс наследует `Fragment` и передаёт свой XML-макет в конструктор. [MainActivity](app/src/main/java/com/example/elbi/MainActivity.kt) переключает фрагменты в `FragmentContainerView`. Повторный выбор текущей вкладки сохраняет её экземпляр. После поворота экрана открытая вкладка восстанавливается. Логика управления устройствами пока не реализована.

Карточки в [res/layout](app/src/main/res/layout) сгруппированы по назначению. Две формы добавляют комнату и устройство, шесть макетов предназначены для редактирования устройств, ещё четыре показывают климат, освещение, шторы и термостат.

## Запуск

Для локальной сборки использованы JDK 21, Android SDK Platform 37, Build Tools 36.0.0 и Gradle Wrapper 9.6.0. Минимальная версия Android — 8.0 (API 26). Версии библиотек зафиксированы в [libs.versions.toml](gradle/libs.versions.toml).

```powershell
git clone https://github.com/benedIbiskit/E.L.B.I.git
Set-Location E.L.B.I
```

Откройте в Android Studio папку с `settings.gradle.kts`, выберите JDK 21 для Gradle и дождитесь синхронизации. Укажите путь к SDK через Android Studio или переменную `ANDROID_HOME`. Выберите устройство API 26 или новее и запустите конфигурацию `app`.

Для сборки из PowerShell задайте `JAVA_HOME` и выполните команду

```powershell
.\gradlew.bat assembleDebug
```

Готовый APK находится в `app/build/outputs/apk/debug/app-debug.apk`. Файл `local.properties`, ключи подписи и результаты сборки исключены из Git.

## Проверки

```powershell
.\gradlew.bat testDebugUnitTest lintDebug
.\gradlew.bat connectedDebugAndroidTest
```

Локальный тест проверяет пять пунктов меню, уникальность их идентификаторов, наличие подписей и иконок. Инструментальные тесты требуют эмулятор или подключённое устройство. Они проверяют разметку экранов и карточек, переходы между вкладками, повторный выбор вкладки, восстановление экрана после пересоздания Activity и возврат на главную. Отчёты Gradle находятся в `app/build/reports/`.
