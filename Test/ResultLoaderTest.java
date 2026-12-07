import domain.Competition;
import domain.Discipline;
import domain.Member;
import domain.MembershipStatus;
import domain.Result;
import domain.SwimmerType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import persistence.ResultLoader;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ResultLoaderTest {

    @Test
    void testSaveAndLoadResults(@TempDir Path tempDir) throws Exception {
        // arrange
        Path file = tempDir.resolve("results.csv");
        String filename = file.toString();

        ResultLoader loader = new ResultLoader();

        Member member = new Member(
                "Mikkel",
                LocalDate.of(2001, 5, 15),
                100,
                SwimmerType.KONKURRENCE,
                MembershipStatus.ACTIVE,
                LocalDate.now()
        );

        Competition competition = new Competition(
                "OdenseOpen",
                "Odense",
                LocalDate.of(2023, 8, 15),
                1
        );

        Result result = new Result(
                member,
                Discipline.CRAWL,
                competition,
                2,                  // placering
                58.45,              // tid
                LocalDate.of(2023, 8, 15)
        );

        List<Member> members = List.of(member);
        List<Competition> competitions = List.of(competition);
        List<Result> resultsToSave = List.of(result);

        // act
        loader.saveResults(filename, resultsToSave);
        List<Result> loadedResults = loader.loadResults(filename, members, competitions);

        // assert
        assertEquals(1, loadedResults.size());

        Result loaded = loadedResults.get(0);
        assertEquals(member.getMemberID(), loaded.getMember().getMemberID());
        assertEquals(Discipline.CRAWL, loaded.getDiscipline());
        assertEquals(competition.getCompetitionID(), loaded.getCompetition().getCompetitionID());
        assertEquals(2, loaded.getPlacering());
        assertEquals(58.45, loaded.getTime(), 0.001);
        assertEquals(LocalDate.of(2023, 8, 15), loaded.getDate());
    }
}
