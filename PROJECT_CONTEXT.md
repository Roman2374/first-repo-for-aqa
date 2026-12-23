# Контекст проекта aqa_super

> Живой документ. Читать перед началом любой работы по проекту и **обновлять после каждого изменения**
> (правила ведения — в `AGENTS.md`).
>
> Последнее обновление: **2026-12-23** (перенос изменений в `remote-starting-test-learn`, секреты убраны из коммита).

---

## 1. Что это за проект

Учебный проект UI-автотестов (курс Ивана Булгакова) на Selenide + JUnit 5 + Allure.
Тестируется демо-магазин `demowebshop.tricentis.com`, сайт ментора `ivanbulgakovqa.ru` и Wikipedia.
Есть удалённый запуск на Selenoid.

- Рабочая ветка на момент анализа: `allure-steps`
- Другие ветки: `main`, `javaBasic`, `page-object`, `webshop-tests`, `cart-test`, `allure-steps`
- Последние коммиты: `3a8fdb4 new homework of allure`, `6e48d86 homework JUnit v1 && refactors tests`, `075d7b0 new homework of java basic v2`
- На момент анализа в рабочем дереве были незакоммиченные правки (OWNER/Selenoid/AttachManager) — см. §7

## 2. Стек и версии

| Компонент | Версия |
|---|---|
| Java | 17 (Temurin 17.0.20.1) |
| Gradle | 8.14 (wrapper) |
| JUnit Jupiter | 5.10.2 |
| Selenide | 7.13.0 |
| Allure (adapter/plugin) | 2.32.0 / plugin 4.3.1, aspectjWeaver 1.9.25.1 |
| Datafaker | 2.7.0 |
| OWNER | 1.0.12 |
| Браузер локально | `edge` (из `local.properties`) |
| Удалённо | Selenoid, Chrome 152.0, video + VNC |

## 3. Структура

```
src/main/java/                      ДЗ по базовому Java, default package (Task_1..4, Main, Person)
src/test/java/ru/bulgakov/
├── webshop/
│   ├── TestBase.java               @BeforeAll конфиг браузера/remote, @AfterEach очистка + аттачи
│   ├── config/
│   │   ├── Config.java             URL-константы, getWebDriverConfig(), getSelenoidChromeOptions()
│   │   └── WebDriverConfig.java    OWNER-интерфейс (browser, browserSize, selenoid*, enableVideo/VNC)
│   ├── pages/                      WsWelcomePage, WsRegistrationPage, WsLoginPage,
│   │                               WsDesktopPage, WsOwnCheapComputerPage, WsShoppingCartPage
│   ├── steps/AuthSteps.java        регистрация нового пользователя через faker
│   ├── test/
│   │   ├── RegistrationTest.java   успешная регистрация (tag registration/positive)
│   │   ├── LoginTest.java          @Nested позитив + параметризованный негатив по /email.csv
│   │   └── CartTest.java           конфигурируемый ПК -> корзина, сверка имени/кол-ва/цены
│   └── util/AttachManager.java     скриншот, page source, console logs, video (Allure @Attachment)
├── mentor/
│   ├── qa/QaTest.java              цена менторства, переход на страницу Wikipedia
│   └── pages/                      BasePage, mentorPage/{WelcomeMentorPage, PaymentPage, WikipediaPage},
│                                   wikiPage/WikipediaArticlePage
└── junit/JunitTest.java            демо @MethodSource (печатает в консоль)

src/test/resources/
├── config/local.properties         локальный (в .gitignore): browser=edge, browserSize=1920x1080
├── config/local.properties.example шаблон local.properties (отслеживается)
├── config/remote.properties        локальный (в .gitignore): chrome 152.0 + selenoid ... + video/VNC
├── config/remote.properties.example шаблон remote.properties (отслеживается)
├── email.csv                       невалидные email для негативного логина
└── allure.properties               ПУСТОЙ файл
```

## 4. Как запускать

```bash
# свойство run (local | remote) прокидывается в JVM тестов через build.gradle
./gradlew test                 # remote (дефолт с 2026-12-22, Selenoid)
./gradlew test -Drun=local     # local (Edge из local.properties)
```

Проверено 2026-12-22: `gradlew test --tests "…CartTest.addItemToCardTest"` без `-Drun` → passed 24.57 s
(Selenoid); с `-Drun=local` → passed 6.96 s (локально). В IntelliJ: `Modify options → Add VM options`
→ `-Drun=local` в конфиге конкретного запуска; временные конфиги из gutter VM options не содержат,
поэтому идут по дефолту (remote).

Gradle-таски по тегам: `test`, `positiveTest` (positive), `loginTest` (login),
`negativeTest` (negative), `registrationTest` (registration), `cartTest` (cart).

**Актуально на 2026-12-22:** P0-2 (`-Drun` не доходил до JVM тестов) исправлен мостом в `build.gradle`.
P0-1 (кодировка при компиляции из консоли) ещё открыт: `gradlew compileTestJava` из консоли с JDK 17
ругается на `JunitTest.java:15: unmappable character ... for encoding windows-1251` (при
`JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8` компилируется чисто; в IntelliJ ошибки нет).

## 5. Архитектура и договорённости

- **Page Object + Fluent**: метод страницы возвращает либо `this`, либо следующую страницу; навигация
  выражается цепочкой вызовов в тесте.
- **Шаги** — `@Step` на методах страниц и `steps/*` для переиспользуемых сценариев.
- **Конфиг**: константы URL — в `Config`, окружение — через OWNER (`system:properties` + `classpath:config/${run}.properties`,
  `LoadType.MERGE`).
- **Allure**: у каждого теста `@DisplayName/@Owner/@Tag/@Severity/@Epic/@Feature/@Story/@Link/@Description`.
- **Таймауты**: значение задаётся одной константой `TestBase.TIMEOUT_DEFAULT = 60`; в каждом UI-тесте
  статический импорт `import static ru.bulgakov.webshop.TestBase.TIMEOUT_DEFAULT;` и
  `@Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)` (форма без `value =` не компилируется,
  т.к. `value` идёт вместе с `unit`). Аннотацию на класс `TestBase` не вешаем — таймаут per-test.
  `JunitTest` — не UI-тест, без `@Timeout`.
- **Аттачи** к каждому тесту (не только к упавшему): скриншот, HTML, console logs, видео.
- **Именование**: тесты `*Test`, страницы `Ws*Page` (webshop) / `*Page` (mentor).
- Язык шагов и комментариев — русский, идентификаторы — английский.

## 6. Найденные проблемы

### P0 — блокеры (подтверждено эмпирически)

1. **Сборка из консоли падает на кодировке.**
   `.\gradlew test` → `JunitTest.java:15: error: unmappable character (0x98) for encoding windows-1251`.
   Файлы в UTF-8, javac берёт cp1251. Нет настройки в `build.gradle`.
   Фикс: `tasks.withType(JavaCompile).configureEach { options.encoding = 'UTF-8' }`.
2. **`-Drun` не доходит до JVM тестов.** Проверено: при `gradlew test -Drun=local` внутри теста
   `System.getProperty("run") == null`. Gradle не прокидывает системные свойства сам.
   Следствие: `classpath:config/null.properties` → OWNER молча игнорирует отсутствующий источник
   (проверено на owner-1.0.12: все методы вернули `null`) → `Configuration.browser = null` → падение
   при создании драйвера с непонятной ошибкой.
   Фикс: `tasks.withType(Test).configureEach { systemProperty 'run', System.getProperty('run', 'local') }`
   + `@Config.DefaultValue` в `WebDriverConfig`.
   ✅ Подтверждено реальным прогоном владельца (2026-12-16):
   `NPE: Cannot invoke "String.toLowerCase(...)" because "browser.name" is null` в
   `WebDriverFactory.findFactory:108`, вызов из `AuthSteps.registerNewUser:15` через `CartTest.beforeEach:24`.

   🟡 2026-12-16, транспорт исправлен: в `build.gradle` добавлен
   `tasks.withType(Test).configureEach { systemProperty 'run', System.getProperty('run', 'local') }`.
   После этого `CartTest.addItemToCardTest` реально прошёл на Selenoid (24.9 s, видео
   `bb3e0ff6…mp4` отдаётся 200 OK, 471 КБ).
   ✅ 2026-12-22: `TestBase` читает `config.browser()/browserSize()/selenoid*()` и `Config.isRemote()`;
   в `build.gradle` проброшены `systemProperties System.getProperties()` + дефолт `run=remote`.
3. **Секреты в репозитории.** Логин/пароль Selenoid в открытом виде: `config/remote.properties:5-6`
   (файл в индексе, статус `AM`) и `@DefaultValue` в `WebDriverConfig.java`. Пароль считать скомпрометированным,
   тянуть из env/CI, `remote` собирать из `selenoidUrl/User/Password` (в properties URL без схемы `https://`).
   🟡 2026-12-16: секреты продублированы ещё и в `@DefaultValue` внутри `WebDriverConfig.java`
   (этот файл точно попадёт в git) — стало хуже, значения оттуда надо убрать.
   ✅ 2026-12-22: `TestBase` больше не содержит кредов литералами — собирает URL из `config.selenoid*()`.
   Остались `@DefaultValue` в `WebDriverConfig` и `remote.properties`.
   ✅ 2026-12-23: секреты убраны из отслеживаемых файлов ветки `remote-starting-test-learn`:
   `remote.properties` добавлен в `.gitignore`, вместо него добавлен `remote.properties.example`
   с placeholder-ами; из `WebDriverConfig` удалены `@DefaultValue` для `selenoidUrl`/`selenoidUser`/
   `selenoidPassword`. Секреты остаются только в локальном игнорируемом `remote.properties` и в
   приватном `aqa_super-transfer` (коммит `4a5c86a`) — пароль по-прежнему сменить.

### P1 — баги и хрупкость

4. `CartTest` помечен `@Tag("card")`, а таск `cartTest` фильтрует `"cart"` → прогон пустой.
   `positiveTest` захватывает и mentor-тесты (у них тоже `positive`).
5. `AttachManager.takeScreenshot()`/`pageSource()` дергают `getWebDriver()` без
   `WebDriverRunner.hasWebDriverStarted()` → падение в `@AfterEach`, если браузер не стартовал,
   маскирует реальную причину.
   ✅ Подтверждено (2026-12-16): в логе упавшего прогона висит suppressed
   `IllegalStateException: No webdriver is bound to current thread` из `TestBase.clearBrowser:34`
   (`Selenide.clearBrowserLocalStorage()`), оно же перекрывает исходный NPE в отчёте.
6. `addVideo()` прикрепляется всегда и содержит жёстко зашитый Selenoid-URL → битая ссылка при локальном
   запуске; `getVideoUrl()` при ошибке печатает стектрейс и возвращает `null` в HTML.
   ✅ Подтверждено 2026-12-16: видео локального прогона (`aee07084…mp4`, sessionId локального драйвера)
   отдаёт 404, видео удалённого прогона (`bb3e0ff6…mp4`) — 200 OK, 471 КБ.
   🟡 2026-12-22: владелец добавил `Config.isRemote()` и `AttachManager.addVideoIfRemote()` — локально
   видео больше не прикрепляется (проверено: в локальном `clearBrowser` только screenshot/page source/
   console logs), при remote прикрепляется (`.html` 199 байт с Selenoid-ссылкой). Осталось: host в
   `getVideoUrl()` захардкожен (`selenoid.ya-telemost.site:8443`), а сам `/video/<id>.mp4` теперь отдаёт
   401 без basic-auth и 200 с ним (проверено 2026-12-22) — ссылка в отчёте может не проигрываться
   без авторизации. Плюс нет guard `hasWebDriverStarted()` (см. п.5) — `sessionId()` может упасть,
   если драйвер не стартовал.
7. Конфиг частично мёртвый: `Configuration.browserSize` захардкожен в `TestBase:22`;
   `getSelenoidChromeOptions()` хардкодит версию/имя/таймаут/env/labels; `selenoid*`, `enableVideo`,
   `enableVNC` из properties нигде не читаются.
   🟡 2026-12-16: `@DefaultValue` в конфиг добавлены, но `getSelenoidChromeOptions()` по-прежнему
   хардкодит version/name/video/VNC, а `TestBase` — `browserSize` и remote URL.
   ✅ 2026-12-22: `TestBase` берёт `browserVersion`/`selenoidName`/`selenoidSessionTimeout`/
   `enableVideo`/`enableVNC` из конфига. `selenoidEnv`/`selenoidLabel` объявлены как `List<String>`
   (OWNER 1.0.12 не умеет `Map`-конвертер: `UnsupportedOperationException: Cannot convert ... to java.util.Map`),
   в `remote.properties` — `selenoidEnv=TZ=UTC`, `selenoidLabel=manual=true`; метки разбираются в `Map`
   в `Config.parseLabels()`. `browserSize`/`browser`/`selenoidUrl`/`selenoidUser`/`selenoidPassword` — из конфига.
8. `@Step("Ввод email - {email}")` и аналогичные именованные плейсхолдеры не раскрываются без
   `-parameters` у javac (Gradle его не включает) — в отчёте будет литерал `{email}`.
   ✅ Проверено 2026-12-22: в свежих allure-results плейсхолдеры уже раскрываются (в именах шагов
   реальные email/имена, литералов `{...}` нет) — `-parameters` не требуется (Allure/AspectJ берёт
   имена из отладочной информации).
9. `WsShoppingCartPage:33` сравнивает цену через `float` + `String.valueOf(double)` и подстрочный `text()`
   («1600.0» vs «1600.00») — проходит случайно, сломается на форматировании/валюте. Нужны `BigDecimal`
   и сравнение чисел.
10. Хрупкий mentor-блок: абсолютный XPath `/html/body/div[1]/div[42]/.../div/a` и
    `navButtonsInHeader.get(4)` в `WelcomeMentorPage`, `sleep(2000)` + `switchTo().window(1)`;
    `BasePage.switchToWindow` написан, но не используется; тест цены зависит от вёрстки Tilda.

### P2 — качество и структура

11. Состояние в page object: `WsOwnCheapComputerPage.totalPrice` и `itemQuantityResult` → не stateless,
    мешает параллельному запуску.
12. Копипаста: 4 почти одинаковых `select*AndGetPrice` (различие — только коллекция);
    `selectSoftwareAndGetPrice` не используется.
13. Нет общей базовой страницы: хедер (`div.header-links ul li a`) и `checkUserLoggedIn` продублированы
    в `WsLoginPage`/`WsRegistrationPage` (комментарий об этом в `WsOwnCheapComputerPage:130`).
14. `TestBase` в пакете `webshop`, но его наследует `mentor/QaTest` → логичнее `ru.bulgakov.core.BaseTest`.
15. Мусор/недоделки: `BasePage`/`WikipediaArticlePage` не задействованы, `JunitTest` печатает в консоль,
    `allure.properties` пустой, в `.gitignore` нет `allure-results/`, `allure-report/`, `.idea/`, `.proxyai/`,
    нет `README.md` и CI.
16. `src/main/java` в default package (`Task_1`…`Task_4`, `Main`) — нарушение конвенций, шум в проекте тестов.
17. Мелочи: путаница названий (`enterFirstName` / `getQuantityOfProduct` — «Установка количества»),
    `RegistrationTest:40` использует строковый URL вместо `Config.WEB_SHOP_URL`, `@Disabled`-тест с
    `TASK-1337`, тег `"mentor page"` с пробелом, опечатка «con sole» в `AttachManager:43`,
    скриншот снимается уже после очистки cookies/localStorage.
18. Флаки-риски: регистрация нового пользователя в `@BeforeEach` каждого теста + `@Timeout(30s)` при
    Selenoid с video/VNC; пять почти одинаковых Gradle-тасков можно свести к одному с `-DincludeTags`.
    ✅ 2026-12-22: `@Timeout(30s)` (было 7 method-level аннотаций) заменён на 60 s: значение вынесено
    в `TestBase.TIMEOUT_DEFAULT = 60` (`TestBase.java:17`), во все 4 тестовых класса добавлен
    статический импорт константы; на всех 7 UI-тестах —
    `@Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)`. Вариант с `@Timeout` на классе
    `TestBase` владелец отверг (нужен per-test таймаут).

### Дополнительно найдено 2026-12-16 (разбор падения запуска по `-Drun`)

19. В `WebDriverConfig` нет/не было метода `run()` и ни одного `@DefaultValue` → при отсутствии `-Drun` конфиг
    отдавал `null` на все ключи (OWNER молча пропускает несуществующий `config/null.properties`).
    ✅ 2026-12-16: `run()` + `@DefaultValue` добавлены владельцем; 2026-12-22: дефолт в `build.gradle`
    переключён на `remote` (`System.getProperty('run', 'remote')`), `-Drun=local` даёт local — оба сценария
    проверены прогоном `CartTest` (24.57 s remote / 6.96 s local).
    2026-12-22: владелец убрал `run()` из `WebDriverConfig` (метод не использовался) — `${run}` в
    `@Config.Sources` продолжает работать от системного свойства. `TestBase` переведён на
    `config.browserSize()`/`config.browser()`/`config.selenoid*()`; remote URL собирается через `Config.isRemote()`
    и двоеточие `user:pass@host` (проверено 2026-12-22: remote-прогон без `-Drun` проходит).

20. `config/remote.properties`: `selenoidUrl=selenoid.ya-telemost.site:8443/wd/hub` — без схемы и уже
    с `/wd/hub`. При сборке URL как в конспекте (`"https://" + user + ":" + pass + "@" + selenoidUrl + "/wd/hub"`)
    получится `.../wd/hub/wd/hub`. Нужно унифицировать: либо хост `host:port`, либо полный URL.
    ✅ 2026-12-22: владелец убрал `/wd/hub` из `remote.properties`, но забыл дописать его в `TestBase` →
    remote-прогон упал `404 page not found` на создании сессии. Исправлено: `TestBase:29-30` добавляет
    `/wd/hub`, `@DefaultValue` `selenoidUrl` — только `host:port`; remote `CartTest` снова passed (28 s).
21. Selenoid живой (проверено 2026-12-16): `GET https://selenoid.ya-telemost.site:8443/status` с basic auth →
    Selenoid 1.11.3, `ready:true`, 2 слота, браузер только `chrome 152.0`; без авторизации — 401 от nginx.
    Значит `browserVersion=152.0` валиден, а креды в remote-URL обязательны.
22. Особенности OWNER 1.0.12 (проверено): при `MERGE` источник, объявленный первым (`system:properties`),
    перекрывает файл (`-Dbrowser=firefox` → `firefox`); `@Config.DefaultValue` работает; переменные,
    переданные в `ConfigFactory.create(..., Map)`, **не** подставляются в `${run}` в `@Config.Sources`
    (вернулся default `chrome` вместо `edge` из файла), а `ConfigFactory.setProperty("run", ...)` — подставляется.
23. `CartTest` помечен `@Tag("card")`, поэтому таск `cartTest` (тег `cart`) не запустит ни одного теста.
    Лог с «1 test completed» означает, что запуск шёл через `--tests`/IDE, а не через `cartTest`.
24. `classpath:config/common.properties` объявлен в `@Config.Sources`, но файла нет → источник молча
    пропускается. Либо создать его под общие значения, либо убрать из списка.
    ✅ 2026-12-22: строка убрана из `WebDriverConfig` — для двух профилей общий слой не нужен.
    Если понадобится, ставить источник **последним** (у OWNER первый источник имеет высший приоритет:
    проверено — `common` перед `${run}.properties` перекрывает значения профиля).
25. IntelliJ: `-Drun=…` в поле Run у Gradle-конфигурации — плохое место. `RunManager` в
    `.idea/workspace.xml` показывает три конфига с одним именем: `CartTest`, `CartTest.addItemToCardTest (1)`
    (не временный) и `… (2)` (временный, выбранный в Run Manager). В `(1)` флаг хранится **склеенным**
    с шаблоном: `"…addItemToCardTest"-Drun=local` (без пробела), в `(2)` его нет вовсе — IDE сгенерировала
    конфиг заново из «Run test». Правильные места для флага: `Modify options → Add VM options`
    (`vmOptions`) или Environment variables (`RUN=remote` + чтение `System.getenv` в `build.gradle`).
    Суффикс `(2)` — счётчик коллизий имён при создании временного конфига, на запуск не влияет и сам не
    пересчитывается: лечится переименованием в поле Name и удалением дублей (`(1)` нерабочий — флаг склеен).
    `.idea/workspace.xml` игнорируется `.idea/.gitignore`, поэтому конфиги локальные; для общих —
    «Store as project file» → `.run/*.run.xml` (не игнорируется, можно коммитить).
26. Со слов ментора (2026-12-22): на сервере Selenoid появился nginx, который не пропускает
    basic-auth через userinfo в URL (`https://user:pass@host/wd/hub`); рекомендует также
    `systemProperties(System.getProperties())` в Test-тасках (скриншот ментора недоступен).
    ✅ Проверено 2026-12-22 — **блокировки сейчас нет**:
    - `curl -u user:pass https://selenoid.ya-telemost.site:8443/status` → 200; тот же URL с userinfo
      (`https://user:pass@…`) → 200; без auth → 401;
    - реальная Selenium-сессия `new RemoteWebDriver(new URL("https://user:pass@…/wd/hub"), opts)`
      создана и закрыта (chrome 152.0.7977.82);
    - `.\gradlew test --tests "…CartTest.addItemToCardTest" -Drun=remote` прошёл (24.9 s, passed) —
      Selenide c userinfo в URL работает.
    Обходной путь на случай, если nginx всё же начнёт резать (тоже проверен 2026-12-22, сессия создана):
    `ClientConfig.defaultConfig().baseUrl(hub).authenticateAs(new UsernameAndPassword(user, pass))` →
    `new RemoteWebDriver(new HttpCommandExecutor(clientConfig), chromeOptions)` →
    `WebDriverRunner.setWebDriver(driver)`. Минус: ручное создание драйвера в обход Selenide remote.

## 7. Состояние репозитория

Актуально на 2026-12-23: ветка `remote-starting-test-learn` fast-forward'нута до `origin/main`
(`cb5b133`, включает PR #7 `allure-steps`); локальная `main` осталась на `a08ed3f`.
В рабочем дереве — все изменения из `be3ebf5` (`transfer-to-laptop`) плюс удаление секретов из
отслеживаемых файлов; они собраны в один коммит в `remote-starting-test-learn` (push в `origin`
не выполнялся).

Состав коммита:
- `build.gradle`, `TestBase`, `Config`, `WebDriverConfig`, `AttachManager`, тесты (`QaTest`, `CartTest`,
  `LoginTest`, `RegistrationTest`);
- `.gitignore` (игнорируются `remote.properties` и `local.properties`), `remote.properties.example`
  и `local.properties.example` (placeholder-ы);
- `AGENTS.md`, `PROJECT_CONTEXT.md`, `.idea/runConfigurations/CartTest_addItemToCardTest__1_.xml`.
Реальные `remote.properties` (с логином/паролем) и `local.properties` остаются только локально
и в `.gitignore`.

### 2026-12-22: перенос на ноутбук

- Создан приватный репозиторий `aqa_super-transfer` (default branch `transfer-to-laptop`), локальная
  ветка `transfer-to-laptop` и remote `private`; коммит `4a5c86a` (14 файлов) + `be3ebf5` (документация).
- `build/`, `.gradle/`, `.idea/workspace.xml`, `.idea/shelf/` не переносились (генерируются/локальные,
  остаются в `.gitignore`).
- В приватном репозитории остаются секреты Selenoid в истории коммита `4a5c86a` — не делать его
  публичным и сменить пароль.

## 8. Бэклог (порядок работ)

| # | Задача | Приоритет | Статус |
|---|---|---|---|
| 1 | UTF-8 для `JavaCompile` + `-parameters` | P0 | ⏸ отложено до следующих уроков (2026-12-22) |
| 2 | Проброс `run` в Test-таски + `@DefaultValue` | P0 | 🟡 мост + дефолты сделаны; `run()` в `TestBase` не используется |
| 3 | Убрать секреты Selenoid из кода/ресурсов (env) | P0 | done (2026-12-23: `remote.properties` в `.gitignore`, `remote.properties.example`, без `@DefaultValue` секретов; env/CI — позже) |
| 4 | Исправить тег `card` → `cart` | P1 | ⏸ отложено до следующих уроков (2026-12-22) |
| 5 | Guard `hasWebDriverStarted` в `AttachManager`, видео только для remote | P1 | 🟡 addVideoIfRemote сделан; guards ⏸ отложены (2026-12-22) |
| 6 | Читать `browserSize`/`selenoid*`/`enable*` из конфига | P1 | done (2026-12-22: env/labels через List + parseLabels) |
| 7 | `BigDecimal` для сверки цен в корзине | P1 | todo |
| 8 | Убрать абсолютный XPath и `sleep` в mentor-тестах | P1 | todo |
| 9 | Общий `BasePage` (хедер, `checkUserLoggedIn`, `switchToWindow`) | P2 | todo |
| 10 | Stateless `WsOwnCheapComputerPage`, один хелпер выбора опции | P2 | todo |
| 11 | Перенос `TestBase` в `ru.bulgakov.core`, чистка мусорных классов | P2 | todo |
| 12 | `README.md`, CI, `.gitignore` (allure-results/report, .idea, .proxyai) | P2 | todo |
| 13 | Свести 5 теговых тасков Gradle к одному параметризуемому | P2 | todo |
| 14 | Унифицировать `selenoidUrl` (схема, `/wd/hub`) | P1 | done (2026-12-22: properties host:port, код добавляет `/wd/hub`) |
| 15 | Добавить `run()` + `@DefaultValue` в `WebDriverConfig` (дефолт local) | P0 | todo |
| 16 | `TestBase`: ветвление по `config.run()`, `browserSize` из конфига | P0 | todo |
| 17 | Флип дефолта `run`: `remote` по умолчанию, `-Drun=local` как override (решение владельца 2026-12-22) | P0 | done (2026-12-22, `build.gradle:37`) |
| 18 | Проброс `systemProperties(System.getProperties())` в Test-таски (рекомендация ментора) | P1 | todo |
| 19 | Таймаут 60 s на каждом UI-тесте: `static import` `TestBase.TIMEOUT_DEFAULT` | P2 | done (2026-12-22) |
| 20 | Опечатка `"con sole"` → `"console"` в `AttachManager:45` | P2 | ⏸ отложено до следующих уроков (2026-12-22) |

### Отложено до следующих уроков (решение владельца 2026-12-22)

Не трогаем сейчас, вернуться после прохождения следующих тем:

- [ ] **P0 — кодировка сборки:** в `build.gradle` добавить
  `tasks.withType(JavaCompile).configureEach { options.encoding = 'UTF-8' }`
  (сейчас консольный `compileTestJava` без `JAVA_TOOL_OPTIONS=-Dfile.encoding=UTF-8` падает на
  `JunitTest.java:15`; см. §6 п.1).
- [x] **P0 — секреты Selenoid (сделано 2026-12-23):** убрать логин/пароль из `WebDriverConfig.java` и
  `src/test/resources/config/remote.properties`. `remote.properties` в `.gitignore`,
  `remote.properties.example` с placeholder-ами; из `WebDriverConfig` удалены `@DefaultValue` для
  `selenoidUrl`/`selenoidUser`/`selenoidPassword`. Вынос в env/CI — на будущее (см. §6 п.3).
- [ ] **P1 — тег `CartTest`:** `@Tag("card")` (`CartTest.java:32,71`) заменить на `@Tag("cart")`,
  чтобы таск `cartTest` (`build.gradle:69-73`, `includeTags "cart"`) реально запускал тесты (см. §6 п.4).
- [ ] **P1 — guards `hasWebDriverStarted()`:** добавить в `AttachManager.takeScreenshot()` (22),
  `pageSource()` (27), `addVideoIfRemote()`/`getVideoUrl()` и в `TestBase.clearBrowser()` перед
  `Selenide.clearBrowserCookies()`/`clearBrowserLocalStorage()` (36-37), чтобы падение старта браузера
  не маскировалось ошибкой в `@AfterEach` (см. §6 п.5; в `browserConsoleLogs()` guard уже есть).
- [ ] **P2 — опечатка:** `AttachManager.java:45` `"Unable to get browser con sole logs"` →
  `"Unable to get browser console logs"`.

## 9. Журнал работ

- **2026-12-16** — первичный анализ проекта: структура, стек, архитектура, проверка сборки
  (`gradlew test` → ошибка кодировки), проверка проброса `-Drun` (не доходит), проверка поведения OWNER
  при отсутствии источника (возвращает `null`), актуализация живых страниц demowebshop (`itemprop=price`
  отдаёт текст `800.00` без символа валюты — значит `Float.parseFloat` в `CartTest` не падает).
  Созданы `PROJECT_CONTEXT.md` и `AGENTS.md`. Код проекта не изменялся.
- **2026-12-16 (продолжение)** — разбор реального падения запуска с `-Drun`:
  подтверждена причина P0-2 (NPE `browser.name is null`), подтверждена P1-5 (suppressed
  `No webdriver is bound` из `@AfterEach`); проверены живой Selenoid (только chrome 152.0) и нюансы OWNER
  (`@DefaultValue`, приоритет источников, `${run}` не раскрывается из `Map`-переменных).
  Добавлены пункты 19–23 и задачи 14–16 в бэклог. Код проекта по-прежнему не менялся.
- **2026-12-16 (проверка правок владельца)** — владелец добавил мост `systemProperty 'run'` в
  `build.gradle`, `@DefaultValue` и `run()` в `WebDriverConfig` (`common.properties` объявлен, но файла нет).
  Удалённый прогон `CartTest.addItemToCardTest` прошёл (24.9 s), видео на Selenoid отдаётся (200 OK).
  `TestBase`, `Config.getSelenoidChromeOptions()`, `AttachManager` не обновлены. Разобрана причина
  «пропадающего» `-Drun` и суффикса `(2)` в конфигурациях IntelliJ — пункт 25.
- **2026-12-22** — проверка комментария ментора про nginx и basic-auth: userinfo в URL на живом Selenoid
  всё ещё работает (curl 200, Selenium-сессия OK, `gradlew test --tests CartTest.addItemToCardTest
  -Drun=remote` прошёл за 24.9 s); запасной вариант с `ClientConfig` + `UsernameAndPassword` тоже
  проверен и работает. Обновлены пункт 26, §7 и бэклог (задачи 17–18). Код проекта не менялся.
- **2026-12-22 (продолжение)** — константа таймаута переименована в `TestBase.TIMEOUT_DEFAULT = 60`,
  статические импорты и аннотации обновлены на `@Timeout(value = TIMEOUT_DEFAULT, unit = TimeUnit.SECONDS)`
  (форма без `value =` не компилируется: `value` используется вместе с `unit`). Проверено: все 7 UI-тестов
  (`CartTest` ×2, `LoginTest` ×2, `RegistrationTest`, `QaTest` ×2) имеют таймаут; `compileTestJava
  --rerun-tasks` с UTF-8 — BUILD SUCCESSFUL; локальный `CartTest.addItemToCardTest -Drun=local` — passed,
  6.16 s. `JunitTest` не UI — оставлен без таймаута.
  Ранее: попытка вынести `@Timeout(60s)` на класс `TestBase` отвергнута владельцем (нужен per-test таймаут).
- **2026-12-22 (дефолт remote)** — владелец поменял `build.gradle:37` на `System.getProperty('run', 'remote')`.
  Проверено: без `-Drun` `CartTest.addItemToCardTest` прошёл на Selenoid за 24.57 s; с `-Drun=local` —
  локально за 6.96 s. Схема: remote по умолчанию, `-Drun=local` в VM options конкретного запуска —
  локальный override.
- **2026-12-22 (ревью «проверь меня»)** — проверено состояние после правок владельца:
  `compileTestJava --rerun-tasks` (UTF-8) OK; local `CartTest.addItemToCardTest -Drun=local` passed (~6.9 s,
  в `clearBrowser` нет Video-аттача); remote без `-Drun` passed (24.8 s, Video-аттач 199 B есть,
  URL `…/video/5d196f65….mp4` отдаёт 401 без auth / 200 с auth); плейсхолдеры `@Step` раскрываются.
  Найдено к исправлению: `/video/` теперь под basic-auth (ссылка в отчёте без кредов не проиграется),
  `TestBase` build URL исправлен на `user:pass`, `run()` из `WebDriverConfig` удалён (свойство `run`
  продолжает работать через system properties). Остаются: encoding P0-1, секреты в `WebDriverConfig`
  `@DefaultValue`/`remote.properties`, `@Tag("card")` vs `cartTest`, guards `hasWebDriverStarted` в
  `AttachManager` (screenshot/pageSource/addVideo), захардкоженные поля в `getSelenoidChromeOptions()` и
  host видео, опечатка "con sole" в `AttachManager:44`.
- **2026-12-22 (env/labels в OWNER)** — `@DefaultValue(List.of(...))`/`@DefaultValue(Map.of(...))` не
  компилируется (атрибут аннотации — только compile-time константа, метод-вызов нельзя; `@DefaultValue`
  вообще принимает только `String`). Исправлено: `List<String> selenoidEnv()` / `List<String> selenoidLabel()`
  с `@DefaultValue("TZ=UTC")`/`@DefaultValue("manual=true")`; OWNER 1.0.12 сам режет строку по запятым
  на `List`, а `Map` не конвертирует (проверено) → `Config.parseLabels()` собирает `Map<String,String>`.
  `remote.properties`: `selenoidEnv=TZ=UTC`, `selenoidLabel=manual=true`. Строка
  `classpath:config/common.properties` удалена (не нужна; при добавлении ставить последней — первый
  источник у OWNER приоритетнее). Попутно найден и исправлен баг: после удаления `/wd/hub` из
  `remote.properties` remote-прогон падал `404 page not found`; `TestBase` снова добавляет `/wd/hub`.
  Проверено: `compileTestJava --rerun-tasks` (UTF-8) BUILD SUCCESSFUL; remote `CartTest.addItemToCardTest`
  без `-Drun` passed 28 s (env/labels приняты Selenoid).
- **2026-12-22 (отложенный бэклог)** — по решению владельца отложены до следующих уроков:
  UTF-8 в `build.gradle`, секреты Selenoid из `WebDriverConfig @DefaultValue`/`remote.properties`,
  тег `card` → `cart`, guards `hasWebDriverStarted()` в `AttachManager`/`TestBase.clearBrowser`,
  опечатка `"con sole"` в `AttachManager:45`. Список зафиксирован в §8 («Отложено до следующих уроков»);
  код не менялся.
- **2026-12-22 (перенос на ноутбук)** — создан новый приватный репозиторий
  `Roman2374/aqa_super-transfer` (через GitHub API, `private=true`), ветка `transfer-to-laptop`
  (назначена default) с коммитом `4a5c86a` (14 файлов, все последние изменения + настройки
  `.idea/runConfigurations`); `origin` не менялся. Проверено: `git ls-remote private` показывает
  `refs/heads/transfer-to-laptop` на `4a5c86a`, рабочее дерево чистое.
- **2026-12-23 (ветка `remote-starting-test-learn`)** — сверка с предыдущим коммитом `be3ebf5`:
  отличий от `origin/main` (`cb5b133`) ровно 14 файлов, новых относительно переноса изменений нет;
  локальная ветка была на `a08ed3f` (на 10 коммитов позади `origin/main`) — fast-forward до `cb5b133`.
  Перед коммитом секреты убраны: `remote.properties` в `.gitignore`, добавлен `remote.properties.example`,
  из `WebDriverConfig` удалены `@DefaultValue` для `selenoidUrl`/`selenoidUser`/`selenoidPassword`;
  скан кандидатов на коммит (`git ls-files` + untracked без ignored) по логину/паролю — `NO_SECRET_HITS`.
  Проверено: `compileTestJava` с UTF-8 — BUILD SUCCESSFUL; remote `CartTest.addItemToCardTest` — passed 27 s.
  Дополнительно `local.properties` вырезан из ветки: добавлен в `.gitignore`, вместо него в коммите
  `local.properties.example`; коммит исправлен через `git commit --amend`. Остаётся: секреты в приватном
  `transfer-to-laptop` (`4a5c86a`) и локальном `remote.properties`, сменить пароль.
