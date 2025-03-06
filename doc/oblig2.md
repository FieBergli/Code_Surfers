# Rapport – innlevering 2
**Team: 3 på gruppe 6** *CodeSurfers* – *Jenny Eidesvik, Aimee Hong, Kamilla Haugeland, Fie Bergli, Maya Sommerro Evensen, Maja Cavlek*

## Referat fra alle møter vi har hatt knyttet oblig 2

https://docs.google.com/document/d/1YVKRVM7sj6D8UvMQaTqclijWPggu4CNBqGld29JgKOw/edit?usp=sharing

- Link til trelloboard, litt usikker om man kan ha en observator på trello uten premium versjonen.
https://trello.com/invite/b/6799f29f936f47e3402f86df/ATTI49343822b2d0e9111a85b30ba76688a1003B2EF1/inf112


## Hvordan fungerte rollene?
- Rollene ble litt for rigide til å starte med, mest på grunn at vi trengte noen base elementer først før man kunne kode litt individuelt.
- Det førte til at vi heller valgte å par programere to og to, og deretter sette oss alle sammen for å flette delene inn sammen.

## Få oversikt over forventet produkt
### MVP
1. Vise et bilde av en bybane, 2D verden
2. Vise frem figur 
3. Bevege spillerern frem og tilbake på brettet ved bruk av piltaster og space
4. Spilleren beveger seg på en bakke/ground
5. Hinder plassert i banen (gammel dame og billettkontrollør (hinder som beveger seg) og koffert (statisk hinder))
6. Registrere antall liv, spilleren skal starte med tre liv, og skal kunne miste liv dersom spilleren kolliderer med et hinder
7. Start- og sluttskjerm. Start skjerm har en knapp som sender bruker til starten av spillet. Slutt skjerm viser statistikk over brukerens runde, om det er game over eller fullført spill. 

Til ettertanke har gruppen reflektert over målene vi satt som MVP. Noen av punktene har vært litt ambisiøse, ettersom mye grunnleggende funskjonalitet måtte være på plass før vi kunne begynne 
å implementere punkter som spillerens liv. Vi har prioritert å bruke tid på å opprette en gameworld, en spiller med horisontal bevegelse, en spiller som kan hoppe og et kamera som følger spillerens bevegelser gjennom bybanen. Vi har også en aktiv branch for hinder implementasjon, som nærmer seg et ferdig produkt vi kan merge til main.


### Brukerhistorier
* Som spiller ønsker jeg å navigere karakteren min ved å gå til venstre, høyre og å kunne hoppe ved bruk av piltastene,
  slik at jeg kan navigere meg gjennom spillet på best mulig måte.
* Som spiller trenger jeg også å kunne skille plattformer/hinder fra bakgrunnselementer slik at jeg vet hvordan jeg skal styre spillfiguren.
* Som spiller ønsker jeg en tydelig visning av mine gjenværende liv og eventuelle aktive powerups (som billett), slik at jeg raskt kan vurdere min situasjon og ta riktige beslutninger underveis.
* Som spiller ønsker jeg at kameraet skal følge karakteren min mens jeg beveger meg, slik at jeg alltid har god oversikt over hva som kommer foran meg. 
* Som spiller ønsker jeg at karakteren min skal kunne sample power-ups(feks billett) som gir midlertidige fordeler. 
* Som spiller ønsker jeg at vanskelighetsgraden øker etter hvert som jeg kommer videre i spillet, slik at det forblir utfordrende.
* Som spiller ønsker jeg at lydeffekter og musikk skal endres dynamisk basert på hva som skjer i spillet, slik at atmosfæren blir mer engasjerende.
* Som utvikler ønsker jeg å lage en klasse for plattformer og hindringer, slik at jeg enkelt kan legge til forskjellige typer terreng i spillet.
* Som utvikler ønsker jeg å implementere en robust kollisjonsdeteksjon for bakken og vegger, slik at spilleren ikke kan falle gjennom plattformer eller gå gjennom objekter.
* Som utvikler ønsker jeg å lage en fysikkmotor for hopp og kollisjonsdeteksjon, slik at spilleren kan bevege seg realistisk over plattformer.

## Hvordan vi tenker å gjøre det videre.
- Nå som vi har en god base til spillet blir det lettere å prøve oppsettet med faste roller, hvor vi har ulike hoved ansvarsområder. 
- Alle skal fortsatt være developers og drive med kode.


- Team lead: holder styr på fremdrift og organisering av oppgaver - Fie
- Test ansvarlig : ansvar for tester - Aimee
- Grafisk design : Visuelle elementer - Jenny
- Møteansvarlig : booke rom, ta referat, ta ansvar for å finne fast møtetid - Maja
- Rapportansvarlig : framgang på rapport - Maja
- UX designer : Brukeropplevelse - Kamilla
- Backend utvikler : Overordnet ansvar for struktur og logikk i kode - Maya
- Lydeffekter og musikk ansvarlig: Ansvar for bruk av musikk og lyd, skal man opprette egne lydeffekter? - Fie
- Git ansvarlig - Maya og Fie
* Vi prøver på nytt med de rollene vi satte i del A, men vi er fleksible og kan bytte for at gruppen beholder best arbeidsflyt.

## Team og prosjektmetodikk
* For vår del har det fungert veldig godt med 1-2 lengre møter i uka og hyppige små oppdateringer utenom.
* På møtene fokuserer vi på å dele hva vi har gjort, slik at alle får forståelse for hele koden og ikke bare sin egen del.
* Dette er spesielt viktig i starten hvor flere interface og klasser bruker hverandre.
* Som nevnt i del A ville vi basere oss mest på Scrum og Kanban, nedenfor er hva som fungerte og det som ikke fungerte i denne perioden, knyttet til disse to prosjektsmetodikkene.

### Scrum
* Scrum har fungert i den forstand at vi har jobbet mot fristen til oblig 2, og da har små arbeidsoppgaver vi skal ha gjort fra uke til uke.
* Det passer også med hvor ofte vi har møter, slik at vi kan gi gode tilbakemeldinger til hverandre.
* Akkurat til denne obligen var det vanskelig å holde på de rollene vi satt. Mye fordi noen medlemmer på gruppa har hatt eksamener og dermed ikke hatt like mye tid som andre. 
Vi har da hatt hovedfokus på å bygge basen til spillet og ikke hvem som egentlig hadde hatt hovedansvaret for dette.

### Kanban
* Trello har fungert for oss som en fin oversikt på hva som er i gang, og hva vi skal starte med.
* Dette har vi også oppsummert på hvert møte, og hele tiden setter nye oppgaver som mål.
* Vi prøvde å par programmere, to og to fikk en mindre del av koden de skulle jobbe på sammen. Slik eliminerte vi at det ikke var for mange work-in-progress samtidig.
* Vi fikk spesiell bra suksess når vi delte inn i bakgrunn, player og hinder. Deretter satt vi oss alle sammen når dette måtte merges sammen.
* Kanban passet oss litt bedre denne perioden grunnet fleksibiliteten, men vi ønsker å prøve ut litt fastere roller til oblig 3.

## Gruppedynamikk og kommunikasjon
* Samarbeidet i gruppa har gått veldig fint til nå. Vi har hatt jevnlige møter og kommunisert via discord ellers. Alle er flinke til å spørre om ting og si ifra hvis de ikke kan komme på møter. 
* Det at vi har delt opp oppgaver slik at 2 og 2 jobber sammen, gjør at vi blir litt tryggere i det vi skal utføre, fordi man alltid har noen å diskutere og sparre med. 
* Vi har også prøvd å proggrammere litt sammen muntlig / på storskjerm, slik at alle kan delta og komme med ideer. Det fungerte bra.
* Gruppemøter fungerer godt for å planelegge hva som skal gjøres fremover.
## Hva har vi klart og hva kan forbedres
* Vi har laget flere interface og implementert disse i de aktuelle klassene. Vi har også basert oss på en model-view-controller struktur, med et ControllablePlayerModel- og 
ViewablePlayerModel interface som blir implementert i Player-klassen. Slik får vi bedre oversikt over de ulike metodene brukeren trenger. Klassene vi har laget til nå er en 
GameController, Ground, Player, Position, GameScreen og WelcomeScreen. I tillegg til det har vi en branch med hinder som ikke er merget sammen til main enda. Vi vil nok også 
opprette flere klasser etterhvert som vi kommer videre i utviklingen. Vi har som nevnt fordelt oppgavene i par, for så å samle alt trådene i et felles møte med livekoding, noe som har fungert bra.
* Fremover vil vi fortsette med å jobbe med de ulike klassene, legge til hinder i main, få brukeren til å miste liv, og generelt forbedre spillet videre. Forbedringer vil hele tiden kunne
gjøres jo mer vi får gjort, og vi må passe på å holde ting oversiktelig. Slik spillet er nå så kan spilleren gå ut av skjermen, noe som blant annet skal forbedres etterhvert. Vi må også fokusere mer
på å få testet underveis, og lage tester til metodene våre. 


## Committer
* Vi vet at commitene ikke er like jevne akkurat nå i start fasen.
* Dette kommer fra at medlemmer har hatt ulike mengde tid tilgjengelig, men også at vi har kodet mye sammen.
* Vi prøvde par-programmering nå, og da har Fie og Maya, Maja og Jenny, og Kamilla og Aimee vært par.

## 3 forbredringsprunkter 
* Legge til hinder i spillet
* Spiller må kunne miste liv
* Lage tester!!!


## Krav og spesifikasjon
* Vi har siden forrige oblig prioritert å få laget en base/grunnmur til spillet ved blant annet en spiller, controller og ground slik at vi har noe som vises og kan flyttes på skjermen.
Om vi ikke har kommet forbi MVP, så er vi i hvert fall godt på vei, men vi mangler fortsatt selve "spillreglene" slik at spillet har en mening. 
Fremover må vi jobbe med nettopp dette, å få på plass spillreglene. Ny funksjonalitet vil da bli at spilleren kan miste liv ved å treffe hinder, og at spilleren kan komme seg til mål. 
Vi må også komme i gang med å få laget tester til metodene vi oppretter, slik at vi ikke blir hengende etter på den fronten. 
* Nye funksjonaliteter og hvordan vi fordeler arbeidsoppgaver vil vi avtale ved neste gruppemøte. Der vil vi også bestemme hvordan vi skal prioritere oppgavene fremover.

# Kode 
## Dette har vi fikset siden sist
* Vi har fått en todimensjonal verden.
* Vi har en funksjonell spiller som beveger seg frem og tilbake, og som kan hoppe
* Spilleren beveger seg på en bakke
* Vi har laget en startskjerm
* Vi startet opprinnelig å kode med et "shape render" objekt som player, men har endret til "sprite batch" - som endret hele strukturen på koden
* Vi har opprettet interface og nye klasser
* Vi har også erfart vår første "merge conflict"

* Klassediagram: ![Image](klassediagram.png)



