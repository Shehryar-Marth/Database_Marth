# MiniDatabase

Dateibasierter Schlüssel-Wert-Speicher in Java als Lernprojekt zur Datenpersistenz.

## Start (Java 17+)

```bash
javac Sourcecode.java
java MiniDatabase demo.tsv
```

```text
INSERT user:1 Ada Lovelace
GET user:1
UPDATE user:1 Ada King
COUNT
EXIT
```

Beim erneuten Start bleiben gespeicherte Werte erhalten.

## Architektur

Eine LinkedHashMap verwaltet die Datensätze im Speicher. Änderungen werden als UTF-8-TSV-Datei mit maskierten Sonderzeichen gespeichert. Eine temporäre Datei wird anschließend verschoben; atomare Ersetzung wird verwendet, sofern das Dateisystem sie unterstützt.

## Befehle

INSERT, UPDATE, GET, DELETE, LIST, COUNT, HELP, EXIT.

## Tests

`javac Sourcecode.java MiniDatabaseTest.java && java MiniDatabaseTest`

## Grenzen

Keine SQL-Abfragen, keine Transaktionen, keine Dateisperre. Nur für einzelne Prozesse und kleine Datenmengen gedacht.
