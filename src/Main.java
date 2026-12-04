void main() {
    Club club = new Club();

    MemberCsvMapper memberMapper = new MemberCsvMapper();
    CompetitionCsvMapper competitionMapper = new CompetitionCsvMapper();

    MemberCsvFileHandler memberFileHandler = new MemberCsvFileHandler(
            Path.of("data", "members.csv"), memberMapper);
    CompetitionCsvFileHandler competitionFileHandler = new CompetitionCsvFileHandler(
            Path.of("data", "competitions.csv"), competitionMapper);

    ResultLoader resultLoader = new ResultLoader();

    // Indlæs medlemmer
    try {
        List<Member> loadedMembers = memberFileHandler.loadMembers();
        for (Member member : loadedMembers) {
            club.addLoadedMember(member);
        }
    } catch (IOException | RuntimeException e) {
        IO.println("Fejl ved indlæsning af medlemmer: " + e.getMessage());
    }

    // Indlæs konkurrencer
    try {
        List<Competition> loadedCompetitions = competitionFileHandler.loadCompetitions();
        for (Competition competition : loadedCompetitions) {
            club.addLoadedCompetition(competition);
        }
    } catch (IOException | RuntimeException e) {
        IO.println("Fejl ved indlæsning af konkurrencer: " + e.getMessage());
    }

    // Indlæs resultater (efter members + competitions)
    try {
        List<Result> loadedResults = resultLoader.loadResults(
                "data/results.csv",
                club.getMembers(),
                club.getCompetitions()
        );
        for (Result result : loadedResults) {
            club.addLoadedResult(result);
        }
    } catch (IOException | RuntimeException e) {
        IO.println("Fejl ved indlæsning af resultater: " + e.getMessage());
    }

    // Start programmet
    ConsoleUI ui = new ConsoleUI(club);
    ui.run();

    // Gem alt
    try {
        memberFileHandler.saveMembers(club.getMembers());
        IO.println("Medlemmer gemt!");
    } catch (IOException e) {
        IO.println("Fejl ved gemning af medlemmer: " + e.getMessage());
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