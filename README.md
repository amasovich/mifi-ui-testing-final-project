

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

4. Запустить эмулятор (из Android Studio или):

```bash
emulator -list-avds
emulator -avd Pixel_7_API_34
```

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