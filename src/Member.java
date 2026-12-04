import java.time.LocalDate;
import java.time.Period;

public class Member {
  private String name;
  private int age;
  private LocalDate birthDate;
  private int memberID;
  private String swimmingLevel;
  private MembershipStatus status;
  private LocalDate creationDate;


  public Member(String name, int age, LocalDate birthDate, int memberID, String swimmingLevel, MembershipStatus status, LocalDate creationDate){
      this.name = name;
      this.age = age;
      this.birthDate = birthDate;
      this.memberID = memberID;
      this.swimmingLevel = swimmingLevel;
      this.status = status;
      this.creationDate = creationDate;

  }

    public String getName() {
        return name;
    }

    public int getAge() {
        return getCurrentAge();
    }

    public int getCurrentAge() {
      if (birthDate == null) {
          return age;
      }
      return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public LocalDate getBirthDate() {
      return birthDate;

    }

    public int getMemberID() {
        return memberID;
    }

    public String getSwimmingLevel() {
        return swimmingLevel;
    }

    public MembershipStatus getStatus() {
      return status;
    }

    public void setStatus(MembershipStatus status) {
      this.status = status;
    }

    public LocalDate getCreationDate() {
      return creationDate;
    }

}
