# QuizApp

Eine einfache Quiz‑Anwendung im Rahmen eines Hochschulprojekts. Die App ermöglicht es, Quizfragen mit unterschiedlichen Schwierigkeitsgraden zu verwalten und Spielergebnisse lokal zu speichern.

## Überblick

Die QuizApp ist eine Java‑basierte Desktop‑Anwendung (Swing). Sie besteht aus einem Spielmodus für Spieler:innen und einem Admin‑Bereich zur Pflege der Fragen. Punkte werden abhängig vom Schwierigkeitsgrad vergeben.

## Features

* Multiple‑Choice‑Fragen
* Schwierigkeitsgrade (Easy, Medium, Hard) mit unterschiedlicher Punktevergabe
* Admin‑Bereich zum Hinzufügen und Bearbeiten von Fragen
* Highscore‑Verwaltung über einfache Dateispeicherung (z. B. CSV)
* Grafische Oberfläche mit Java Swing

## Technologien

* Java (JDK 17 empfohlen)
* Java Swing
* GitLab CI (optional)

## Installation

1. Repository klonen:

   ```bash
   git clone https://gitup.uni-potsdam.de/deniz/quizapp.git
   ```
2. Projekt in einer IDE (z. B. IntelliJ IDEA) öffnen.
3. Sicherstellen, dass ein passendes JDK installiert und konfiguriert ist.

## Starten der Anwendung

Die Anwendung wird über die Main‑Klasse gestartet:

* In der IDE: Rechtsklick auf die Main‑Klasse → Run
* Alternativ über die Kommandozeile (falls konfiguriert)

## Projektstruktur (Kurzüberblick)

* `model/` – Datenklassen (z. B. Question, Player)
* `view/` – GUI‑Komponenten
* `controller/` – Steuerlogik
* `repository/` – Datenzugriff (Highscores, Fragen)

## Tests

* Unit‑Tests mit JUnit (falls vorhanden)
* Tests befinden sich im Verzeichnis `src/test`

## Releases & Versionierung

Die Versionierung folgt Semantic Versioning:

* `MAJOR.MINOR.PATCH` (z. B. 1.0.0)

Beispiel:

* **v1.0.0**: Erste lauffähige Version mit Quiz‑ und Admin‑Bereich

## Roadmap

* Verbesserung der GUI
* Persistenz mit JSON statt CSV
* Mehr Fragetypen

## Mitwirken

Dieses Projekt ist ein Studienprojekt. Beiträge sind aktuell nicht vorgesehen.

## Autorin

Asmin Su Deniz und Nathalie von Heinemann

## Projektstatus

Aktive Entwicklung im Rahmen eines universitären Softwareprojekts.
