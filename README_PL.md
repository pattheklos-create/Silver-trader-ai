# Silver Trader AI – Android v1.0 (prototyp UI)

Polski prototyp aplikacji Android w Kotlin + Jetpack Compose.

## Ustawienia startowe projektu
- Instrument: XAGEUR
- Broker: IC Markets
- Platforma źródłowa: MetaTrader 5 na Windows
- Minimalna ocena sygnału: 80/100
- Kapitał kalkulatora ryzyka: 500 EUR
- Język: polski
- Tryb: wyłącznie sygnały, bez wykonywania transakcji

## Otwieranie projektu
1. Zainstaluj Android Studio (wersja obsługująca Android Gradle Plugin 8.7.x).
2. Rozpakuj archiwum.
3. W Android Studio wybierz Open i wskaż folder `SilverTraderAI_Android_v1`.
4. Poczekaj na synchronizację Gradle.
5. Uruchom aplikację na emulatorze lub telefonie z Androidem.

## Co zawiera prototyp
- Dashboard XAG/EUR
- Zakładkę wykresu z wykresem poglądowym
- Historię sygnałów (pusty stan)
- Statystyki (pusty stan)
- Ustawienia progu sygnału i kapitału
- Przełączniki powiadomień w interfejsie

## Ważne: czego jeszcze NIE ma
To jest działający szkielet interfejsu, ale nie jest jeszcze połączony z MT5, IC Markets, serwerem ani Firebase. Cena, wykres i sygnały nie są danymi live. Wykres jest wyłącznie ilustracją. Przełącznik push jest na razie elementem interfejsu – dostarczanie push wymaga backendu i konfiguracji Firebase.

## Plan następnego etapu
1. Dodać do EA MT5 eksport danych i sygnałów do bezpiecznego serwera.
2. Zbudować API (uwierzytelnianie, HTTPS, walidacja, historia).
3. Podłączyć Androida do API i zastąpić dane poglądowe rzeczywistymi.
4. Dodać Firebase Cloud Messaging dla push.
5. Dodać ocenę wyników sygnałów po określonym horyzoncie oraz testy historyczne.

## Bezpieczeństwo
- Nie umieszczaj hasła do rachunku MT5 w aplikacji mobilnej ani w kodzie źródłowym.
- Nie udostępniaj publicznie MetaQuotes ID, haseł ani kluczy API.
- Najpierw testuj na demo. Ocena 80/100 jest punktacją zgodności reguł, a nie prawdopodobieństwem zysku.

## Budowanie APK bez komputera (telefonem)

Projekt zawiera workflow GitHub Actions do zbudowania testowego APK w chmurze.

1. Zaloguj się w przeglądarce telefonu na GitHub i utwórz nowe prywatne repozytorium.
2. Wgraj do repozytorium wszystkie pliki i foldery z tego ZIP-a (w tym ukryty folder `.github`).
3. Otwórz zakładkę **Actions** w repozytorium.
4. Wybierz **Build Silver Trader AI APK** i kliknij **Run workflow**.
5. Po zakończeniu poprawnego zadania otwórz jego stronę i pobierz artefakt **Silver-Trader-AI-debug-apk**.
6. Rozpakuj pobrany ZIP na telefonie i zainstaluj `app-debug.apk`. Android może poprosić o zgodę na instalowanie aplikacji z przeglądarki/menedżera plików.

To jest testowa kompilacja aplikacji demonstracyjnej. Nie ma jeszcze połączenia z MT5/IC Markets, rzeczywistych notowań XAGEUR ani działających powiadomień z serwera. Nie używaj jej do podejmowania decyzji inwestycyjnych.


## Poprawka kompilacji APK (grudzień 2026)

Ustawiono Java source/target compatibility na 17 oraz Kotlin jvmTarget na 17.
Naprawia to błąd niezgodności JVM-target: Java 1.8 kontra Kotlin 17.

### Budowanie APK na GitHubie
1. Wgraj zawartość tego archiwum do repozytorium, zastępując poprzednie pliki.
2. Zachowaj plik `.github/workflows/build-apk.yml`.
3. Otwórz zakładkę **Actions** i wybierz **Build Silver Trader AI APK**.
4. Kliknij **Run workflow**.
5. Po udanym uruchomieniu pobierz artefakt **Silver-Trader-AI-debug-apk**.

Uwaga: aplikacja nadal jest demonstracyjnym interfejsem. Nie jest jeszcze połączona
z rzeczywistymi notowaniami XAGEUR/MT5 ani z serwerem wysyłającym powiadomienia.
