import java.time.LocalDate;

public class Member {
  private String name;
  private int age;
  private int memberID;
  private String swimmingLevel;
  private MembershipStatus status;
  private boolean hasPaid;
  private LocalDate creationDate;


  public Member(String name, int age, int memberID, String swimmingLevel, MembershipStatus status, boolean hasPaid, LocalDate creationDate){
      this.name = name;
      this.age = age;
      this.memberID = memberID;
      this.swimmingLevel = swimmingLevel;
      this.status = status;
      this.hasPaid = hasPaid;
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
    public boolean getHasPaid() {
        return hasPaid;
    }
    public void markAsHasPaid() {
      this.hasPaid = true;
    }
    public LocalDate getCreationDate() {
      return creationDate;
    }

}
