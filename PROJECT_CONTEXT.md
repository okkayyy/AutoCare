# AutoCare — kontekst projektu

> Aktualizacja: 20.12.2026.

## 1. Cel projektu

AutoCare to indywidualny projekt zaliczeniowy z przedmiotu **Programowanie urządzeń mobilnych**. Jest to natywna aplikacja Android dla właścicieli samochodów, rozwijana w Kotlinie i Jetpack Compose. Docelowo ma pełnić funkcję cyfrowej książki serwisowej oraz pomagać w kontrolowaniu przebiegu, kosztów i terminów eksploatacyjnych.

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

## 3. Aktualny stan — 20.12.2026

Ostatni etap został zbudowany i uruchomiony na emulatorze. Formularz dodawania samochodu działa, a zapisany pojazd Audi A4 był widoczny na liście. Zmiany zostały zatwierdzone i wypchnięte na GitHub.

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
- README istnieje w podstawowej wersji; należy je uzupełnić o zrzuty ekranów, graf nawigacji, model danych i finalną instrukcję uruchomienia.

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

### Architektura MVC

Wymaganą architekturą projektu jest **MVC**.

- **Model** — warstwa danych i logiki: `data/`, a docelowo także `domain/` (encje Room, DAO, repozytoria i logika aplikacji).
- **View** — ekrany i komponenty interfejsu zbudowane w Jetpack Compose (`ui/screens/`, `ui/components/`).
- **Controller** — `ViewModel`: odbiera zdarzenia z widoku, wywołuje operacje modelu i udostępnia stan obserwowany przez widok.

To jest przyjęte mapowanie MVC na aplikację Android. Widok nie powinien bezpośrednio wykonywać operacji na bazie danych, a logika dostępu do danych nie powinna znajdować się w ekranach Compose.

## 6. Wymagania prowadzącego

Projekt ma spełniać następujące wymagania:

- Android Studio, Java/Kotlin, Git i publiczne repozytorium GitHub.
- Architektura MVC oraz wzorzec Singleton.
- Clean Code, No Dead Code, SOLID, DRY i KISS.
- Relacyjna baza danych.
- OOP: klasy, obiekty, klasy abstrakcyjne, interfejsy i polimorfizm.
- Wielodziedziczenie — w Kotlinie realizowane przez implementowanie wielu interfejsów przez jedną klasę.
- Pełny CRUD, Soft Delete i Hard Delete.
- Mikroserwis REST API.
- TDD oraz testy jednostkowe, integracyjne i mutacyjne.
- Wymagania laboratoriów L1–L7: co najmniej trzy ekrany i nawigacja, argumenty nawigacji, poprawna obsługa Wstecz, `LazyColumn` z kluczami i stanem pustym, formularz z walidacją na żywo, Room z `Flow` i metodami `suspend`, Singleton bazy, ViewModel i `StateFlow`, podział na pakiety danych i UI oraz state hoisting.
- Wymagania oddania: README, publiczne repozytorium z historią commitów, tag `v1.0`, podpisany APK i prezentacja PDF.

## 7. Plan prac i terminy

Priorytetem jest zbudowanie **podstawowych, działających funkcji aplikacji przed Termin 0**. Przed tym terminem celem jest stabilne MVP, które można uruchomić i zaprezentować.

Przed Terminami 1–2 planowane są — zależnie od czasu i wymagań zaliczenia — poprawki, uzupełnienie brakujących elementów oraz ulepszenia aplikacji. Nie zakładamy, że wszystkie funkcje dodatkowe muszą być gotowe przed Termin 0.

### Następny etap

1. Dokończyć pełny CRUD samochodów: edycja, soft delete i hard delete.
2. Dodać testy dla walidacji i logiki ViewModel/DAO.
3. Zaimplementować `ServiceRecord` i historię serwisową powiązaną z `Car`.
4. Podłączyć Dashboard do danych z Room.
5. Następnie przebieg, przypomnienia i koszty.
6. Po potwierdzeniu wymagań prowadzącego zaplanować REST API.
7. Przygotować README, schemat bazy, diagram nawigacji, screeny, APK i prezentację.

## 8. Punkt kontrolny

Stan na koniec sesji 20.12.2026:

- Formularz dodawania samochodu działa.
- Dodano testowy samochód Audi A4; pojazd był widoczny na ekranie listy.
- Kompilacja zakończyła się powodzeniem (`BUILD SUCCESSFUL`).
- Commit `3cc72f6` (`Add car creation form with Room integration`) został wypchnięty na `origin/main`.
- `README.md` istnieje w podstawowej wersji; `PROJECT_CONTEXT.md` jest dokumentem kontekstowym projektu.
- Projekt jest gotowy do dalszego rozwoju od pełnego CRUD samochodów.
