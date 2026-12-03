import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ClubTest {
    private Club club;
    private Competition beachSwim;



    @BeforeEach
    void setup(){
        club = new Club();
        beachSwim = new Competition("Beach Swim", "København", LocalDate.of(2026, 07, 10),1, 1);
    }

    @Test
    void sorteresEfterPlacering() {
        Member malthe = club.createMember("Malthe", 25, "Konkurrence", MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris", 25, "Konkurrence", MembershipStatus.ACTIVE);
        Member peder = club.createMember("Peder", 25, "Konkurrence", MembershipStatus.ACTIVE);


        club.createResult(chris, Discipline.CRAWL, beachSwim, 3);
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1);
        club.createResult(peder, Discipline.CRAWL, beachSwim, 2);

        List<Result> top5 = club.getTop5(Discipline.CRAWL, false);

        assertEquals("Malthe", top5.get(0).getMember().getName());
        assertEquals("Peder", top5.get(1).getMember().getName());
        assertEquals("Chris", top5.get(2).getMember().getName());
    }





}