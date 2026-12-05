import java.time.LocalDate;

public class CompetitionCsvMapper {
    private final String delimiter = ",";

    public Competition formCsv(String line) {
        String[] fields = line.split(delimiter, -1);
        String name = fields[0];
        String place = fields[1];
        LocalDate date = LocalDate.parse(fields[2]);
        int id = Integer.parseInt(fields[3]);
        int placering = Integer.parseInt(fields[4]);

        return new Competition(name, place, date, id, placering);
    }

    public String toCsv(Competition competition) {
        return competition.getCompetitionName() + delimiter + competition.getCompetitionPlace() + delimiter + competition.getCompetitionDate()
                + delimiter + competition.getCompetitionID() + delimiter + competition.getCompetitionPlacering();
    }
}
