package ui;

import domain.*;
import persistence.CompetitionCsvFileHandler;
import persistence.MemberCsvFileHandler;
import persistence.MemberIdFileHandler;
import persistence.PaymentCsvFileHandler;
import persistence.ResultLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.time.Period;
import java.time.format.DateTimeParseException;

public class ConsoleUI {
    Club club;

    private final MemberCsvFileHandler fileHandler;
    private final PaymentManager paymentManager;
    private final PaymentCsvFileHandler paymentFileHandler;
    private final MemberIdFileHandler memberIdFileHandler;
    private final CompetitionCsvFileHandler competitionFileHandler;
    private final ResultLoader resultLoader;

    public ConsoleUI(Club club, MemberCsvFileHandler fileHandler,
                     PaymentManager paymentManager, PaymentCsvFileHandler paymentFileHandler,
                     MemberIdFileHandler memberIdFileHandler, CompetitionCsvFileHandler competitionFileHandler,
                     ResultLoader resultLoader){
        this.club = club;
        this.fileHandler = fileHandler;
        this.paymentManager = paymentManager;
        this.paymentFileHandler = paymentFileHandler;
        this.memberIdFileHandler = memberIdFileHandler;
        this.competitionFileHandler = competitionFileHandler;
        this.resultLoader = resultLoader;
    }

    public void run (){
        boolean running = true;
        while (running){
            showMainMenu();
            int choice = readInt("Indtast valg ");
            IO.println();
            switch (choice){
                case 1 -> FormandMenu();
                case 2 -> KassererMenu();
                case 3 -> TrænerMenu();
                case 4 -> introMemberMenu();
                case 0 -> running = false;
                default -> IO.println("Ugyldigt valg. Prøv igen");

            }

        }
    }

    private void showMainMenu (){
        printHeader("DELFINEN - HOVEDMENU");
        IO.println("1. Formand");
        IO.println("2. Kasserer");
        IO.println("3. Træner");
        IO.println("4. Medlem");
        IO.println();
        IO.println("0. Afslut");
        printDivider();


    }

    public void FormandMenu (){
        boolean inMenuFormand = true;
        while (inMenuFormand){
            showInMenuFormand ();
            int choice = readInt("Indtast valg: ");
            switch (choice){
                case 1 -> createMember();
                case 2 -> showMember();
                case 3 -> DeleteMember();
                case 0 -> inMenuFormand = false;
                default -> IO.println("Ugyldigt valg. Prøv igen");

            }
        }
    }

    private void showInMenuFormand() {
        printHeader("FORMAND - MEDLEMMER");
        IO.println("1. Registrer medlem");
        IO.println("2. Vis medlemmer");
        IO.println("3. slet medlem");
        IO.println();
        IO.println("0. Tilbage til hovedmenuen");
        printDivider();
    }

    private void createMember() {
        String name = readName();
       LocalDate birthDate = readBirthDate();

        SwimmerType swimmingLevel = chooseSwimmerType();

        // Membershipstatus oprettes nu i en anden metode da, den også skal bruges i medlemsmenu'
        MembershipStatus status = chooseMembershipStatus();


        if (!reserveNextMemberID()) {
            return;
        }
        Member member = club.createMember(name, birthDate, swimmingLevel, status);

        if (!saveMembers()) {
            club.deleteMember(member.getMemberID());
            return;
        }

        IO.println();
        IO.println("Medlem oprettet: " + member.getName());
        IO.println("Medlemsnummer: " + member.getMemberID());
    }

    private void showMember() {
        printHeader("MEDLEMSOVERSIGT");
        IO.println("Antal registrerede medlemmer: " + club.getMembers().size());
        if (club.getMembers().isEmpty()){
            IO.println("Der er ingen registrerede medlemmer");
            return;
        }


        for (Member member : club.getMembers()){
        printDivider();
        printMemberDetails(member);
        }

    }

    private void DeleteMember() {
        int id = readInt("Medlemsnummer på medlemmet der skal slettes: ");
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Der findes intet medlem med nummer " + id);
            return;
        }

        if (club.findResult(member) != null) {
            IO.println("Medlemmet kan ikke slettes, da det har svømmeresultater.");
            return;
        }

        club.deleteMember(id);
        if (!saveMembers()) {
            club.addLoadedMember(member);
            return;
        }
        IO.println("Medlemmet er slettet: " + member.getName());
        IO.println("Medlemsnummer: " + member.getMemberID());
    }

    public void KassererMenu(){
        boolean inMenuKasserer = true;
        while (inMenuKasserer){
            showInMenuKasserer ();
            int choice = readInt("Indtast valg: ");
            switch (choice){
                case 1 -> showExpectedIncome();
                case 2 -> showArrears();
                case 3 -> registerPayment();
                case 4 -> showMemberFee();
                case 0 -> inMenuKasserer = false;
                default -> IO.println("Ugyldigt valg. Prøv igen");

            }
        }
    }

    private void showInMenuKasserer() {
        printHeader("KASSERER - ØKONOMI");
        IO.println("1. Forventet kontingent i alt");
        IO.println("2. Restanceliste");
        IO.println("3. Registrer betaling");
        IO.println("4. Beregn et medlems kontigent");
        IO.println();
        IO.println("0. Tilbage til hovedmenuen");
        printDivider();
    }

    private void registerPayment() {
        printHeader("REGISTRER BETALING");
        int id = readInt("Indtast medlemsnummer: ");
        IO.println();
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Medlemmesnummer kan ikke findes");
            return;
        }
        LocalDate today = LocalDate.now();
        int year = today.getYear();

        int amount = paymentManager.calculateFee(member.getAge(), member.getStatus());
        boolean registered = paymentManager.registerPayment(member.getMemberID(), year, amount, today);
        if (!registered) {
            IO.println("Medlemmet har allerede betalt kontigent for " + year);
            return;
        }
        if (!savePayments()) {
            paymentManager.removePayment(member.getMemberID(), year);
            IO.println("Betalingen blev ikke gemt. Prøv igen.");
            return;
        }
        printDivider();
        IO.println("BETALING REGISTRERET");
        IO.println("Medlem: " + member.getName());
        IO.println("Medlemsnummer: " + member.getMemberID());
        IO.println("kontigentår: " + year);
        IO.println("Betalt beløb: " + amount + " kr.");
        IO.println("Betalingsdato: " + today);
        printDivider();
    }


    private void showMemberFee() {
        printHeader("MEDLEMSKONTIGENT");
        int id = readInt("Indtast medlemsnummer: ");
        Member member = club.findMember(id);
        IO.println();

        if (member == null) {
            IO.println("Medlemsnummeret kan ikke findes");
            return;
        }
        int fee = paymentManager.calculateFee(member.getAge(), member.getStatus());
        printDivider();
        IO.println("Medlem: " + member.getName());
        IO.println("Medlemsnummer: " + member.getMemberID());
        IO.println("Alder: " + member.getAge());
        IO.println("Medlemsstatus: " + formatMembershipStatus(member.getStatus()));
        IO.println();
        IO.println("Arligt kontingent: " + fee + " kr.");
        printDivider();
    }

    private void showArrears() {
        LocalDate today = LocalDate.now();

        printHeader("RESTANCELISTE");
        IO.println("Kontigentår: " + today.getYear());
        IO.println("Dags dato: " + today);
        printDivider();

        List<Member> unpaidMembers = paymentManager.getMembersInArrears(club.getMembers(), today);

        if (unpaidMembers.isEmpty()) {
            printDivider();
            IO.println("Ingen medlemmer er i restance");
            printDivider();
            return;
        }
        for (Member member: unpaidMembers) {
            IO.println("Navn: " + member.getName());
            IO.println("Medlemsnummer: " + member.getMemberID());
            IO.println("Medlemsstatus: " + formatMembershipStatus(member.getStatus()));
            int fee = paymentManager.calculateFee(member.getAge(), member.getStatus());
            IO.println("Skyldigt kontigent: " + fee + " kr.");
            printDivider();
        }
        IO.println();
        IO.println("SAMLET OVERSIGT");
        IO.println();
        IO.println("Antal medlemmer i restance: " + unpaidMembers.size());

        int totalArrears = paymentManager.calculateTotal(unpaidMembers);

        IO.println("Samlet skyldig kontingent: " + totalArrears + " kr.");
        IO.println("========================================");

    }

    private void showExpectedIncome() {
        List<Member> members = club.getMembers();

        int result = paymentManager.calculateTotal(members);

        printHeader("FORVENTET KONTIGENTINDTÆGT");
        IO.println("Kontigentår: " + LocalDate.now().getYear());
        IO.println("Antal medlemmer: " + members.size());
        IO.println();
        printDivider();
        IO.println("Samlede forventet indtægt " + result + " kr.");
        printDivider();
    }

    public void TrænerMenu (){
        boolean inMenuTræner = true;
        while (inMenuTræner){
            showInMenuTræner ();
            int choice = readInt("Indtast valg ");
            switch (choice){
                case 1 -> Top5Menu();
                case 2 -> competionSearch();
                case 3 -> createCompetion();
                case 4 -> manageCompetitiveSwimmer();
                case 5 -> registerTrainingResult();
                case 6 -> registerCompetitionResult();
                case 7 -> showBestTrainingResults();
                case 0 -> inMenuTræner = false;
                default -> IO.println("Ugyldigt valg. Prøv igen");

            }
        }
    }

    private void showInMenuTræner() {
        printHeader("TRÆNER - RESULTATER");
        IO.println("1. Vis Top 5");
        IO.println("2. Søg efter Konkurrence");
        IO.println("3.  Opret ny Konkurrence");
        IO.println("4. Administrer konkurrencesvømmer");
        IO.println("5. Registrer træningsresultat");
        IO.println("6. Registrer konkurrenceresultat");
        IO.println("7. Vis svømmerens bedste tider");
        IO.println();
        IO.println("0. Tilbage til hovedmenuen");
        printDivider();
    }

    private void Top5Menu() {
            for (Discipline discipline : Discipline.values()) {
                printTop5(discipline, true);   // junior
                printTop5(discipline, false);  // senior
            }
        }

        private void printTop5(Discipline discipline, boolean junior) {
            List<Result> top5 = club.getTop5(discipline, junior);

            IO.println();
            if (junior) {
                IO.println(discipline + " / Junior");
            } else {
                IO.println(discipline + " / Senior");
            }

            if (top5.isEmpty()) {
                IO.println("Ingen resultater");
                return;
            }

            for (int i = 0; i < top5.size(); i++) {
                Result result = top5.get(i);
                IO.println((i + 1) + ". " + result.getMember().getName()
                        + " - " + result.getTime() + " sek."
                        + " (" + result.getDate() + ")");
            }
        }


    private void competionSearch(){
        if (club.getCompetitions().isEmpty()) {
            IO.println("Der er ingen registrerede konkurrencer.");
            return;
        }
        showCompetitions();

        int competitionID = readInt("Indtast konkurrencens ID: ");
        Competition competition = club.findCompetition(competitionID);

        if (competition == null) {
            IO.println("Konkurrencen findes ikke.");
            return;
        }
        printHeader("KONKURRENCERESULTATER");

        IO.println("Konkurrence: " + competition.getCompetitionName());
        IO.println("Sted: " + competition.getCompetitionPlace());
        IO.println("Dato: " + competition.getCompetitionDate());
        printDivider();

        boolean found = false;

        for (Result result : club.getResults()) {
            if (result.getCompetition() != null && result.getCompetition().getCompetitionID()
            == competitionID) {
                IO.println("Navn: " + result.getMember().getName());
                IO.println("Disciplin: " + result.getDiscipline());
                IO.println("Placering: " + result.getPlacering());
                IO.println("Svømmetid: " + result.getTime() + " sek.");
                printDivider();

                found = true;
            }
        }
        if (!found) {
            IO.println("Der er ingen registrerede resultater for konkurrencen.");
        }

    }

    private void createCompetion(){
        String name = IO.readln("Konkurrencens navn: ").trim();

        while (name.isBlank() || name.contains(",")) {
            IO.println("Ugyldigt navn. Prøv igen.");
            name = IO.readln("Konkurrencens navn: ").trim();
        }

        String place = IO.readln("Konkurrencens sted: ").trim();

        while (place.isBlank() || place.contains(",")) {
            IO.println("Ugyldigt sted. Prøv igen.");
            place = IO.readln("Konkurrencens sted: ").trim();
        }

        LocalDate date = readDate("Konkurrencedato (ÅÅÅÅ-MM-DD): ");

        Competition competition = club.createCompetition(name, place, date);

        if (!saveCompetitions()) {
            club.deleteCompetition(competition.getCompetitionID());
            return;
        }

        IO.println("Konkurrence oprettet: " + competition.getCompetitionName());
        IO.println("Konkurrencens ID: " + competition.getCompetitionID());
    }

    private void showCompetitions() {
        printHeader("KONKURRENCEOVERSIGT");

        if (club.getCompetitions().isEmpty()) {
            IO.println("Der er ingen registrerede konkurrencer.");
            return;
        }

        for (Competition competition : club.getCompetitions()) {
            printDivider();

            IO.println("ID: " + competition.getCompetitionID());
            IO.println("Navn: " + competition.getCompetitionName());
            IO.println("Sted: " + competition.getCompetitionPlace());
            IO.println("Dato: " + competition.getCompetitionDate());
        }

        printDivider();
    }

    private void manageCompetitiveSwimmer() {
        int id = readInt("Indtast medlemsnummer: ");
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Medlemmet findes ikke.");
            return;
        }
        if (member.getSwimmingLevel() != SwimmerType.KONKURRENCE) {
            IO.println("Medlemmet er ikke konkurrencesvømmer.");
            return;
        }
        printMemberDetails(member);

        IO.println("Træner: " + club.getTrainer(member));
        IO.println("Discipliner: " + member.getDisciplines());

        Discipline discipline = chooseDiscipline();

        if (!member.addDiscipline(discipline)) {
            IO.println("Disciplinen er allerede registreret eller ugyldig.");
            return;
        }
        if (!saveMembers()) {
            member.removeDiscipline(discipline);
            return;
        }
        IO.println("Desciplin tilføjet: " + discipline);
    }

    private Member findActiveCompetitiveSwimmer() {
        int id = readInt("Indtast medlemsnummer: ");
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Medlemmet findes ikke.");
            return null;
        }
        if (member.getSwimmingLevel() != SwimmerType.KONKURRENCE) {
            IO.println("Medlemmet er ikke konkurrencesvømmer.");
            return null;
        }
        if (member.getStatus() != MembershipStatus.ACTIVE) {
            IO.println("Medlemmet er ikke aktivt.");
            return null;
        }
        return member;
    }

    private void registerTrainingResult() {

        Member member = findActiveCompetitiveSwimmer();

        if (member == null) {
            return;
        }

        IO.println("Discipliner: " + member.getDisciplines());

        Discipline discipline = chooseDiscipline();

        if (!member.getDisciplines().contains(discipline)) {
            IO.println("Medlemmet er ikke registreret i denne disciplin.");
            return;
        }
        double time = readTime();
        LocalDate date = readDate("Træningsdate (ÅÅÅÅ-MM-DD)");

        try {
            Result result = club.createResult(member, discipline, null, 0, time, date);

            if (!saveResults()) {
                club.removeResult(result);
                return;
            }

            IO.println("Træningsresultatet registreret!");

        } catch (IllegalArgumentException e) {
            IO.println("Fejl: " + e.getMessage());
        }
    }

    private void registerCompetitionResult() {
        printHeader("REGISTRER KONKURRENCERESULTAT");

        if (club.getCompetitions().isEmpty()) {
            IO.println("Du skal oprette en konkurrence først.");
            return;
        }

        Member member = findActiveCompetitiveSwimmer();

        if (member == null) {
            return;
        }

        IO.println("Discipliner: " + member.getDisciplines());

        Discipline discipline = chooseDiscipline();

        if (!member.getDisciplines().contains(discipline)) {
            IO.println("Medlemmet er ikke registreret i denne disciplin.");
            return;
        }
        showCompetitions();

        int competitionID = readInt("Indtast konkurrencens ID: ");

        Competition competition = club.findCompetition(competitionID);

        if (competition == null) {
            IO.println("Konkurrencen findes ikke.");
            return;
        }
        int placering = readInt("Indtast placering: ");

        while (placering < 1) {
            IO.println("Placeringen skal være mindst 1.");
            placering = readInt("Indtast placering: ");
        }
        double time = readTime();

        try {
            Result result = club.createResult(member, discipline, competition,
                    placering, time, competition.getCompetitionDate());

            if (!saveResults()) {
                club.removeResult(result);
                return;
            }

            IO.println("Konkurrenceresultat registreret!");

        } catch (IllegalArgumentException e) {
            IO.println("Fejl: " + e.getMessage());
        }

    }

    private void showBestTrainingResults() {
        printHeader("SVØMMERENS BEDSTE TIDER");

        Member member = findActiveCompetitiveSwimmer();

        if (member == null) {
            return;
        }
        printMemberDetails(member);

        IO.println("Træner: " + club.getTrainer(member));
        printDivider();

        if (member.getDisciplines().isEmpty()) {
            IO.println("Medlemmet har ingen registrerede discipliner.");
            return;
        }
        for (Discipline discipline : member.getDisciplines()) {
            Result bestResult = club.getBestTrainingResult(member, discipline);

            IO.println("Disciplin: " + discipline);

            if (bestResult == null) {
                IO.println("Ingen træningsresultater registreret.");
            } else {
                IO.println("Bedste tid: " + bestResult.getTime() + " sek.");
                IO.println("Dato: " + bestResult.getDate());
            }
            printDivider();
        }
    }



    private void introMemberMenu() {
        boolean inIntroMemberMenu = true;
        while (inIntroMemberMenu) {
            showInIntroMemberMenu();

            int choiceIntro = readInt("Indtast valg: ");
            IO.println();

            switch (choiceIntro) {
                case 1 -> createMember();
                case 2 -> memberMenu();
                case 0 -> inIntroMemberMenu = false;
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    private void showInIntroMemberMenu() {
        printHeader("DELFINEN - MEDLEMSPORTAL");
        IO.println("1. Opret dig som medlem");
        IO.println("2. Login som medlem");
        IO.println();
        IO.println("0. Tilbage til hovedmenuen");
        printDivider();
    }


    private void memberMenu() {

        int id = readInt("Indtast medlemsnummer: ");
        Member member = club.findMember(id);

        if (member == null) {
            IO.println("Medlemsnummer kan ikke findes");
            return;
        }
        IO.println();
        IO.println("Velkommen til " + member.getName());
        IO.println();

        boolean inMenuMember = true;
        while (inMenuMember) {
            showInMenuMember();

            int choice = readInt("Indtast valg: ");
            IO.println();

            switch (choice) {
                case 1 -> showStatusForMember(member);
                case 2 -> changeMembershipStatus(member);
                case 0 -> inMenuMember = false;
                default -> IO.println("Ugyldigt valg. Prøv igen.");
            }

        }

    }


    private void showInMenuMember() {
        printHeader("MIN MEDLEMSPROFIL");
        IO.println("1. Se medlemsstatus");
        IO.println("2. Skift medlemsstatus");
        IO.println();
        IO.println("0. Gå tilbage");
        printDivider();

    }

    private void showStatusForMember(Member member) {
        IO.println("Nuværende status: " + formatMembershipStatus(member.getStatus()));
        IO.println();
    }

    private void changeMembershipStatus(Member member) {
        MembershipStatus newStatus = chooseMembershipStatus();

        if (member.getStatus() == newStatus) {
            IO.println("Du har allerede denne medlemsstatus.");
            IO.println();
            return;
        }
        MembershipStatus oldStatus = member.getStatus();
        member.setStatus(newStatus);

        if (!saveMembers()) {
            member.setStatus(oldStatus);
            return;
        }

        IO.println();
        IO.println("Din medlemsstatus er nu ændret til: " + formatMembershipStatus(member.getStatus()));
        IO.println();
    }

    //Metode som bliver brugt til at sætte medlemsstatus

    private MembershipStatus chooseMembershipStatus() {
        printHeader("VÆLG MEDLEMSSTATUS");
        IO.println("Vælg medlemsstatus");
        IO.println("1. Aktiv");
        IO.println("2. Passiv");
        IO.println();

        int statusChoice = readInt("Indtast valg: ");

        while (statusChoice != 1 && statusChoice != 2) {
            IO.println("Ugyldigt valg. Vælge 1 eller 2");
            statusChoice = readInt("Indtast valg: ");
        }
        MembershipStatus status;
        if (statusChoice == 1) {
            status = MembershipStatus.ACTIVE;
        } else {
            status = MembershipStatus.PASSIVE;
        }
        return status;
    }

    private SwimmerType chooseSwimmerType() {
        printHeader("VÆLG SVØMMETYPE");

        IO.println("1. Motionist");
        IO.println("2. Konkurrence");
        IO.println();

        int choice = readInt("Indtast valg: ");

        while (choice != 1 && choice != 2) {
            IO.println("Ugyldigt valg. Vælg 1 eller 2.");
            choice = readInt("Indtast valg: ");
        }
        if (choice == 1) {
            return SwimmerType.MOTIONIST;
        } else {
            return SwimmerType.KONKURRENCE;
        }
    }

    private Discipline chooseDiscipline() {

        IO.println("1. Butterfly");
        IO.println("2. Crawl");
        IO.println("3. Brystsvømning");
        IO.println("4. Rygsvømning");

        int choice = readInt("Indtast valg: ");

        while (choice < 1 || choice > 4) {
            IO.println("Ugyldigt valg. Prøv igen.");
            choice = readInt("Indtast valg: ");
        }

        return switch (choice) {
            case 1 -> Discipline.BUTTERFLY;
            case 2 -> Discipline.CRAWL;
            case 3 -> Discipline.BRYSTSVØMNING;
            case 4 -> Discipline.RYGSVØMNING;
            default -> throw new IllegalArgumentException("Ugyldig disciplin");
        };

    }

    //Metode til at lave streger for at gøre Menu mere overskuelig
    private void printHeader(String title) {
        IO.println();
        IO.println("========================================");
        IO.println("   " + title);
        IO.println("========================================");
        IO.println();
    }
    //metode til at lave en divider
    private void printDivider() {
        IO.println("----------------------------------------");
    }
    //metode til at vise medlems oplysninger
    private void printMemberDetails(Member member) {
        IO.println("Medlemsnummer: " + member.getMemberID());
        IO.println("Navn: " + member.getName());
        IO.println("Fødselsdato: " + member.getBirthDate());
        IO.println("Alder: " + member.getAge());
        IO.println("Aldersgruppe: " + (member.isJunior() ? "Junior" : "Senior"));
        IO.println("Svømmeniveau: " + formatSwimmingLevel(member.getSwimmingLevel()));
        IO.println("Medlemsstatus: " + formatMembershipStatus(member.getStatus()));
    }


    //Metode der erstater Integer.parseInt(IO.readln()) for at lave en mere generel at fange andet end tal
    private int readInt(String prompt) {

        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt));
            } catch (NumberFormatException e) {
                IO.println("Fejl: Du skal indtaste et tal!");
            }
        }
    }

    private double readTime() {
        while (true) {
            try {
                double time = Double.parseDouble(
                        IO.readln("Svømmetid i sekunder: ").replace(",","."));

                if (!Double.isFinite(time) || time <= 0) {
                    IO.println("Tiden skal være et positivt tal.");
                    continue;
                }
                return time;
            } catch (NumberFormatException e) {
                IO.println("Du skal indtaste en gyldig svømmetid.");
            }
        }
    }

    private String readName() {
        while (true) {
            String name = IO.readln("Navn: ").trim();

            if (name.isBlank()) {
                IO.println("Navnet må ikke være tomt.");
                continue;
            }
            if (name.contains(",")) {
                IO.println("Navnet kan ikke indeholde et komma.");
                continue;
            }
            return name;
        }
    }

    private LocalDate readBirthDate() {
        while (true) {
            try {
                String input = IO.readln("Fødselsdato (ÅÅÅÅ-MM-DD): ");
                LocalDate birthDate = LocalDate.parse(input.trim());

                if (birthDate.isAfter(LocalDate.now())) {
                    IO.println("Fødselsdagen må ikke ligge i fremtiden.");
                    continue;
                }
                int age = Period.between(birthDate, LocalDate.now()).getYears();

                if (age <= 0) {
                    IO.println("Medlemmet skal være mindt 1 år gammelt.");
                    continue;
                }
                return birthDate;
            } catch (DateTimeParseException e) {
                IO.println("Ugyldig dato. Brug formatet ÅÅÅÅ-MM-DD.");
            }
        }
    }
    private LocalDate readDate(String prompt) {
        while (true) {
            try {
                String input = IO.readln(prompt).trim();
                LocalDate date = LocalDate.parse(input);

                if (date.isAfter(LocalDate.now())) {
                    IO.println("Datoen må ikke ligge i fremtiden.");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                IO.println("Ugyldig dato. Brug formatet ÅÅÅÅ-MM-DD.");
            }
        }
    }

    // metode til at gemme members
    private boolean saveMembers() {
        try {
            fileHandler.saveMembers(club.getMembers());
            IO.println("Medlemmer gemt!");
            return true;
        } catch (IOException e) {
            IO.println("Fejl ved gemning: " + e.getMessage());
            return false;
        }
    }
    private boolean savePayments() {
        try {
            paymentFileHandler.savePayments(paymentManager.getPayments());
            IO.println("Betaling gemt!");
            return true;
        } catch (IOException e) {
            IO.println("Fejl ved gemning: " + e.getMessage());
            return false;
        }
    }

    private boolean saveCompetitions() {
        try {
            competitionFileHandler.saveCompetitions(club.getCompetitions());

            IO.println("Konkurrence gemt!");
            return true;
        } catch (IOException e) {
            IO.println("Fejl ved gemning af konkurrencer: " + e.getMessage());
            return false;
        }
    }

    private boolean saveResults() {
            try {
                resultLoader.saveResults("data/results.csv", club.getResults());

                IO.println("Resultater gemt!");
                return true;

            } catch (IOException e) {
                IO.println("Fejl ved gemning af resultater: " + e.getMessage());
                return false;
            }
        }


    private boolean reserveNextMemberID() {
        try {
            memberIdFileHandler.saveNextMemberID(club.getNextMemberID() + 1);
            return true;
        } catch (IOException e) {
            IO.println("Fejl ved gemning af medlemsnummer: " + e.getMessage());
            return false;
        }
    }
    //Metode til at oversætte enum med active og passiv til dansk
    private String formatMembershipStatus(MembershipStatus status) {
        if (status == MembershipStatus.ACTIVE) {
            return "Aktiv";
        } else {
            return "Passiv";
        }
    }
    private String formatSwimmingLevel(SwimmerType swimmingLevel) {
        return switch (swimmingLevel) {
            case MOTIONIST -> "Motionist";
            case KONKURRENCE -> "Konkurrence";
        };
    }
}
