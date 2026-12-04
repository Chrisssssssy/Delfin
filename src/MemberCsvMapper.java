import java.time.LocalDate;

public class MemberCsvMapper {
  private final String delimiter = ",";

  public Member fromCsv(String line) {
      String[] fields = line.split(delimiter, -1);
      String name = fields[0];
      int age = Integer.parseInt(fields[1]);
      int memberID = Integer.parseInt(fields[2]);
      String swimmingLevel = fields[3];
      MembershipStatus status = MembershipStatus.valueOf(fields[4]);
      LocalDate creationDate = LocalDate.parse(fields[5]);

      LocalDate birthDate = null;

      if (fields.length > 6 && !fields[6].isBlank()) {
          birthDate = LocalDate.parse(fields[6]);
      }

      return new Member(name, age, birthDate, memberID, swimmingLevel, status, creationDate);

  }

  public String toCsv(Member member) {
      String birthDateStr = member.getBirthDate() != null ? member.getBirthDate().toString() : "";
      return member.getName() + delimiter + member.getAge() +
     delimiter + member.getMemberID() + delimiter  + member.getSwimmingLevel() + delimiter + member.getStatus().name()
               + delimiter + member.getCreationDate() + delimiter + birthDateStr;
  }
}
