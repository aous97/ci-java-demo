# CI Java Demo (ohne Build-Tool)

Dieses Projekt zeigt eine minimale **Continuous Integration (CI)**-Pipeline für ein Java-Programm ohne Maven oder Gradle.

---

## 🔧 Verwendete Plattform
**GitHub Actions**  
(Der Workflow befindet sich in `.github/workflows/build.yml`)

---

## 🧱 Aufbau der Pipeline
1. **Kompilieren**  
   - Alle `.java`-Dateien werden mit  
     `javac -d bin src/*.java`  
     in das Verzeichnis `bin` kompiliert.

2. **Tests ausführen**  
   - Der Test läuft mit  
     `java --class-path bin CalculatorTest`  
   - Die Klasse `CalculatorTest` prüft die Methoden der Klasse `Calculator` und gibt PASS/FAIL aus.

3. **Ergebnis anzeigen**  
   - Wenn alle Tests bestanden sind → Workflow zeigt ✅ *Build erfolgreich*.  
   - Wenn mindestens ein Test fehlschlägt → Workflow zeigt ❌ *Build fehlgeschlagen*.

---

## 🚀 Was passiert bei einem Push?
Sobald neuer Code in das GitHub-Repository **gepusht** wird:
- startet GitHub Actions automatisch den Workflow,  
- kompiliert den Code,  
- führt alle Tests aus,  
- und zeigt im „Actions“-Tab an, ob alles erfolgreich war.  

So wird sichergestellt, dass keine fehlerhaften Änderungen ins Projekt gelangen.

---

## 💻 Lokale Ausführung
Falls du den Code manuell testen möchtest:


# Kompilieren
javac -d bin src/*.java

# Hauptprogramm ausführen
java --class-path bin Main

# Tests ausführen
java --class-path bin CalculatorTest


