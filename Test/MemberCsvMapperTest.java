import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MemberCsvMapperTest {

    @Test
    void testToCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        Member member = new Member("Mikkel", 25, 100, "beginner", MembershipStatus.ACTIVE, true, LocalDate.now());

        // act
        String result = mapper.toCsv(member);

        // assert
        assertEquals("Mikkel,25,100,beginner,ACTIVE,true", result);
    }

    @Test
    void testFromCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        String csvLine = "Mikkel,25,100,beginner,ACTIVE,true";

        // act
        Member member = mapper.fromCsv(csvLine);

        // assert
        assertEquals("Mikkel", member.getName());
        assertEquals(25, member.getAge());
        assertEquals(100, member.getMemberID());
        assertEquals("beginner", member.getSwimmingLevel());
        assertEquals(MembershipStatus.ACTIVE, member.getStatus());
    }
}