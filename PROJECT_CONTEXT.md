# AutoCare – kontekst projektu (wklejaj na początku każdej rozmowy z Claude)

## Czym jest projekt
Projekt zaliczeniowy z przedmiotu **Programowanie urządzeń mobilnych**. Natywna aplikacja **Android** (Kotlin) dla właścicieli samochodów: książka serwisowa + kontrola kosztów + przypomnienia + historia przebiegu.
Praca **indywidualna** (zgoda prowadzącego na samodzielną organizację projektu).

## Wymagania prowadzącego
Kotlin/Java, Android Studio, Git + publiczne repo GitHub, Singleton, architektura "MVVC" (zakładamy **MVVM**, do potwierdzenia), Clean Code, No Dead Code, relacyjna baza danych, SOLID/DRY/KISS, polimorfizm, "wielodziedziczenie" (zakładamy: **wiele interfejsów**, do potwierdzenia), klasy abstrakcyjne, interfejsy, CRUD, Soft Delete + Hard Delete, mikroserwis REST API, TDD (jednostkowe, integracyjne, mutacyjne).
Oddanie: link do repo w pliku `.txt` w zadaniu "Oddanie projektu". Zadania z labów też w repo. Min. 80% obecności.

## Terminy
Zajęcia z prowadzącym dopiero od 07.01.2027. Terminy zaliczenia: 07.01 / **21.01 (cel)** / 04.02 (rezerwa) 2027.

## Pytania do prowadzącego (styczeń) – nie zakładać odpowiedzi
1. MVVC = MVVM?
2. Czy backend REST może być w Pythonie (FastAPI), czy całość w Javie/Kotlinie?
3. Jak rozumie "wielodziedziczenie" w Kotlinie/Javie?
4. (Potwierdzenie pracy indywidualnej.)

## Zakres
**MVP:** Dashboard, Mój samochód, Serwis (CRUD + soft/hard delete), lokalna baza relacyjna (Room/SQLite), MVVM, Singleton, testy jednostkowe.
**Po MVP:** historia przebiegu, przypomnienia, koszty i statystyki, backend REST (FastAPI + PostgreSQL, tylko po akceptacji prowadzącego), testy integracyjne i mutacyjne, modyfikacje pojazdu.

## Stack
Kotlin, Android Studio, Jetpack Compose, MVVM, Room (lokalna baza), Git + GitHub. Później: REST + JSON, Docker, PostgreSQL, pytest.

## Wygląd
Ciemny, minimalistyczny, inspirowany iOS. Grafit/ciemna szarość + subtelna zieleń lub turkus. Karty informacyjne, czytelne wykresy, własny spójny system wizualny.

## Model danych (wstępny)
Car, OdometerEntry, ServiceRecord, Reminder, Expense. Opcjonalnie: Modification, FuelRecord, ServiceCategory, Attachment. Projektować pod wiele samochodów w przyszłości.

## Środowisko użytkownika
Windows, 16 GB RAM, brak telefonu z Androidem (**testy na emulatorze**), Git 2.49, Docker działa, Java 8 (Android Studio używa własnego JDK). Konto GitHub: jest. Android Studio: do sprawdzenia.
Umiejętności: C++, Python, C#, podstawy OOP; przerwa ok. 1,5 roku. Kotlin, Compose, Room, REST, testy – do nauki.

## Zasady współpracy z Claude
- Krok po kroku, małe kawałki, każdy etap = działający rezultat + commit Git.
- Tłumaczyć co robi kod i dlaczego, także organizację plików, klas, Gita i GitHuba.
- Nie generować całej aplikacji naraz; użytkownik pisze kod sam, Claude prowadzi i sprawdza.
- Nie przechodzić dalej, jeśli poprzedni krok nie działa.
- Mówić wprost o ryzyku zakresu i terminów, nie przytakiwać automatycznie.
- Testy, dokumentacja i porządkowanie kodu na bieżąco, nie na koniec.
- Nazwy klas i zmiennych po angielsku.
- Użytkownik wkleja pełne teksty błędów (nie "nie działa").
- Tempo: użytkownik woli robić dużo i szybko; czas nieregularny, min. ok. 3 godziny na sesję.

## Aktualny etap
Etap 0: instalacja Android Studio, SDK, emulator, pusty projekt Compose, repo GitHub.

## Log postępu
- (uzupełniać po każdym etapie: co zrobione / co dalej)
