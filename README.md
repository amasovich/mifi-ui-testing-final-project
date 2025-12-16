

### 3.4. Appium/Android infra (что должно быть в README)

Добавьте в README раздел **“Mobile (Appium + Android Emulator)”** со списком шагов:

1. Установить **Android Studio**, поставить SDK + создать AVD (например Pixel 7 / API 34).
2. Установить Appium 2:

```bash
npm i -g appium
appium driver install uiautomator2
appium --version
```

3. Запустить Appium сервер:

```bash
appium --address 127.0.0.1 --port 4723
```

4. Запустить эмулятор из Android Studio:

Скрин что он запущен!

5. Проверить, что устройство видно:

```bash
adb devices
```

6. Установить Wikipedia APK (если не из PlayMarket):

```bash
adb install -r wikipedia.apk
```

7. Запуск тестов:

```bash
mvn test
```





Отлично, Инженер Берёза.
Делаем **SearchTest** аккуратно, стабильно и сразу в том виде, который **зачтётся по ТЗ**.

Ниже — **пошаговая реализация без спешки**, с объяснением *почему именно так*.

---

# 🎯 Цель SearchTest

Реализовать **первый прикладной мобильный сценарий**:

```
Given приложение запущено
When пользователь вводит поисковый запрос "Java"
Then отображается список результатов поиска
```

Это:

* полноценный сценарий по ТЗ
* основа для OpenArticleTest
* максимально стабильный тест

---

# 🧱 Архитектура (фиксируем сразу)

### Структура пакетов (у вас она уже есть — не меняем)

```
mobile
 ├─ base
 │   └─ BaseMobileTest
 ├─ pages
 │   ├─ MainPage
 │   ├─ SearchPage   ← ДОБАВЛЯЕМ
 │   └─ ArticlePage
 └─ tests
     ├─ AppLaunchTest
     └─ SearchTest   ← ДОБАВЛЯЕМ
```


# ✅ Что проверить перед запуском

1. Appium **запущен**

   ```
   npx appium
   ```

2. Эмулятор **запущен**

   ```
   emulator-5554
   ```

3. В `mobile-test.properties`

   ```
   mobile.noReset=false
   ```

4. Запуск:

    * ПКМ по `хххххTest`
    * Run

