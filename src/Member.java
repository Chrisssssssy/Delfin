import java.time.LocalDate;

public class Member {
  private String name;
  private int age;
  private int memberID;
  private String swimmingLevel;
  private MembershipStatus status;
  private LocalDate creationDate;


  public Member(String name, int age, int memberID, String swimmingLevel, MembershipStatus status, LocalDate creationDate){
      this.name = name;
      this.age = age;
      this.memberID = memberID;
      this.swimmingLevel = swimmingLevel;
      this.status = status;
      this.creationDate = creationDate;

  }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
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
