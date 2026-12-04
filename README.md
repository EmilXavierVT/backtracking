# Backtracking

Portfolioopgave i avanceret programmering. Programmet finder en vej gennem en labyrint med rekursiv backtracking.

## Kør programmet

Kræver Java 17 eller nyere og Maven.

```sh
mvn clean verify
java -jar target/backtracking.jar
```

I IntelliJ kan projektet åbnes via `pom.xml`. Kør derefter `algorithms.maze.MazeExercise`.

## Sådan virker løsningen

Labyrinten ligger i `maze`. `0` er en mur, og `1` er et felt, man kan gå på. Søgningen starter i `(0,0)` og finder den første vej til nederste højre hjørne.

For hvert rekursivt kald:

1. Afvis feltet, hvis det ligger uden for labyrinten, er en mur eller allerede er på den aktuelle sti.
2. Markér feltet i `path`. Returnér `true`, hvis målet er nået.
3. Prøv ned, højre, op og venstre i den rækkefølge.
4. Hvis ingen retning fører til målet, sættes feltet i `path` tilbage til `0`, og kaldet returnerer `false`.

Det sidste trin er selve backtrackingen: vi fortryder et valg, så en anden gren kan undersøges. `path` indeholder derfor kun den fundne rute, når programmet er færdigt. Labyrinten ændres ikke. Metoden finder en vej, men garanterer ikke den korteste.

Opgavebeskrivelsen nævner også et mål markeret med `3`, selv om eksemplet kun bruger `0` og `1`. Løsningen accepterer derfor både et felt med `3` og nederste højre hjørne som mål.

For den medfølgende labyrint bliver resultatet:

```text
1 0 0 0 0 0
1 1 1 0 0 0
0 0 1 0 0 0
0 1 1 0 0 0
0 1 0 0 0 0
0 1 1 1 1 1
```

## Test

```sh
mvn test
```

De seks tests dækker den medfølgende labyrint, ruter med bevægelse op og til venstre, blokeret mål, cyklusser, ugyldige startpositioner og et mål markeret med `3`.

## Opgave og kilde

[Den originale opgavebeskrivelse](docs/opgave.md) er kopieret fra [AvanceretProgrammeringE26](https://codeberg.org/signekongsgaard/AvanceretProgrammeringE26/src/branch/main/portfolio_exercises/algorithms/backtracking.md). Java-skelettet kommer fra samme undervisningsrepo; `solveMaze` er implementeret i dette projekt.
