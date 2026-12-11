# hapifyMe - Proiect final UI (Maven + Cucumber + JUnit 4 + Selenide)

## 1. Ce ai nevoie instalat
- JDK 17+ (`java -version`), Maven (`mvn -version`), Chrome.
- IntelliJ IDEA (recomandat) cu pluginurile Cucumber for Java si Gherkin.

## 2. Deschide proiectul
IntelliJ: File > Open > alege folderul `hapifyme-bdd` (cel cu pom.xml) > "Trust Project".
Asteapta importul Maven. Daca o dependenta nu se rezolva, schimba versiunea in `pom.xml` (sectiunea `<properties>`).

## 3. Completeaza placeholderele (cauta `TODO` si `COMPLETEAZA` cu Ctrl+Shift+F)
| Fisier | Ce completezi |
|---|---|
| `src/test/resources/config.properties` | contul de test, userul cautat, mesajele de eroare/succes de pe site |
| `pages/LoginPage.java` | PAGE_PATH + locatori email, parola, buton login, mesaj eroare |
| `pages/FeedPage.java` | PAGE_PATH (index.php) + locatori textarea post, buton Post, marker "logat", textul postarii |
| `pages/SearchPage.java` | locator camp search + link rezultat (cu `{username}`) |
| `pages/ProfilePage.java` | container profil + element cu numele complet |
| `pages/SettingsPage.java` | PAGE_PATH + locatori First/Last name, buton Update, zona de mesaj |
| `features/Login.feature` | valorile din tabelul `Examples` |
| `features/Profile.feature` | numele noi din Data Table |

Cum gasesti un locator: Chrome > click dreapta pe element > Inspect > cauta `id`, `name` sau `class`.
Preferinta: `#id` > `input[name='x']` > `.clasa` > XPath. Verifica in tab-ul Console cu `$$("selector")` ca
returneaza exact 1 element.

Atentie: scenariul "Edit profile" schimba numele contului de test. Foloseste un cont creat doar pentru teste.

## 4. Structura
```
src/test/java/com/hapifyme/
  pages/            LoginPage, FeedPage, SearchPage, ProfilePage, SettingsPage  (aici sunt TOTI locatorii)
  stepdefinitions/  LoginSteps, PostSteps, ProfileSteps, Hooks               (fara locatori)
  runners/          RunCucumberTest
  config/           TestConfig (citeste config.properties)
src/test/resources/
  features/         Login.feature, Post.feature, Profile.feature
  config.properties
```
Cerinte acoperite: 3 feature-uri; Scenario Outline in Login si Post; Data Table in Profile (editare settings);
Hooks (`@Before` setup, `@Before("@logged")` login automat, `@After` screenshot la fail + inchidere browser).

## 5. Rulare
- IntelliJ: click dreapta pe `RunCucumberTest` > Run.
- Terminal: `mvn clean test`
- Fara fereastra de browser: `mvn clean test -Dselenide.headless=true`

## 6. Raport HTML
Dupa rulare: `target/cucumber-reports/report.html` (deschide-l in browser). Include screenshot-ul pentru scenariile picate.

## 7. Depanare
- `Completeaza '...' in config.properties` -> ai lasat un placeholder in config.
- `InvalidSelectorException` / `Element not found {TODO_...}` -> locatorul nu e completat sau e gresit.
- Login esueaza in hook -> contul nu e confirmat sau parola din config e gresita.
- Pentru predare: pune proiectul pe GitHub (fara `target/`, deja in .gitignore) si ataseaza o captura a raportului.
