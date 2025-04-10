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


### Scrum


### Kanban


## Gruppedynamikk og kommunikasjon


## Hva har vi klart og hva kan forbedres


### Committer


### 3 forbredringsprunkter


## Krav og spesifikasjon
Siden forrige oblig har vi prioritert tester, hindere/coin collector, liv og javadoc. På de fleste MVP punktene har vi kommet forbi.


## Kode
### Dette har vi fikset siden sist


* Klassediagram:






