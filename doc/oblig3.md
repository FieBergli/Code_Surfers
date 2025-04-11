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
3. Bevege spillerern frem og tilbake på brettet ved bruk av piltaster og space
4. Spilleren beveger seg på en bakke/ground
5. Hinder plassert i banen (gammel dame og billettkontrollør (hinder som beveger seg) og koffert (statisk hinder))
6. Registrere antall liv, spilleren skal starte med tre liv, og skal kunne miste liv dersom spilleren kolliderer med et hinder
7. Start- og sluttskjerm. Start skjerm har en knapp som sender bruker til starten av spillet. Slutt skjerm viser statistikk over brukerens runde, om det er game over eller fullført spill.

### Forventet slutt produkt 
* En spiller kan bevege seg med piltastene og bruker museklikk på hjem og avslutt skjerm.
* Spillet skal bestå en en figur og en bakgrunn hvor vi ser både himmelen og bybanen.
* Spilleren har tre liv som det er mulig å miste, men ikke mulig å få flere liv underveis.
* Hinderne i spillet skal gjøre det vanskeligere for spilleren å komme seg til mål (Flesland)
* Hindere består av koffert, gammel dame og billettekontrollør
  * Koffert står i veien, ikke skadelig men må hoppe over.
  * Gammel dame går frem og tilbake, spiller mister et liv dersom du treffer henne, men det er mulig å hoppe over henne.
  * Billettekontrollør står i ro og det er ikke mulig å hoppe over. Du må kjøpe en billette når du møter han, det koster 30 kr. Har du ikke nok penger mister du et liv for å komme forbi han.
* Spilleren kan også plukke opp mynter og jumping shoes på veien
  * myntene brukes for å kjøpe billette
  * jumping shoes er en powerup som gjør at spilleren kan gå på taket av bybanen, når tiden går ut vil spiller falle inn i bybanen.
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
* Vi har gått vekk fra de originale rollene, og fordeler heller oppgaver på hvert møte.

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
Vi har benyttet oss av prosjektmetodikkene Scrum og Kanban, og det har fungert veldig godt for vårt team. 

### Scrum
Vi har tatt inspirasjon fra prosjektmetodikken Scrum ved å holde jevnlige møter 
gjennom prosjektet. Vi har hatt mellom 1-2 møter hver uke hvor vi setter et mål 
om hva vi ønsker å få til før neste møte. Likevel så har vi ikke hatt det så strengt 
at alle må vært ferdig med oppgaven sin før neste måte, det fører oss over til den 
andre prosjektmetodikken Kanban. 

### Kanban
Ettersom at Kanman er litt mer flytende fremdrift, så har vi benyttet oss litt av denne 
metodikken også. Selv om vi i utgangspunktet har en målsetning om hva som skal være klart 
før hvert møte, så er det ikke alltid det lar seg gjøre. Derfor har vi en Trello tavle hvor
vi hele tiden kan si om noe er "in-progress" eller om det er ferdig. Så fort man er ferdig 
med sin oppgave så har vi vist det i det neste møte.

Vi synes kombinasjonen av Scrum og Kanban har fungert godt for oss, det sikrer at alle har arbeidsoppgaver
de jobber med hver uke, men dersom man finner ut at noe tar lengre tid eller er vanskligere enn antatt så 
har de ikke en fast "deadline". I stedet kan man jobbe videre med samme arbeidsoppgave til neste møte.

## Gruppedynamikk og kommunikasjon


## Hva har vi klart og hva kan forbedres


* Vi har akukrat funnet funskjonen i git hvor man sender en merge request.
Dette er noe vi desverre ikke har gjort foreløpig, ettersom vi ikke var klar over denne funskjonen.
Dette lar oss kjøre endringene vi prøver å merge gjennom git pipelines, la en annen gjøre codereview og godkjenne endringer 
før vi gjennomfører en merge. Dette ser vi veldig verdien av, og skal fortsette med dette heretter. 


### Committer


### 3 forbredringspunkter


## Krav og spesifikasjon
* Siden forrige oblig har vi prioritert testing, hindere/coin collection, liv-system og JavaDoc. Vi har nå kommet et godt stykke forbi alle punktene i MVP. Vi har valgt å prioritere funksjonalitet som gjør det mulig å spille spillet fra start til slutt, som kollisjoner, liv, hinder, powerups og myntsamling, slik at spillet får en tydelig mening og progresjon.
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
* Man kan også restarte spillet.
* Vi har lagt til mynter, både på bakken og taket av "bybanen"
* Vi har fått en en kontrollør man må betale for å komme forbi (hvis ikke mister man liv)
* Jumping shoes er en powerup som er lagt til, der man kommer seg opp til taket og den har en timer, når den er over går man tilbake til bakken.
* Vi er i prosessen å legge til lyder, noen er lagt til
* Vi har lagt til en del tester
* Render metoder er flyttet til view for å følge MVC

* Klassediagram: ![Image](projectDiagram.png)







