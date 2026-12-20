# AutoCare — kontekst projektu

> Dokument roboczy do kontynuowania pracy nad projektem. Aktualizacja: 20.12.2026.

## 1. Cel projektu

AutoCare to indywidualny projekt zaliczeniowy z przedmiotu **Programowanie urządzeń mobilnych**. Jest to natywna aplikacja Android dla właścicieli samochodów, rozwijana w Kotlinie i Jetpack Compose. Docelowo ma pełnić funkcję cyfrowej książki serwisowej oraz pomagać w kontrolowaniu przebiegu, kosztów i terminów eksploatacyjnych.

Praca jest realizowana indywidualnie za zgodą prowadzącego.

## 2. Repozytorium i środowisko

- Repozytorium: https://github.com/okkayyy/AutoCare
- Branch: `main`
- Ostatni potwierdzony commit: `3cc72f6` — `Add car creation form with Room integration`
- Katalog lokalny: `C:\Users\admin\AndroidStudioProjects\AutoCare`
- System: Windows
- IDE: Android Studio Rabbit 2, wersja 2026.2.2
- Emulator: Medium Phone, API 37
- Język: Kotlin
- UI: Jetpack Compose + Material 3
- Baza danych: Room / SQLite
- Build: Gradle Kotlin DSL, Version Catalog, KSP
- Minimalny SDK: 26
- `versionCode`: 1; `versionName`: 1.0

Użytkownik ma wcześniejsze doświadczenie z C++, Pythonem i C#, ale potrzebuje prowadzenia przy Kotlinie, Compose, Room, testach i architekturze Androida. Nie zakładać, że zna samodzielnie wszystkie elementy kodu.

## 3. Aktualny stan — 20.12.2026

Ostatni etap został zbudowany i uruchomiony na emulatorze. Użytkownik potwierdził działanie formularza i zapis samochodu; na zrzucie widoczny był zapisany Audi A4. Zmiany zostały zatwierdzone i wypchnięte na GitHub.

### Działające elementy

- Projekt Android Kotlin + Jetpack Compose.
- Ciemny motyw i podstawowe komponenty UI.
- Dolna nawigacja: Start, Samochód, Serwis.
- Dashboard — działa, ale zawiera jeszcze przykładowe, zakodowane na stałe dane.
- Ekran „Mój samochód”.
- Formularz dodawania samochodu z polami: marka, model, rok, silnik, paliwo, nadwozie, skrzynia biegów, VIN i numer rejestracyjny.
- Podstawowa walidacja formularza: wymagane marka i model, format roku, zakres roku, długość VIN.
- Zapis i odczyt wielu samochodów z lokalnej bazy Room.
- Komunikat pustego stanu, gdy baza nie zawiera aktywnych samochodów.
- `CarViewModel` wykorzystujący `StateFlow` i `viewModelScope`.
- `CarViewModelFactory` oraz przekazywanie `CarDao` przez `AppContainer`.
- `AppDatabase` jako Singleton.
- `CarDao` z `Flow`, metodami `suspend`, wstawianiem, aktualizacją, pobieraniem oraz metodami soft/hard delete.

### Częściowe / nieukończone

- Dashboard nie jest jeszcze połączony z Room i pokazuje przykładowego Forda Focusa oraz przykładowe statusy.
- Serwis to ekran prezentacyjny/placeholder; brak encji, DAO i pełnego CRUD historii serwisowej.
- `CarViewModel` ma metody dodawania, aktualizacji i soft delete, ale interfejs obsługuje na razie tylko dodawanie.
- DAO zawiera hard delete, ale nie ma jeszcze odpowiedniego przepływu w ViewModelu i UI.
- Pola `isDeleted` i `deletedAt` są obecne w encji `Car`; soft delete jest przygotowany w DAO i ViewModelu, ale nie ma przycisku/ekranu do jego użycia.
- Room ma `exportSchema = true`, ale trzeba sprawdzić i skonfigurować generowanie oraz wersjonowanie plików schematu.
- Testy projektu są na razie głównie szablonami; nie ma potwierdzonego zestawu testów logiki aplikacji.
- README jest do przygotowania/uzupełnienia.

### Jeszcze niezaimplementowane

- Pełny CRUD samochodów w interfejsie: edycja i usuwanie.
- Historia serwisowa powiązana z konkretnym samochodem.
- Rejestr przebiegu i wykrywanie nieprawidłowości.
- Przypomnienia o OC, przeglądach i czynnościach eksploatacyjnych.
- Koszty i statystyki.
- REST API / mikroserwis.
- Testy jednostkowe, integracyjne i mutacyjne.
- Finalna dokumentacja, instrukcja uruchomienia, zrzuty ekranu, diagramy, release APK i prezentacja.

## 4. Struktura kodu

Główny pakiet: `pl.merito.storchylo.autocare`

```text
autocare/
├── data/
│   ├── container/AppContainer.kt
│   ├── dao/CarDao.kt
│   ├── database/AppDatabase.kt
│   └── entity/Car.kt
├── ui/
│   ├── components/AutoCareCard.kt
│   ├── navigation/AutoCareNavGraph.kt
│   ├── navigation/Screen.kt
│   ├── screens/DashboardScreen.kt
│   ├── screens/MyCarScreen.kt
│   ├── screens/ServiceScreen.kt
│   ├── theme/
│   └── viewmodel/
│       ├── CarViewModel.kt
│       └── CarViewModelFactory.kt
└── MainActivity.kt
```

## 5. Model danych i decyzje techniczne

### Aktualna encja `Car`

Tabela `cars` zawiera:
- `id` — klucz główny generowany automatycznie,
- `brand`, `model`,
- `productionYear`, `engine`, `fuelType`, `bodyType`, `transmission`,
- `vin`, `registrationNumber`,
- `createdAt`, `updatedAt`,
- `isDeleted`, `deletedAt`.

### Planowane encje

- `OdometerEntry` — wpisy przebiegu, powiązane z samochodem.
- `ServiceRecord` — naprawy, przeglądy i czynności serwisowe, powiązane z samochodem.
- `Reminder` — terminy i przypomnienia.
- `Expense` — koszty eksploatacji.
- Opcjonalnie: `Modification`, `FuelRecord`, `Attachment`.

Każdy wpis zależny od pojazdu powinien mieć klucz obcy do `Car`. Docelowo należy określić politykę usuwania rekordów powiązanych i zachowania historii.

### Architektura

W projekcie stosowany jest obecnie podział na `data`, `ui` i `viewmodel`, z ręcznym `AppContainer` i fabryką ViewModelu. Wymagania prowadzącego trzeba mapować na faktyczną implementację i potwierdzić niejasne interpretacje. Nie opisywać projektu jako ukończonego MVVM/MVC bez sprawdzenia całego przepływu odpowiedzialności.

## 6. Wymagania prowadzącego do realizacji / weryfikacji

Z przekazanych wymagań wynikają m.in.:

- Android, Kotlin/Java, publiczne repozytorium GitHub.
- Architektura określana w materiałach jako „MVVC” — zapytać, czy chodzi o MVVM.
- Singleton, Clean Code, No Dead Code, SOLID/DRY/KISS.
- Relacyjna baza danych.
- OOP, klasy abstrakcyjne, interfejsy i polimorfizm.
- „Wielodziedziczenie” — wyjaśnić z prowadzącym, czy chodzi o implementację wielu interfejsów w Kotlinie.
- CRUD, Soft Delete i Hard Delete.
- Mikroserwis REST API.
- TDD / testy jednostkowe, integracyjne i mutacyjne.
- Wymagania laboratoriów L1–L7, w tym nawigacja, formularze i walidacja, Room, ViewModel/StateFlow, podział pakietów, README i APK.

Niejasności do potwierdzenia z prowadzącym:
1. Czy „MVVC” oznacza MVVM?
2. Czy REST API może być napisane w Pythonie (np. FastAPI), czy backend musi być w Kotlinie/Javie?
3. Jak prowadzący rozumie „wielodziedziczenie” w Kotlinie/Javie?
4. Potwierdzić szczegółowy zakres i kryteria oddania.

## 7. Terminy i plan

Wcześniej zapisane terminy zaliczenia: 07.01.2027, 21.01.2027 i 04.02.2027. Cel i aktualność terminów należy potwierdzić w Moodle / u prowadzącego przed planowaniem końcowego harmonogramu.

### Następny etap po przerwie

1. Dokończyć pełny CRUD samochodów: edycja, soft delete i hard delete.
2. Dodać testy dla walidacji i logiki ViewModel/DAO.
3. Zaimplementować `ServiceRecord` i historię serwisową powiązaną z `Car`.
4. Podłączyć Dashboard do danych z Room.
5. Następnie przebieg, przypomnienia i koszty.
6. Po potwierdzeniu wymagań prowadzącego zaplanować REST API.
7. Przygotować README, schemat bazy, diagram nawigacji, screeny, APK i prezentację.

## 8. Zasady kontynuowania pracy

- Prowadzić użytkownika małymi, konkretnymi krokami.
- Podawać kompletne pliki do zastąpienia, z deklaracją pakietu i importami, zamiast niejednoznacznych fragmentów.
- Nie zgadywać nazw pól, metod DAO ani wersji zależności — sprawdzać aktualne pliki projektu.
- Po każdym istotnym etapie: kompilacja, uruchomienie na emulatorze, test ręczny i dopiero potem commit/push.
- Nie commitować kodu, który się nie kompiluje.
- Ostrzeżenia Gradle odróżniać od błędów kompilacji.
- Nie rozpoczynać wielu dużych funkcji równolegle; priorytetem jest działające MVP i wymagania zaliczeniowe.
- Nazwy klas, funkcji i zmiennych po angielsku; komentarze mogą być po polsku.
- Szczegółowe przygotowanie do obrony i wyjaśnienie architektury przeprowadzić osobno przed prezentacją.
- Nie ma już zależności od wcześniejszego narzędzia/wykonawcy pracy. Kontynuacja projektu odbywa się w ChatGPT i repozytorium GitHub.

## 9. Punkt kontrolny

Stan na koniec sesji 20.12.2026:

- Formularz dodawania samochodu działa.
- Użytkownik dodał testowy samochód Audi A4; pojazd był widoczny na ekranie listy.
- Użytkownik potwierdził `BUILD SUCCESSFUL` na wcześniejszych etapach.
- Commit `3cc72f6` został wypchnięty na `origin/main`.
- Praca została wstrzymana celowo — kolejna sesja ma rozpocząć się od audytu bieżącego stanu i pełnego CRUD samochodów.
