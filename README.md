# INF112 libGDX + Maven template 
Simple skeleton with [libGDX](https://libgdx.com/). 

# INF112 Project – *Bybane Surfers*

* Team: *Code Surfers* (Gruppe 3 i gruppe 6): *Maja Cavlek, Maya Evensen, Aimee Hong, Kamilla Haugeland, Fie Bergli, Jenny Eidesvik*
* https://trello.com/b/K8fEkRKh/inf112
* https://git.app.uib.no/inf112/25v/proj/code-surfers

## Om spillet
* "Turisten er på bybanen og skal prøve å komme seg til Bergen lufthavn. På bybanen til Flesland møter turisten på ulike hindere som hun må komme seg forbi. Hjelp turisten med å komme til flyplassen ved å betale kontrollørene, 
hoppe over kofferter, og unngå gamle damer (Obs: De er farlige). På veien kan turisten samle opp penger, som trenges for billetter."
* Spilleren styres horisontalt med piltastene og hopper med mellomromtasten.

## Kjøring
* Kompileres med `mvn package`.
* Kjøres med `java -jar target/gdx-template-25v-1.0-SNAPSHOT-fat.jar`
* Kjøres med `mvn verify`
* Krever Java 21 eller senere

## Kjente feil
* Det kan oppfattes at spilleren beveger seg raskere på mac enn microsoft, grunnet ulike refresh rates på de ulike maskinene.


# Maven Setup
This project comes with a working Maven `pom.xml` file. You should be able to import it into Eclipse using *File → Import → Maven → Existing Maven Projects* (or *Check out Maven Projects from SCM* to do Git cloning as well). You can also build the project from the command line with `mvn clean compile` and test it with `mvn clean test`.

Pay attention to these folders:
* `src/main/java` – Java source files go here (as usual for Maven) – **IMPORTANT!!** only `.java` files, no data files / assets
* `src/main/resources` – data files go here, for example in an `assets` sub-folder – **IMPORTANT!** put data files here, or they won't get included in the jar file
* `src/test/java` – JUnit tests
* `target/classes` – compiled Java class files
	
## Running
You can run the project with Maven using `mvn exec:java`. 

Running the program should open a window with the text "Bybane Surfers", a play button and instruction text in the bottom of the window. Clicking the play button should start the Bybane Surfers game, where you control the player with arrow clicks. Exit by closing the window.

You may have to compile first, with `mvn compile` – or in a single step, `mvn compile exec:java`.

## Testing
Run unit tests with `mvn test` – unit test files should have `Test` in the file name, e.g., `ExampleTest.java`. This will also generate a [JaCoCo](https://www.jacoco.org/jacoco) code coverage report, which you can find in [target/site/jacoco/index.html](target/site/jacoco/index.html).

Use `mvn verify` to run integration tests, if you have any. This will do everything up to and including `mvn package`, and then run all the tests with `IT` in the name, e.g., `ExampleIT.java`.

## Jar Files

If you run `mvn package` you get everything bundled up into a `.jar` file + a ‘fat’ Jar file where all the necessary dependencies have been added:

* `target/NAME-VERSION.jar` – your compiled project, packaged in a JAR file
* `target/NAME-VERSION-fat.jar` – your JAR file packaged with dependencies

Run Jar files with, for example, `java -jar target/NAME-VERSION-fat.jar`.


If you have test failures, and *really* need to build a jar anyway, you can skip testing with `mvn -Dmaven.test.skip=true package`.

## Git Setup
If you look at *Settings → Repository* in GitLab, you can protect branches – for example, forbid pushing to the `main` branch so everyone have to use merge requests.


# Credits

### Pictures 

- src/main/resources/coin.png - greeshma (Pinterest)
- src/main/resources/play-again.png - ultimateslp.com 
- src/main/resources/start.png - pngtree (Pinterest)
- src/main/resources/fleslandSign.png - ai-generert
- src/main/resources/suitcase.png - soraya hongsa (vecteezy.com)
- src/main/resources/hjerte.png - inamiku (vecteezy.com)
- Alle bilder i `src/main/resources/player/` og `src/main/resources/playerJumpShoes/`  er tegnet av Maya Evensen.
  `src/main/resources/oldLady.png`, `src/main/resources/shoes.png` og `src/main/resources/bybanePink.png` er tegnet av Maya Evensen
  Disse bildene er lisensiert under CC BY-NC 4.0 – © Maya Evensen. De kan fritt brukes og modifiseres til ikke-kommersielle formål, så lenge opphavsperson krediteres.



### Sound effects 
- src/main/resources/coin-257878.mp3 - chieuk (freesound.org)
- src/main/resources/falled-sound-effect-278635.mp3 - freesound.org
- src/main/resources/violin-lose-5-185126.mp3 - floraphonic (pixabay.com) 
- src/main/resources/success-1-6297.mp3 - Leszek_Szary (pixabay.com) 
