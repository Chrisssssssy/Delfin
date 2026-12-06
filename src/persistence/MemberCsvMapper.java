package persistence;

import domain.Discipline;
import domain.Member;
import domain.MembershipStatus;
import domain.SwimmerType;

import java.time.LocalDate;
import java.util.StringJoiner;

public class MemberCsvMapper {
  private final String delimiter = ",";

  public Member fromCsv(String line) {
      String[] fields = line.split(delimiter, -1);

      String name = fields[0];
      LocalDate birthDate = LocalDate.parse(fields[1]);
      int memberID = Integer.parseInt(fields[2]);
      SwimmerType swimmingLevel = SwimmerType.valueOf(fields[3]);
      MembershipStatus status = MembershipStatus.valueOf(fields[4]);
      LocalDate creationDate = LocalDate.parse(fields[5]);

      Member member = new Member(name, birthDate, memberID, swimmingLevel, status, creationDate);

      if (fields.length > 6 && !fields[6].isBlank()) {
          String[] disciplines = fields[6].split(";");

          for (String discipline : disciplines) {
              member.addDiscipline(Discipline.valueOf(discipline));
          }
      }
      return member;
  }

  public String toCsv(Member member) {
      StringJoiner joiner = new StringJoiner(";");

      for (Discipline discipline : member.getDisciplines()) {
          joiner.add(discipline.name());
      }

      return member.getName() + delimiter + member.getBirthDate() +
     delimiter + member.getMemberID() + delimiter  + member.getSwimmingLevel().name() + delimiter +
              member.getStatus().name() + delimiter + member.getCreationDate() + delimiter +
              joiner.toString();
  }
}
