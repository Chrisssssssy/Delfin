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
        beachSwim = new Competition("Beach Swim", "København", LocalDate.of(2026, 07, 10),1);
    }

    @Test
    void sorteresEfterPlacering() {
        Member malthe = club.createMember("Malthe", LocalDate.of(2001,5,15) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris", LocalDate.of(2002,4,11) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member peder = club.createMember("Peder", LocalDate.of(2000,5,17) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);




        club.createResult(chris, Discipline.CRAWL, beachSwim, 3,
                56.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1,
                52.0, beachSwim.getCompetitionDate());
        club.createResult(peder, Discipline.CRAWL, beachSwim, 2,
                54.0, beachSwim.getCompetitionDate());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, false);

        assertEquals("Malthe", top5.get(0).getMember().getName());
        assertEquals("Peder", top5.get(1).getMember().getName());
        assertEquals("Chris", top5.get(2).getMember().getName());
    }

    @Test
    void ingenDataCompetion () {
        List<Result> top5 = club.getTop5(Discipline.CRAWL, true);

        assertTrue(top5.isEmpty());
    }


    @Test
    void atMostFive (){
        Member malthe = club.createMember("Malthe", LocalDate.of(2001,5,15) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris", LocalDate.of(2002,4,11) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member peder = club.createMember("Peder", LocalDate.of(2000,5,17) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member mikkel = club.createMember("Mikkel", LocalDate.of(2001,5,15) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member bjorn = club.createMember("Bjorn", LocalDate.of(2002,4,11) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member arne = club.createMember("Arne", LocalDate.of(2000,5,17) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);




        club.createResult(chris, Discipline.CRAWL, beachSwim, 3,
                34.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1,
                33.0, beachSwim.getCompetitionDate());
        club.createResult(peder, Discipline.CRAWL, beachSwim, 2,
                32.0, beachSwim.getCompetitionDate());
        club.createResult(mikkel, Discipline.CRAWL, beachSwim, 6,
                44.0, beachSwim.getCompetitionDate());
        club.createResult(bjorn, Discipline.CRAWL, beachSwim, 4,
                54.0, beachSwim.getCompetitionDate());
        club.createResult(arne, Discipline.CRAWL, beachSwim, 5,
                34.0, beachSwim.getCompetitionDate());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, false);

        assertEquals("Malthe", top5.get(0).getMember().getName());
        assertEquals("Peder", top5.get(1).getMember().getName());
        assertEquals("Chris", top5.get(2).getMember().getName());
        assertEquals("Bjorn", top5.get(3).getMember().getName());
        assertEquals("Arne", top5.get(4).getMember().getName());
    }

    @Test
    void juniorSeniorCheck (){
        Member malthe = club.createMember("Malthe", LocalDate.of(2009,12,5) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE); //edge cases (har lige fyldt 17)
        Member chris = club.createMember("Chris", LocalDate.of(2008,12,5) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);// har lige fyldt 18

        club.createResult(chris, Discipline.CRAWL, beachSwim, 1,
                34.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1,
                32.0, beachSwim.getCompetitionDate());


        List<Result> top5junior= club.getTop5(Discipline.CRAWL,true);
        List<Result> top5senior = club.getTop5(Discipline.CRAWL, false);

        assertEquals(top5junior.size(),1);
        assertEquals(top5senior.size(),1);

        assertEquals("Chris", top5senior.get(0).getMember().getName());
        assertEquals("Malthe", top5junior.get(0).getMember().getName());


    }

    @Test
    void forskelPåDisiplinerne (){
        Member malthe = club.createMember("Malthe", LocalDate.of(2011,5,15) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris", LocalDate.of(2012,4,11) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);

        club.createResult(chris, Discipline.CRAWL, beachSwim, 1,
                24.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.BRYSTSVØMNING, beachSwim, 1,
                34.0, beachSwim.getCompetitionDate());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, true);

        assertEquals(top5.size(),1);
        assertEquals("Chris", top5.get(0).getMember().getName());
    }









}