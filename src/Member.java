import java.time.LocalDate;
import java.time.Period;

public class Member {
  private String name;
  private LocalDate birthDate;
  private int memberID;
  private SwimmerType swimmingLevel;
  private MembershipStatus status;
  private LocalDate creationDate;


  public Member(String name, LocalDate birthDate, int memberID, SwimmerType swimmingLevel, MembershipStatus status, LocalDate creationDate){
      this.name = name;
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
        return Period.between(birthDate, LocalDate.now()).getYears();
    }
    public boolean isJunior() {
      return getAge() < 18;
    }


    public LocalDate getBirthDate() {
      return birthDate;

    }

    public int getMemberID() {
        return memberID;
    }

    public SwimmerType getSwimmingLevel() {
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
