import domain.Competition;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import persistence.CompetitionCsvFileHandler;
import persistence.CompetitionCsvMapper;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

public class testSaveAndLoadCompetitions {

    @Test
    void testSaveAndLoadCompetitions(@TempDir Path tempDir) throws Exception {
        // arrange
        Path file = tempDir.resolve("competitions.csv");
        CompetitionCsvMapper mapper = new CompetitionCsvMapper();
        CompetitionCsvFileHandler handler = new CompetitionCsvFileHandler(file, mapper);

        Competition competition = new Competition(
                "OdenseOpen",
                "Odense",
                LocalDate.of(2023, 8, 15),
                1
        );

        List<Competition> competitionsToSave = List.of(competition);

        // act
        handler.saveCompetitions(competitionsToSave);
        List<Competition> loadedCompetitions = handler.loadCompetitions();

        // assert
        assertEquals(1, loadedCompetitions.size());

        Competition loaded = loadedCompetitions.get(0);
        assertEquals("OdenseOpen", loaded.getCompetitionName());
        assertEquals("Odense", loaded.getCompetitionPlace());
        assertEquals(LocalDate.of(2023, 8, 15), loaded.getCompetitionDate());
        assertEquals(1, loaded.getCompetitionID());
    }
}