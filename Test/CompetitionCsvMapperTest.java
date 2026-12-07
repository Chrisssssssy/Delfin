import domain.Competition;
import org.junit.jupiter.api.Test;
import persistence.CompetitionCsvMapper;


import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;


public class CompetitionCsvMapperTest {

    @Test
    void testToCsv() {
        //arrange
        CompetitionCsvMapper mapper = new CompetitionCsvMapper();
        Competition competition = new Competition(
                "OdenseOpen",
                "Odense",
                LocalDate.of(2023, 8, 15),
                1

        );
        //act
        String result = mapper.toCsv(competition);

        //assert
        assertEquals("OdenseOpen,Odense,2023-08-15,1", result);

    }
    @Test
    void testFromCsv() {
        //arrange
        CompetitionCsvMapper mapper = new CompetitionCsvMapper();
        String csvLine = "OdenseOpen,Odense,2023-08-15,1";

        //act
        Competition competition = mapper.fromCsv(csvLine);
        //assert
        assertEquals("OdenseOpen", competition.getCompetitionName());
        assertEquals("Odense", competition.getCompetitionPlace());
        assertEquals(LocalDate.of(2023, 8, 15), competition.getCompetitionDate());
        assertEquals(1, competition.getCompetitionID());
    }


}

