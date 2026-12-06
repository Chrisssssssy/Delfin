import domain.Member;
import domain.MembershipStatus;
import domain.SwimmerType;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import persistence.MemberCsvFileHandler;
import persistence.MemberCsvMapper;
import domain.Discipline;

import static org.junit.jupiter.api.Assertions.*;

public class testSaveAndLoadMembers {

    @Test
    void testSaveAndLoadMembers(@TempDir Path tempDir) throws Exception {
        // arrange
        Path file = tempDir.resolve("members.csv");
        MemberCsvMapper mapper = new MemberCsvMapper();
        MemberCsvFileHandler handler = new MemberCsvFileHandler(file, mapper);

        Member member = new Member("Mikkel", LocalDate.of(2001,5,15),
                100, SwimmerType.KONKURRENCE, MembershipStatus.ACTIVE, LocalDate.now());

        member.addDiscipline(Discipline.CRAWL);
        member.addDiscipline(Discipline.BUTTERFLY);

        List<Member> membersToSave = List.of(member);

        // act
        handler.saveMembers(membersToSave);
        List<Member> loadedMembers = handler.loadMembers();

        // assert
        assertEquals(1, loadedMembers.size());
        Member loaded = loadedMembers.get(0);
        assertEquals("Mikkel", loaded.getName());
        assertEquals(LocalDate.of(2001,5,15), loaded.getBirthDate());
        assertEquals(100, loaded.getMemberID());
        assertEquals(List.of(Discipline.CRAWL, Discipline.BUTTERFLY),
                loaded.getDisciplines());
    }
}
