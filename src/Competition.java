import java.time.LocalDate;

public class Competition {
   private String competitionName;
   private String competitionPlace;
   private LocalDate competitionDate;
   private int competitionID;
   private int competitionPlacering;

    public Competition(String competitionName, String competitionPlace, LocalDate competitionDate, int competitionID, int competitionPlacering){
     this.competitionName = competitionName;
     this.competitionPlace = competitionPlace;
     this.competitionDate = competitionDate;
     this.competitionID = competitionID;
     this.competitionPlacering = competitionPlacering;
    }

    public String getCompetitionName(){
        return competitionName;
    }

    public String getCompetitionPlace(){
        return competitionPlace;
    }

    public LocalDate getCompetitionDate() {
        return competitionDate;
    }

    public int getCompetitionID() {
        return competitionID;
    }

    public int getCompetitionPlacering() {
        return competitionPlacering;
    }
}
