package app;

import domain.*;
import persistence.*;
import ui.ConsoleUI;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Club club = new Club();

        MemberCsvMapper mapper = new MemberCsvMapper();

        MemberCsvFileHandler fileHandler = new MemberCsvFileHandler
                (Path.of("data", "members.csv"), mapper);


        CompetitionCsvMapper competitionMapper = new CompetitionCsvMapper();

        CompetitionCsvFileHandler competitionFileHandler = new CompetitionCsvFileHandler(
                Path.of("data", "competitions.csv"), competitionMapper);
        ResultLoader resultLoader = new ResultLoader();

        //Indlæs medlemmer
        try {
            for (Member member : fileHandler.loadMembers()) {
                club.addLoadedMember(member);
            }
        } catch (IOException | RuntimeException e) {
            IO.println("Fejl ved indlæsning : " + e.getMessage());
            return;
        }

        //Indlæs konkurrencer
        try {
            List<Competition> loadedCompetitions = competitionFileHandler.loadCompetitions();
            for (Competition competition : loadedCompetitions) {
                club.addLoadedCompetition(competition);
            }
        } catch (IOException | RuntimeException e) {
            IO.println("Fejl ved indlæsning af konkurrencer: " + e.getMessage());
            return;
        }
        try {
            List<Result> loadedResults = resultLoader.loadResults(
                    "data/results.csv", club.getMembers(),
                    club.getCompetitions());

            for (Result result : loadedResults) {
                club.addLoadedResult(result);
            }
        } catch (IOException | RuntimeException e) {
            IO.println("Fejl ved indlæsning af resultater: " + e.getMessage());
            return;
        }

        // Start programmet
        PaymentManager paymentManager = new PaymentManager();
        PaymentCsvMapper paymentMapper = new PaymentCsvMapper();
        PaymentCsvFileHandler paymentFileHandler =
                new PaymentCsvFileHandler(Path.of("data", "payments.csv"), paymentMapper);

        try {
            for (Payment payment : paymentFileHandler.loadPayments()) {
                paymentManager.addLoadedPayment(payment);
            }
        } catch (IOException | RuntimeException e) {
            IO.println("Fejl ved indlæsning : " + e.getMessage());
            return;
        }
        MemberIdFileHandler memberIdFileHandler = new MemberIdFileHandler(
                Path.of("data", "nextMemberID.txt"));

        try {
            club.setNextMemberID(memberIdFileHandler.loadNextMemberID());
            for (Payment payment : paymentManager.getPayments()) {
                club.setNextMemberID(payment.getMemberId() + 1);
            }
            memberIdFileHandler.saveNextMemberID(club.getNextMemberID());

        } catch (IOException | RuntimeException e) {
            IO.println("Fejl ved indlæsning af medlemsnummer: "
                    + e.getMessage());
            return;
        }

        ConsoleUI ui = new ConsoleUI(club, fileHandler, paymentManager, paymentFileHandler, memberIdFileHandler,
                competitionFileHandler, resultLoader);
        ui.run();
        // metode der gemmer members når man lukker programmet, kan godt gemmes som en sikkerhed
        // men er implementeret i console
        try {
            fileHandler.saveMembers(club.getMembers());
            IO.println("Medlemmer gemt!");
        } catch (IOException e) {
            IO.println("Fejl ved gemning: " + e.getMessage());
        }

        try {
            competitionFileHandler.saveCompetitions(club.getCompetitions());
            IO.println("Konkurrencer gemt!");
        } catch (IOException e) {
            IO.println("Fejl ved gemning af konkurrencer: " + e.getMessage());
        }

        try {
            resultLoader.saveResults("data/results.csv", club.getResults());
            IO.println("Resultater gemt!");
        } catch (IOException e) {
            IO.println("Fejl ved gemning af resultater: " + e.getMessage());
        }
    }
}