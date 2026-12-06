import domain.Member;
import domain.MembershipStatus;
import domain.SwimmerType;
import org.junit.jupiter.api.Test;
import persistence.MemberCsvMapper;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MemberCsvMapperTest {

    @Test
    void testToCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        Member member = new Member("Mikkel", LocalDate.of(2001,5,15),
                100, SwimmerType.MOTIONIST, MembershipStatus.ACTIVE,
                LocalDate.of(2026, 12, 1));

        // act
        String result = mapper.toCsv(member);

        // assert
        assertEquals("Mikkel,2001-05-15,100,MOTIONIST,ACTIVE,2026-12-01,", result);
    }

    @Test
    void testFromCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        String csvLine = "Mikkel,2001-05-15,100,MOTIONIST,ACTIVE,2026-12-01";

        // act
        Member member = mapper.fromCsv(csvLine);

        // assert
        assertEquals("Mikkel", member.getName());
        assertEquals(LocalDate.of(2001,5,15), member.getBirthDate());
        assertEquals(100, member.getMemberID());
        assertEquals(SwimmerType.MOTIONIST, member.getSwimmingLevel());
        assertEquals(MembershipStatus.ACTIVE, member.getStatus());

        assertTrue(member.getDisciplines().isEmpty());
    }
}