package domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Member {
  private String name;
  private LocalDate birthDate;
  private int memberID;
  private SwimmerType swimmingLevel;
  private MembershipStatus status;
  private LocalDate creationDate;

  private final List<Discipline> disciplines = new ArrayList<>();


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

    public List<Discipline> getDisciplines() {
      return List.copyOf(disciplines);
    }

    public boolean addDiscipline(Discipline discipline) {
      if (swimmingLevel != SwimmerType.KONKURRENCE) {
          return false;
      }
      if (disciplines.contains(discipline)) {
          return false;
      }
      return disciplines.add(discipline);
    }
    public boolean removeDiscipline(Discipline discipline) {
        return disciplines.remove(discipline);
    }

}
