MARKET — Android-приложение

Приложение открывает при запуске:
https://market.yandex.ru/cc/BsY9ps

СБОРКА ЧЕРЕЗ GITHUB (БЕЗ ANDROID STUDIO)

1. Создай новый репозиторий на https://github.com/new . Например, MarketApp.
   Можно выбрать Public или Private. Не добавляй README, .gitignore или License,
   чтобы репозиторий был пустым.
2. Распакуй архив и загрузи ВСЁ содержимое папки MarketApp в корень репозитория
   через Add file → Upload files. Важно: папка .github тоже должна загрузиться.
3. Нажми Commit changes.
4. Открой вкладку Actions в репозитории.
5. Выбери слева Build Android APK. Если сборка не стартовала автоматически,
   нажми Run workflow → Run workflow.
6. Дождись зелёной галочки у запуска сборки.
7. Открой завершённый запуск и найди раздел Artifacts внизу.
8. Скачай Market-Android-APK.zip и распакуй его. Внутри будет app-debug.apk.
9. Передай app-debug.apk на Android-телефон и установи. При необходимости
   разреши установку приложений из этого источника в настройках Android.

Если сборка упала, открой запуск Actions, раскрой красный шаг и пришли скриншот ошибки.
