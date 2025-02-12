# Rapport – innlevering 1
**Team: 3 på gruppe 6** *CodeSurfers* – *Jenny Eidesvik, Aimee Hong, Kamilla Haugeland, Fie Bergli, Maya Sommerro Evensen, Maja Cavlek*

## A1
## Om spillet
*«Turisten er på bybanen og skal prøve å komme seg til Bergen lufthavn. 
På bybanen til Flesland møter turisten på ulike hindere som hun må komme seg forbi. 
Hjelp turisten med å finne billett når kontrollørene kommer, hoppe over kofferter, og dukke unna gamle damer. »*

## Kjøring
* Kompileres med `mvn package`.
* Krever Java 21 eller senere

## Kjente feil
* Ingen kjente feil hittil

## Credits
* Nåværende har vi ikke brukt noen andre kilder

## Roller 
* Alle medlemmer er developers,
  Team lead: holder styr på fremdrift og organisering av oppgaver - Fie
  Test ansvarlig : ansvar for tester - Aimee
  Grafisk design : Visuelle elementer - Jenny
  Møteansvarlig : booke rom, ta referat, ta ansvar for å finne fast møtetid - Maja
  Rapportansvarlig : framgang på rapport - Maja
  UX designer : Brukeropplevelse - Kamilla
  Backend utvikler : Overordnet ansvar for struktur og logikk i kode - Maya
  Lydeffekter og musikk ansvarlig: Ansvar for bruk av musikk og lyd, skal man opprette egne lydeffekter? - Fie
  Git ansvarlig - Maya og Fie
* Vi valgte disse rollene ut i fra hva folk ønsket nå, men også hva folk føler seg trygge på.
* Vi er åpne for at rollene kan endres underveis om det skulle vært ønskelig.

### Trello
* Vi bruker Trello for å ha kontuerlig kontroll over som er gjort og bør gjøres. 

## A2
## Konsept 
* Spillfigur som kan styres – gå til høyre/venstre, hoppe oppover, dukke
* Todimensjonal verden:
    * Plattform – horisontal flate spilleren kan stå eller gå på (inkludert «kofferter, bakken og taket»)
    * Vegg – vertikal flate som spilleren ikke kan gå gjennom, gjerne usynlig for å bli tvunget ned i bybanen eller en tunnel. Kofferter vil også ha en vertikal del man ikke kan passere.
    * Spilleren beveger seg oppover ved å hoppe, og nedover ved å falle,  Fiender som beveger seg og er skadelige ved berøring, Gammel dame med handlevogn (dukke), mister liv hvis man ikke dukker. Billettkontrollører ( du må escape kontrolløren ved å ha en billett). Mister liv om du ikke har en gyldig billett.*
* Spilleren kan samle penger ved å plukke opp penger på veien
  * Pengene vil på slutten av spillet gjøres om til hvilken ferie reise spilleren får.
    jo mer jo kulere ferie destinasjon fra flesland.
* Utfordringen i spillet: Komme seg til Flesland uten å miste alle tre liv (unngå hindringer på veien).
  * Hinder:
    * Gammel dame med handlevogn (dukke), mister liv hvis man ikke dukker.
    * Kofferter (hoppe over), mister ikke liv, bare hinder i banen.
    * Billettkontrollører ( du må escape kontrolløren ved å ha en billett). Mister liv om du ikke har en gyldig billett.
    * vegg som tvinger deg ned i toget igjen
    * Power up: Billett! Gir deg mulighet til å passere billettkontrollør uten å miste liv.

  * Det finnes plattformer (kofferter) slik at turisten kan hoppe opp på taket av bybanen for å unngå kontrollørene. 
  Det kommer også svevende billetter som turisten kan bruke for å passere kontrolløren, billetten er på en timer og utgår.
* spilleren starter med tre liv, ingen mulighet for å få flere, blir Game Over.

### Aspekter 
* Verden er bygget opp av pixler. Vi tenkte det ville se med naturlig ut mtp hoppene.
* Verden er større enn skjermen og scroller horisontalt
* Verden har plattformer som man kan hoppe opp gjennom
* Spilleren kan dukke unna fiender
* «Power-ups» som gir spilleren billett for å komme forbi kontrolløren
* Skjulte gjenstander, billetten??
* Akrobatikk, hoppe, dukke, gå frem og tilbake, falle

Vi bruker Mario Bros. (1983) som inspirasjon og referanse til spillet.


## A3
## Velg og tilpass en prosess for teamet 
* Vi ser for oss en kombinasjon av scrum og kanban hovedsakelig. 
Ettersom vi har frister å forholde oss til, så passer det fint for oss.

  * Møter og hyppighet av dem
    * Følge en møteplan, slik at det blir effektivt.
    * Møtes minst 2 ganger i uka (gruppetime onsdag + en annen dag som passer for alle den uka)
  * Kommunikasjon mellom møter
    * Discord
    * Lesesalen
  * Arbeidsfordeling
    * Fordele oppgaver etter hvert møte
    * Vite hva som må bli gjort til neste møte
  * Oppfølging av arbeid
    * Gå gjennom det man har gjort fra forrige møte
  * Deling og oppbevaring av felles dokumenter, diagram og kodebase
    * Google docs
    * Pushe og pulle ofte (Jobbe på ulike filer i prosjektet, for å unngå merge conflict)
    * I tilfeller hvor to må jobbe i samme fil, vil de parprogrammeres for å unngå merge konflikt.
  * Regler for Git
    * Lag gren for nye features
    * Merge når ferdig
    * Slett og start ny gren
    * Gjør alt på gren/branch som så merges med -v main
    * Alle skal skrive commit meldinger på samme språk (Norsk)

Vi tenker å møtes regelmessig og fordele arbeidsoppgaver underveis. 
Etter hvert møte så får man en oppgave som man skal jobbe med frem til neste møte. 
To personer i gruppa starter med å sette opp prosjektet, 
mens resten av gruppen gjør ferdig innleveringen (A).


## Få oversikt over forventet produkt

Turisten skal komme seg til Flesland for å reise på ferie. For å komme seg til flyplassen må turisten ta bybanen. 
På bybanen kan turisten møte på ulike hinder, og kan ved hjelp av en billett komme seg forbi.
I tillegg kan turisten samle opp penger på vei til flyplassen, og destinasjonen avhenger av hvor mye penger turisten har klart å samle opp.

### MVP
* Vise frem figur som kan bevege seg
* At det kommer inn hinder
* Spiller må kunne miste liv
* Start og slutt skjerm.

### Brukerhistorie 
* Som spiller ønsker jeg å navigere karakteren min ved å gå til venstre, høyre og å kunne hoppe ved bruk av piltastene, 
slik at jeg kan navigere meg gjennom spillet på best mulig måte. 
* Som spiller trenger jeg også å kunne skille plattformer/hinder fra bakgrunnselementer slik at jeg vet hvordan jeg skal styre spillfiguren.
* Som spiller ønsker jeg en tydelig visning av mine gjenværende liv og eventuelle aktive powerups (som billett), slik at jeg raskt kan vurdere min situasjon og ta riktige beslutninger underveis.

## A4
Vi har startet å eksperimentere med kode-skjelettet.

Nå har vi fått en hvit boks med en svart bakgrunn. Boksen kan man styre med piltastene, så den kan gå opp, ned og til begge sidene.

## A5
## Oppsummering

Vi har kommet godt i gang med prosjektet og allerede begynt med å ha 2 møter i uka. 
Samarbeidet har funket veldig bra, vi kommuniserer godt underveis i møtene og mellom møtene gjennom andre kommunikasjonskanaler. 
Hittil har vi ikke brukt Trello så mye, men vi ønsker å bruke dette verktøyet mer fremover. Vi hadde litt utfordringer med nedlastninger og brukte litt mye tid på dette, 
men nå har alle fått det på plass. Det har fungert veldig bra å jobbe i Google docs, så alle har tilgang til de samme filene.  

