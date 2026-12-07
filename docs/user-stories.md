# User Stories – Delfinen

## User Story 1 – Brugervenligt program

Som bruger vil jeg have et overskueligt og brugervenligt program,
så jeg nemt kan navigere mellem funktionerne.

**Status:** Done

### Acceptkriterier

- [x] Programmet har en overskuelig hovedmenu.
- [x] Formand, kasserer, træner og medlem har hver deres menu.
- [x] Menupunkterne har beskrivende navne.
- [x] Brugeren kan navigere tilbage til hovedmenuen.
- [x] Ugyldige menuvalg håndteres med fejlbeskeder.
- [x] Ugyldige medlemsnumre håndteres.
- [x] Ugyldige datoer og svømmetider håndteres.
- [x] Brugeren får bekræftelse ved registrering og ændring af oplysninger.
- [x] Programmet er afprøvet og vurderet brugervenligt af andre i gruppen.

---

## User Story 2 – Medlemmers alder og aktivitet

Som formand vil jeg kunne se medlemmers alder, aldersgruppe og
aktivitetsform, så jeg har et overblik over deres medlemskab.

**Status:** Done

### Acceptkriterier

- [x] Medlemmets fødselsdato kan vises.
- [x] Medlemmets alder beregnes automatisk ud fra fødselsdatoen.
- [x] Medlemmer under 18 år kategoriseres som juniorer.
- [x] Medlemmer på 18 år eller derover kategoriseres som seniorer.
- [x] Det vises, om medlemmet er motionist eller konkurrencesvømmer.
- [x] Det vises, om medlemmet har aktivt eller passivt medlemskab.

---

## User Story 3 – Konkurrencesvømmere, hold og discipliner

Som træner vil jeg kunne administrere konkurrencesvømmernes hold,
discipliner og konkurrencedeltagelse, så jeg kan holde styr på
klubbens konkurrencesvømmere.

**Status:** Done

### Acceptkriterier

- [x] Konkurrencesvømmere inddeles automatisk som juniorer eller seniorer ud fra deres alder.
- [x] Konkurrencesvømmere tilknyttes automatisk en træner ud fra deres aldersgruppe.
- [x] Træneren kan tilføje svømmediscipliner til en konkurrencesvømmer.
- [x] Den samme disciplin kan ikke tilføjes flere gange til samme svømmer.
- [x] Træneren kan oprette konkurrencer med navn, sted og dato.
- [x] Træneren kan registrere svømmerens placering og tid i en konkurrence.
- [x] Discipliner, konkurrencer og konkurrenceresultater gemmes og indlæses via CSV.

### Bemærkning

I den oprindelige user story var det formanden, der skulle
administrere svømmediscipliner. I den implementerede løsning
foregår dette gennem trænerens menu.

Hold og træner bestemmes automatisk ud fra svømmerens alder.

---

## User Story 4 – Automatisk medlemsoprettelse

Som bruger vil jeg kunne oprette mig selv som medlem,
så jeg kan blive medlem af klubben uden at kontakte formanden.

**Status:** Done

### Acceptkriterier

- [x] Brugeren kan oprette sig som medlem gennem medlemsportalen ved at indtaste navn, fødselsdato, svømmetype og medlemsstatus.
- [x] Brugeren får automatisk tildelt et medlemsnummer, og medlemsoplysningerne gemmes i CSV-filen.

---

## User Story 5 – Oprettelse og administration af medlemmer

Som formand vil jeg kunne oprette og administrere medlemmer,
så klubbens medlemsregister holdes opdateret.

**Status:** Done

### Acceptkriterier

- [x] Formanden kan registrere medlemmets navn og fødselsdato.
- [x] Formanden kan vælge mellem motionist og konkurrencesvømmer.
- [x] Formanden kan vælge mellem aktivt og passivt medlemskab.
- [x] Medlemmet får automatisk tildelt et unikt medlemsnummer.
- [x] Medlemsoplysninger gemmes i CSV og indlæses ved opstart.
- [x] Formanden kan slette et medlem via medlemsnummeret, hvis medlemmet ikke har registrerede svømmeresultater.
- [x] Ugyldige navne og fødselsdatoer afvises.

### Bemærkning

Medlemmer med registrerede svømmeresultater kan ikke slettes.
Dette er en begrænsning i den nuværende løsning.

---

## User Story 6 – Ændring af medlemsstatus

Som medlem vil jeg kunne se og ændre min medlemsstatus mellem
aktiv og passiv, uden at jeg behøver kontakte formanden.

**Status:** Done

### Acceptkriterier

- [x] Medlemmet kan tilgå sin medlemsprofil ved hjælp af sit medlemsnummer.
- [x] Medlemmet kan se sin nuværende medlemsstatus.
- [x] Medlemmet kan ændre sin status mellem aktiv og passiv.
- [x] Ændringen gemmes i CSV-filen.
- [x] Kontingentberegningen anvender medlemmets aktuelle medlemsstatus.

---

## User Story 7 – Samlet forventet kontingentindtægt

Som kasserer vil jeg kunne se klubbens samlede forventede
kontingentindtægt, så jeg kan få økonomisk overblik.

**Status:** Done

### Acceptkriterier

- [x] Kassereren kan tilgå den forventede kontingentindtægt fra sin menu.
- [x] Alle registrerede medlemmer indgår i beregningen.
- [x] Aktive medlemmer under 18 år beregnes til 1.000 kr.
- [x] Aktive medlemmer fra 18 til og med 60 år beregnes til 1.600 kr.
- [x] Aktive medlemmer over 60 år beregnes til 1.200 kr.
- [x] Passive medlemmer beregnes til 500 kr.
- [x] Alle medlemmers kontingenter lægges sammen.
- [x] Det samlede forventede beløb vises.
- [x] Antallet af medlemmer og det aktuelle kontingentår vises.
- [x] Beregningen er dækket af tests.

---

## User Story 8 – Svømmeresultater og Top 5

Som træner vil jeg kunne registrere og se konkurrencesvømmernes
resultater samt Top 5 inden for de forskellige svømmediscipliner,
så jeg kan følge deres præstationer.

**Status:** Done

### Acceptkriterier

- [x] Træneren kan registrere træningsresultater med disciplin, svømmetid og dato.
- [x] Træneren kan se en svømmers bedste træningstid og dato inden for hver tilknyttet disciplin.
- [x] Træneren kan finde en konkurrence og se de tilhørende konkurrenceresultater.
- [x] Top 5 vises for alle fire svømmediscipliner, opdelt i juniorer og seniorer.
- [x] Top 5 sorteres efter hurtigste svømmetid og viser maksimalt fem forskellige svømmere pr. liste.
- [x] Kun aktive og registrerede konkurrencesvømmere indgår i Top 5.
- [x] Svømmeresultater gemmes i CSV og indlæses ved opstart.
- [x] Top 5-funktionen er dækket af tests.

### Bemærkning

Programmet viser automatisk Top 5 for alle svømmediscipliner
og begge aldersgrupper.

Programmet viser svømmerens bedste træningsresultat frem for
en komplet historik over alle træningsresultater.

---

## User Story 9 – Medlemsoversigt

Som formand vil jeg kunne se en liste over klubbens medlemmer,
så jeg kan få et samlet overblik over medlemsregistret.

**Status:** Done

### Acceptkriterier

- [x] Formanden kan åbne en samlet medlemsoversigt.
- [x] Antallet af registrerede medlemmer vises.
- [x] Medlemmernes navn og medlemsnummer vises.
- [x] Medlemmernes fødselsdato, alder og aldersgruppe vises.
- [x] Medlemmernes svømmetype og medlemsstatus vises.

---

## User Story 10 – Medlemmer i restance

Som kasserer vil jeg kunne se en liste over medlemmer i restance,
så jeg kan kontakte dem, der mangler at betale kontingent.

**Status:** Done

### Acceptkriterier

- [x] Kassereren kan åbne en restanceliste fra sin menu.
- [x] Medlemmer, der ikke har betalt efter betalingsfristen, fremgår af listen.
- [x] Medlemmer, der har betalt for det aktuelle år, fremgår ikke af listen.
- [x] Nyoprettede medlemmer kommer ikke i restance på selve oprettelsesdatoen.
- [x] Navn, medlemsnummer, medlemsstatus og skyldigt kontingent vises for hvert medlem i restance.
- [x] Det samlede antal medlemmer i restance og det samlede skyldige beløb vises, når der er restancer.
- [x] Restancelogikken er dækket af tests.

### Bemærkning

Betalingsfristen er som udgangspunkt den 1. januar.
For medlemmer, der oprettes senere på året, anvendes
medlemmets oprettelsesdato som betalingsfrist.

---

## User Story 11 – Beregning og registrering af kontingent

Som kasserer vil jeg kunne beregne og registrere et medlems
årlige kontingentbetaling, så medlemmet bliver opkrævet det
korrekte beløb, og betalingerne kan administreres.

**Status:** Done

### Acceptkriterier

- [x] Kassereren kan finde et medlem via medlemsnummeret.
- [x] Aktive medlemmer under 18 år betaler 1.000 kr. årligt.
- [x] Aktive medlemmer fra 18 til og med 60 år betaler 1.600 kr. årligt.
- [x] Aktive medlemmer over 60 år får 25 % rabat og betaler 1.200 kr. årligt.
- [x] Passive medlemmer betaler 500 kr. årligt.
- [x] Medlemmets oplysninger og beregnede kontingent vises.
- [x] Kassereren kan registrere en kontingentbetaling for det aktuelle år.
- [x] Betalingen registreres med medlemsnummer, beløb, årstal og betalingsdato.
- [x] Systemet forhindrer dobbeltbetaling for samme kontingentår.
- [x] Betalingsoplysninger gemmes i CSV og indlæses ved opstart.
- [x] Kontingentberegning og betalingsregistrering er dækket af tests.

### Bemærkning

Kontingentbetaling registreres automatisk for det aktuelle år
og med dagens dato. Kassereren kan ikke manuelt vælge et
tidligere betalingsår gennem brugerfladen.

---

## Scrumboard

Projektets Scrumboard findes på Trello:

https://trello.com/b/M4RxlUpF/delfin-projekt
