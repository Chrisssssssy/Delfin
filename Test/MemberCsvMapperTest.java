import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class MemberCsvMapperTest {

    @Test
    void testToCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        Member member = new Member("Mikkel", LocalDate.of(2001,5,15),
                100, "beginner", MembershipStatus.ACTIVE, LocalDate.now());

        // act
        String result = mapper.toCsv(member);

        // assert
        assertEquals("Mikkel,2001-05-15,100,beginner,ACTIVE,true", result);
    }

    @Test
    void testFromCsv() {
        // arrange
        MemberCsvMapper mapper = new MemberCsvMapper();
        String csvLine = "Mikkel,2001-05-15,100,beginner,ACTIVE,true";

        // act
        Member member = mapper.fromCsv(csvLine);

        // assert
        assertEquals("Mikkel", member.getName());
        assertEquals(LocalDate.of(2001,5,15), member.getAge());
        assertEquals(100, member.getMemberID());
        assertEquals("beginner", member.getSwimmingLevel());
        assertEquals(MembershipStatus.ACTIVE, member.getStatus());
    }
}