import java.time.LocalDate;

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

      return new Member(name, birthDate, memberID, swimmingLevel, status, creationDate);

  }

  public String toCsv(Member member) {
      return member.getName() + delimiter + member.getBirthDate() +
     delimiter + member.getMemberID() + delimiter  + member.getSwimmingLevel().name() + delimiter +
              member.getStatus().name() + delimiter + member.getCreationDate();
  }
}
