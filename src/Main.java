void main() {
//Member member = new Member("Peter", 24,9986,"rygsvømning", "Nybegynder");
//
//IO.println(member);


    Club club = new Club();

    MemberCsvMapper mapper = new MemberCsvMapper();

    MemberCsvFileHandler fileHandler = new MemberCsvFileHandler
            (Path.of("data", "members.csv"), mapper);

    //Indlæs medlemmer
    try {
        for (Member member : fileHandler.loadMembers()) {
            club.addLoadedMember(member);
        }
    } catch (IOException | RuntimeException e) {
        IO.println("Fejl ved indlæsning : " + e.getMessage());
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
            memberIdFileHandler.saveNextMemberID(club.getNextMemberID());
        }

    } catch (IOException | RuntimeException e) {
        IO.println("Fejl ved indlæsning af medlemsnummer: "
                + e.getMessage());
        return;
    }

    ConsoleUI ui = new ConsoleUI(club, fileHandler, paymentManager, paymentFileHandler, memberIdFileHandler);
    ui.run();

    // metode der gemmer members når man lukker programmet, kan godt gemmes som en sikkerhed
    // men er implementeret i console
    try {
        fileHandler.saveMembers(club.getMembers());
        IO.println("Medlemmer gemt!");
    } catch (IOException e) {
        IO.println("Fejl ved gemning: " + e.getMessage());
    }
}