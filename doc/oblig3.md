# Rapport – innlevering 3
**Team: 3 på gruppe 6** *CodeSurfers* – *Jenny Eidesvik, Aimee Hong, Kamilla Haugeland, Fie Bergli, Maya Sommerro Evensen, Maja Cavlek*

## Referat fra alle møter vi har hatt knyttet oblig 3
- Vi har hatt ca. et møte i uken, og deretter gikk hverandre opptaderinger over discord eller når vi har sett hverandre. Denne måten har funket vedlig bra for oss
  https://docs.google.com/document/d/1KWYq6l0AMgY2XL5TxLnjAcaOce_olfSMZPGUo4RAbGM/edit?usp=sharing 

- Link til trelloboard, litt usikker om man kan ha en observator på trello uten premium versjonen.
  https://trello.com/invite/b/6799f29f936f47e3402f86df/ATTI49343822b2d0e9111a85b30ba76688a1003B2EF1/inf112

  
## Få oversikt over forventet produkt
### MVP
1. Vise et bilde av en bybane, 2D verden
2. Vise frem figur
3. Bevege spilleren frem og tilbake på brettet ved bruk av piltaster og space
4. Spilleren beveger seg på en bakke/ground
5. Hinder plassert i banen (gammel dame og billettkontrollør (hinder som beveger seg) og koffert (statisk hinder))
6. Registrere antall liv, spilleren skal starte med tre liv, og skal kunne miste liv dersom spilleren kolliderer med et hinder
7. Start- og sluttskjerm. Start skjerm har en knapp som sender bruker til starten av spillet. Slutt skjerm viser statistikk over brukerens runde, om det er game over eller fullført spill.

### Forventet slutt produkt 
* En spiller kan bevege seg med piltastene, og bruker museklikk på hjem- og sluttskjerm.
* Spillet skal bestå en en figur og en bakgrunn hvor vi ser både himmelen og bybanen.
* Spilleren har tre liv som det er mulig å miste, og det er ikke mulig å få flere liv underveis.
* Hinder i spillet skal gjøre det vanskeligere for spilleren å komme seg til mål (Flesland)
* Hinderne består av koffert, gammel dame og billettkontrollør
  * Koffert står i veien, ikke skadelig men må hoppe over.
  * Gammel dame går frem og tilbake. Spilleren mister et liv dersom man treffer henne, men det er mulig å hoppe over henne.
  * Billettekontrollør står i ro og det er ikke mulig å hoppe over. Man må kjøpe en billett når man møter han, det koster 30 kr. Har man ikke nok penger mister man et liv for å passere han.
* Spilleren kan også plukke opp mynter og jumping shoes på veien
  * Myntene brukes for å kjøpe billett
  * Jumping shoes er en powerup som gjør at spilleren kan gå på taket og unngår hinderne på bybanen. Når tiden går ut vil spilleren falle ned igjen i bybanen.
* Spilleren kommer seg i mål når den når Flesland på enden av bybanen.

### Brukerhistorier
* Som spiller ønsker jeg å navigere karakteren min ved å gå til venstre, høyre og å kunne hoppe ved bruk av piltastene,
  slik at jeg kan navigere meg gjennom spillet på best mulig måte.
* Som spiller trenger jeg også å kunne skille plattformer/hinder fra bakgrunnselementer slik at jeg vet hvordan jeg skal styre spillfiguren.
* Som spiller ønsker jeg en tydelig visning av mine gjenværende liv og eventuelle aktive powerups (som billett), slik at jeg raskt kan vurdere min situasjon og ta riktige beslutninger underveis.
* Som spiller ønsker jeg at kameraet skal følge karakteren min mens jeg beveger meg, slik at jeg alltid har god oversikt over hva som kommer foran meg.
* Som spiller ønsker jeg at karakteren min skal kunne sample power-ups(coins og jumping-shoes) som gir midlertidige fordeler.
* Som spiller ønsker jeg å kunne bruke myntene jeg samler opp på veien. 
* Som spiller ønsker jeg at vanskelighetsgraden øker etter hvert som jeg kommer videre i spillet, slik at det forblir utfordrende.
* Som spiller ønsker jeg at lydeffekter og musikk skal endres dynamisk basert på hva som skjer i spillet, slik at atmosfæren blir mer engasjerende.
* Som spiller ønsker jeg å bruke en powerup som lar meg hoppe høyere og nå nye områder, slik at jeg får flere muligheter i spillet.
* Som utvikler ønsker jeg å lage en klasse for plattformer og hindringer, slik at jeg enkelt kan legge til forskjellige typer terreng i spillet.
* Som utvikler ønsker jeg å implementere en robust kollisjonsdeteksjon for bakken og vegger, slik at spilleren ikke kan falle gjennom plattformer eller gå gjennom objekter.
* Som utvikler ønsker jeg å lage en fysikkmotor for hopp og kollisjonsdeteksjon, slik at spilleren kan bevege seg realistisk over plattformer.
* Som utvikler ønsker jeg et klart filsystem hvor det er klart adskilte klassen som følger MVC prinsippet.


## Hvordan fungerte rollene?
* Vi har etter litt refleksjon funnet ut at for rigide roller ikke fungerer for oss som et team. Vi har heller 
behov for å fordele arbeidsoppgaver etter kompetanse og interresse, da dette gir mer motivasjon og frihet i jobbingen. 
I praksis vil dette si at vi tar fordeler oppgaver på hvert møte, og diksturer hva denne oppgaven innebærer,
blandt annet at man skriver tester for egen kode. Dette fungerer veldig fint for oss, ettersom alle er motiverte og tar initiativ til
neste oppgave når den forrige er implementert. Noe som har fungert med faste roller er å ha én som er ansvarlig for å booke møterom og 
ta referat. 


## Hvordan vi tenker å gjøre det videre.
- Videre skal vi fortsette med hyggige møter, god kommunikasjon og jobbe med prosjektet slik det er beskrevet over. 
  Vi holder fortsatt på rolle-titlene våre, men tenker mer på de som et ekstra ansvar for
  å følge med på disse områdene, og minne andre teammedlemmer på riktig protokoll.
- Vi holder fortsatt på rolle-titlene våre, men tenker mer på de som et ekstra ansvar for
  å følge med på disse områdene, og minne andre teammedlemmer på riktig protokoll.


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

Vi har nå oppnådd MVP, og kan begynne å finpusse, skrive nok tester og diskutere hvordan sluttproduktet skal se ut. 

## Team og prosjektmetodikk
Vi har benyttet oss av prosjektmetodikkene Scrum og Kanban, og det har fungert veldig godt for vårt team. 

### Scrum
Vi har tatt inspirasjon fra prosjektmetodikken Scrum ved å holde jevnlige møter 
gjennom prosjektet. Vi har hatt mellom 1-2 møter hver uke hvor vi setter et mål 
om hva vi ønsker å få til før neste møte. Likevel har vi ikke hatt det så strengt 
at alle må være ferdig med oppgaven sin før neste møte, som fører oss over til den 
andre prosjektmetodikken Kanban. 

### Kanban
Ettersom at Kanban har litt mer flytende fremdrift, så har vi benyttet oss litt av denne 
metodikken også. Selv om vi i utgangspunktet har en målsetning om hva som skal være klart 
før hvert møte, så er det ikke alltid det lar seg gjøre. Derfor har vi en Trello tavle hvor
vi hele tiden kan si om noe er "in-progress" eller om det er ferdig. Så fort man er ferdig 
med sin oppgave, så har vi vist det til hverandre i det neste møte.

Vi synes kombinasjonen av Scrum og Kanban har fungert godt for oss. Det sikrer at alle har arbeidsoppgaver
man jobber med hver uke, men dersom man finner ut at noe tar lengre tid eller er vanskeligere enn antatt så 
har vi ikke en fast "deadline". I stedet kan man jobbe videre med samme arbeidsoppgave til neste møte.

## Gruppedynamikk og kommunikasjon
* Samarbeidet i gruppen går veldig bra. Vi har jevnlige møter og kommuniserer godt oss i mellom. Alle er flinke til å spørre om ting, og gi beskjed dersom man ikke kan komme på møte. Vi opplever det som en stor fordel at alle sitter på samme lesesal. 
* Siden sist har vi fordelt oppgaver litt etter hvert møte, slik at alle har noe å gjøre. Selv om vi ikke jobber like mye sammen 2 og 2, så diskuterer vi fortsatt med hverandre og hjelper til ved behov.
* På møtene har vi gått gjennom ny kode, slik at hver og en kan forklare hva man har gjort og at de andre får bedre forståelse for koden og kan komme med eventuelle nye ideer.
* Et problem vi har møtt på er at kommunikasjonen må gå bedre når flere jobber i samme klasse og legger til nye elementer. Vi fikk et problem der flere jobbet i player-klassen
samtidig, hvor den ene parten brukte et nytt sprite objekt, men ikke den andre. På møtet i etterkant brukte vi derfor lang tid på å ordne opp i noe som kunne gått lettere for seg om kommunikasjonen var bedre. 
* Vi har også opplevd at det blir litt vanskelig når to med samme oppgave ikke jobber sammen om det, og når to ubevisst jobber i samme branch. Likevel har vi for hvert problem
klart å løse opp i det, og kommunisert godt med hverandre for å eventuelt fikse opp i problemene. 
* Vi kommer til å fortsette med gruppemøter for å planlegge hva som skal gjøres fremover, da vi opplever at det fungerer bra for oss.


## Hva har vi klart og hva kan forbedres
* Vi har klart å lage et fungerende spill hvor spilleren kan miste liv og dø
* Vi har klart å implementere hinder og powerUps på banen
* Vi har klart å lage hitbox og en logikk som sjekker om ulike objekter treffer hverandre
* Vi har klart å legge inn lyd
* Vi har klart å lage en startskjerm, "active-game" skjerm og "play-again"-skjerm

* Vi kan forbedre det visuelle (Legge inn et annet bilde for Old Lady)
* Vi kan forbedre bakgrunnen, slik at det skyene ikke blir kuttet 
* Vi skal få lagt inn en "How to play" på start skjermen 
* Vi kan forbedre testene, slik at den tester enda større del av koden
* Vi kan bli bedre på å merge i git og ikke direkte i IntelliJ:
* Vi har akukrat funnet funskjonen i git hvor man sender en merge request.
Dette er noe vi desverre ikke har gjort foreløpig, ettersom vi ikke var klar over denne funskjonen.
Dette lar oss kjøre endringene vi prøver å merge gjennom git pipelines, la en annen gjøre codereview og godkjenne endringer 
før vi gjennomfører en merge. Dette ser vi veldig verdien av, og skal fortsette med dette heretter.

### Committer
* Comittene er noe skjevt fordelt, men det kommer av at medlemmene på gruppen committer på ulike tidspunkt. 
Noen committer ofte og etter små endringer, mens noen venter med å committe til de er ferdige med det man holder på med. 

### 3 forbredringspunkter
* Fortsette å lage tester
* Visuell grafikk, få inn nye bilder og diverse
* Lage hjelpeskjerm med spill instrukser


## Krav og spesifikasjon
* Siden forrige oblig har vi prioritert testing, hindere/coin collection, liv-system og JavaDoc. Vi har nå kommet et godt stykke forbi alle punktene i MVP. 
Vi har valgt å prioritere funksjonalitet som gjør det mulig å spille spillet fra start til slutt, som kollisjoner, liv, hinder, powerups og myntsamling, slik at spillet får en tydelig mening og progresjon.
* Fremover vil vi fokusere på å:
  - Legge til en hjelpeskjerm fra startskjermen som forklarer hvordan spillet fungerer
  - Fullføre lydeffektene for å gjøre spillet mer engasjerende
  - Skrive flere tester
  - Forbedre UX-design og brukeropplevelse
* Når vi oppdager bugs (for eksempel feil i kollisjonsdeteksjon), prioriterer vi å fikse dem raskt for å opprettholde en stabil spillopplevelse.


## Kode
### Dette har vi fikset siden sist
* Vi har lagt inn hinder av typen koffert
* Man kan nå miste liv
* Man kan restarte spillet.
* Vi har lagt til mynter, både på bakken og taket av bybanen
* Vi har fått en en kontrollør man må betale for å komme forbi (hvis ikke mister man liv)
* Jumping shoes er en powerup som er lagt til: man kommer seg opp til taket, den har en timer som teller ned, og når den er over går man tilbake til bakken
* Vi er i prosessen med å legge til lyder, noen er lagt til allerede
* Vi har lagt til en del tester
* Render metoder er flyttet til view for å følge MVC

* Klassediagram: ![Image](projectDiagram.png)


## Testing
* Vi har lagt inn configuration under jacoco i pom-filen for å unngå å teste filene i view.
* Vi har testet alle obstacles og powerups, med unntak av jumpingShoesFactory
* Vi har laget en del tester til player, men hele klassen blir ikke testet enda
* Vi har flyttet render-metodene til en egen render-klasse i view, ettersom de er vanskelige å teste







