import domain.*;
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
        beachSwim = club.createCompetition("Beach Swim", "København",
                LocalDate.now());
    }

    @Test
    void sorteresEfterTid() {
        Member malthe = club.createMember("Malthe", LocalDate.of(2001,5,15) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris", LocalDate.of(2002,4,11) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member peder = club.createMember("Peder", LocalDate.of(2000,5,17) , SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);

        malthe.addDiscipline(Discipline.CRAWL);
        chris.addDiscipline(Discipline.CRAWL);
        peder.addDiscipline(Discipline.CRAWL);


        club.createResult(chris, Discipline.CRAWL, null, 0,
                56.0, LocalDate.now());
        club.createResult(malthe, Discipline.CRAWL, null, 0,
                52.0, LocalDate.now());
        club.createResult(peder, Discipline.CRAWL, null, 0,
                54.0, LocalDate.now());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, false);

        assertEquals(3, top5.size());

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

        malthe.addDiscipline(Discipline.CRAWL);
        chris.addDiscipline(Discipline.CRAWL);
        peder.addDiscipline(Discipline.CRAWL);
        mikkel.addDiscipline(Discipline.CRAWL);
        bjorn.addDiscipline(Discipline.CRAWL);
        arne.addDiscipline(Discipline.CRAWL);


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
                35.0, beachSwim.getCompetitionDate());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, false);

        assertEquals(5, top5.size());

        assertEquals("Peder", top5.get(0).getMember().getName());
        assertEquals("Malthe", top5.get(1).getMember().getName());
        assertEquals("Chris", top5.get(2).getMember().getName());
        assertEquals("Arne", top5.get(3).getMember().getName());
        assertEquals("Mikkel", top5.get(4).getMember().getName());
    }

    @Test
    void juniorSeniorCheck (){
        Member malthe = club.createMember("Malthe",
                LocalDate.now().minusYears(17),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris",
                LocalDate.now().minusYears(18),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);

        malthe.addDiscipline(Discipline.CRAWL);
        chris.addDiscipline(Discipline.CRAWL);

        club.createResult(chris, Discipline.CRAWL, beachSwim, 1,
                34.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1,
                32.0, beachSwim.getCompetitionDate());


        List<Result> top5junior = club.getTop5(Discipline.CRAWL, true);
        List<Result> top5senior = club.getTop5(Discipline.CRAWL, false);

        assertEquals(1, top5junior.size());
        assertEquals(1, top5senior.size());

        assertEquals("Chris", top5senior.get(0).getMember().getName());
        assertEquals("Malthe", top5junior.get(0).getMember().getName());


    }

    @Test
    void forskelPåDisiplinerne (){
        Member malthe = club.createMember("Malthe",
                LocalDate.now().minusYears(15),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris",
                LocalDate.now().minusYears(14),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);

        malthe.addDiscipline(Discipline.BRYSTSVØMNING);
        chris.addDiscipline(Discipline.CRAWL);

        club.createResult(chris, Discipline.CRAWL, beachSwim, 1,
                24.0, beachSwim.getCompetitionDate());
        club.createResult(malthe, Discipline.BRYSTSVØMNING, beachSwim, 1,
                34.0, beachSwim.getCompetitionDate());

        List<Result> top5 = club.getTop5(Discipline.CRAWL, true);

        assertEquals(1, top5.size());
        assertEquals("Chris", top5.get(0).getMember().getName());
    }
    @Test
    void testTop5WithoutDuplicateMembers() {
        //arrange
        Member malthe = club.createMember("Malthe",
                LocalDate.now().minusYears(15),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);
        Member chris = club.createMember("Chris",
                LocalDate.now().minusYears(14),
                SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE);

        malthe.addDiscipline(Discipline.CRAWL);
        chris.addDiscipline(Discipline.CRAWL);

        club.createResult(malthe, Discipline.CRAWL, null, 0,
                54.0, LocalDate.now());
        club.createResult(malthe, Discipline.CRAWL, beachSwim, 1,
                52.0, beachSwim.getCompetitionDate());
        club.createResult(chris, Discipline.CRAWL, null, 0,
                53.0, LocalDate.now());

        //act
        List<Result> top5 = club.getTop5(Discipline.CRAWL, true);

        //assert
        assertEquals(2, top5.size());
        assertEquals("Malthe", top5.get(0).getMember().getName());
        assertEquals(52.0, top5.get(0).getTime(), 0.001);
        assertEquals("Chris", top5.get(1).getMember().getName());
        assertEquals(53.0, top5.get(1).getTime(), 0.001);

    }









}