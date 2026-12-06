package persistence;

import domain.Competition;
import domain.Discipline;
import domain.Member;
import domain.Result;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

public class ResultLoader {
    public List<Result> loadResults(String filename, List<Member> members, List<Competition> competitions) throws IOException {
        List<Result> results = new ArrayList<>();
        Path path = Path.of(filename);

        if (!Files.exists(path)) {
            return results;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] fields = line.split(",");
                int memberID = Integer.parseInt(fields[0]);
                int competitionID = Integer.parseInt(fields[1]);
                Discipline discipline = Discipline.valueOf(fields[2].trim().toUpperCase());
                int competitionPlacering = Integer.parseInt(fields[3]);
                double time = Double.parseDouble(fields[4]);
                LocalDate date = LocalDate.parse(fields[5]);

                Member member = findMember(members, memberID);
                Competition competition = findCompetition(competitions, competitionID);

                if (member != null && (competitionID == 0 || competition != null)) {
                    results.add(new Result(member, discipline, competition, competitionPlacering, time, date));
                } else {
                    throw new IOException("Ugyldigt medlem eller konkurrence: " + line);
                }
            }
        }
        return results;
    }

    public void saveResults(String filename, List<Result> results) throws IOException {
        Path path = Path.of(filename);
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Result result : results) {
                int competitionID = 0;

                if (result.getCompetition() != null) {
                    competitionID = result.getCompetition().getCompetitionID();
                }

                String line = result.getMember().getMemberID() + ","
                        + competitionID + ","
                        + result.getDiscipline().name() + ","
                        + result.getPlacering() + ","
                        + result.getTime() + ","
                        + result.getDate();
                writer.write(line);
                writer.newLine();
            }
        }
    }

    private Member findMember(List<Member> members, int id) {
        for (Member member : members) {
            if (member.getMemberID() == id) return member;
        }
        return null;
    }

    private Competition findCompetition(List<Competition> competitions, int id) {
        for (Competition competition : competitions) {
            if (competition.getCompetitionID() == id) return competition;
        }
        return null;
    }
}