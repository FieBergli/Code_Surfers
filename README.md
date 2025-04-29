# INF112 libGDX + Maven template 
Simple skeleton with [libGDX](https://libgdx.com/). 

# INF112 Project – *Bybane Surfers*

* Team: *Code Surfers* (Gruppe 3 i gruppe 6): *Maja Cavlek, Maya Evensen, Aimee Hong, Kamilla Haugeland, Fie Bergli, Jenny Eidesvik*
* https://trello.com/b/K8fEkRKh/inf112
* https://git.app.uib.no/inf112/25v/proj/code-surfers

## Om spillet
*«Turisten er på bybanen og skal prøve å komme seg til Bergen lufthavn. På bybanen til Flesland møter turisten på ulike hindere som hun må komme seg forbi. Hjelp turisten med å finne billett når kontrollørene kommer, 
hoppe over kofferter, og unngå gamle damer. På veien kan turisten samle opp penger, og jo mer penger, desto kulere destinasjon kan turisten reise til».*

## Kjøring
* Kompileres med `mvn package`.
* Kjøres med `java -jar target/gdx-template-25v-1.0-SNAPSHOT-fat.jar`
* Kjøres med `mvn verify`
* Krever Java 21 eller senere

## Kjente feil



# Maven Setup
This project comes with a working Maven `pom.xml` file. You should be able to import it into Eclipse using *File → Import → Maven → Existing Maven Projects* (or *Check out Maven Projects from SCM* to do Git cloning as well). You can also build the project from the command line with `mvn clean compile` and test it with `mvn clean test`.

Pay attention to these folders:
* `src/main/java` – Java source files go here (as usual for Maven) – **IMPORTANT!!** only `.java` files, no data files / assets
* `src/main/resources` – data files go here, for example in an `assets` sub-folder – **IMPORTANT!** put data files here, or they won't get included in the jar file
* `src/test/java` – JUnit tests
* `target/classes` – compiled Java class files

**TODO:** You should probably edit the `pom.xml` and fill in details such as the project `name` and `artifactId`:


```xml

	< !-- FIXME - set group id -->
	<groupId>inf112.skeleton.app</groupId>
	< !-- FIXME - set artifact name -->
	<artifactId>gdx-app</artifactId>
	<version>1.0-SNAPSHOT</version>
	<packaging>jar</packaging>

	< !-- FIXME - set app name -->
	<name>mvn-app</name>
	< !-- FIXME change it to the project's website -->
	<url>http://www.example.com</url>
```

	
## Running
You can run the project with Maven using `mvn exec:java`. Change the main class by modifying the `main.class` setting in `pom.xml`:

```
		<main.class>inf112.skeleton.app.Main</main.class>
```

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
- src/main/resources/hjerte.png - vecteezy.com

### Sound effects 
- src/main/resources/coin-257878.mp3 - freesound.org
- src/main/resources/falled-sound-effect-278635.mp3 - freesound.org
- src/main/resources/violin-lose-5-185126.mp3 - freesound.org 
