import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

//a

public class Club {
    private ArrayList<Member>members = new ArrayList<>();
    private ArrayList<Result>results = new ArrayList<>();
    private ArrayList<Competition>competitions = new ArrayList<>();

    private int nextMemberID = 1;
    private int nextCompetitionID = 1;

    public Member createMember (String name, LocalDate birthDate, SwimmerType swimmingLevel,
                                MembershipStatus status){
        Member member = new Member(name, birthDate, nextMemberID , swimmingLevel,
                status, LocalDate.now());
        nextMemberID++;
        members.add(member);
        return member;
    }

    public Member findMember(int memberID) {
        for (Member member : members) {
            if (member.getMemberID() == memberID) {
                return member;
            }
        }
        return null;
    }

    public boolean deleteMember(int memberID) {
        return members.removeIf(member -> member.getMemberID() == memberID);
    }


    public ArrayList<Member> getMembers() {
        return members;
    }
    public void addLoadedMember(Member member) {
        members.add(member);

        if (member.getMemberID() >= nextMemberID) {
            nextMemberID = member.getMemberID() + 1;
        }
    }

    public Competition createCompetition(String competitionName, String competitionPlace, LocalDate competitionDate) {
        Competition competition = new Competition(competitionName, competitionPlace,competitionDate,nextCompetitionID);
        nextCompetitionID ++;
        competitions.add(competition);
        return competition;

    }

    public Competition findCompetition(int competitionID) {
        for (Competition competition : competitions) {
            if (competition.getCompetitionID() == competitionID) {
                return competition;
            }
        }
        return null;
    }

    public boolean deleteCompetition(int competitionID) {
        return competitions.removeIf(competition -> competition.getCompetitionID() == competitionID);

    }

    public ArrayList<Competition> getCompetitions() {
        return competitions;
    }

    public void addLoadedCompetition(Competition competition) {
       competitions.add(competition);
        if (competition.getCompetitionID() >= nextCompetitionID) {
            nextCompetitionID = competition.getCompetitionID() + 1;
        }
    }




    public Result createResult(Member member, Discipline discipline, Competition competition,
                               int placering, double time, LocalDate date){
        Result result = new Result(member, discipline, competition, placering, time, date);
        results.add(result);
        return result;
    }



    public Result findResult(Member member){
        for (Result result : results) {
            if (result.getMember() == member){
                return result;
            }
        }
        return null;
    }
    public boolean deleteResult(Member member) {
        return results.removeIf(result -> result.getMember().equals(member));
    }

    public ArrayList<Result> getResults() {
        return results;
    }
    public void addLoadedResult(Result result) {
        results.add(result);
    }
    public int getNextMemberID() {
        return nextMemberID;
    }
    public void setNextMemberID(int nextMemberID) {
        this.nextMemberID = Math.max(this.nextMemberID, nextMemberID);
    }

    public List<Result> getTop5 (Discipline discipline, boolean junior){
        List<Result> bestResults = new ArrayList<>();

        for (Result result : results){
            if (result.getDiscipline() != discipline){
                continue;
            }
            if ((result.getMember().getAge() < 18) != junior){
                continue;
            }

            if (result.getCompetition() == null){
                continue;
            }
            bestResults.add(result);
        }
        bestResults.sort(Comparator.comparingInt(Result::getPlacering));

        return new ArrayList<>(bestResults.subList(0, Math.min(5, bestResults.size())));

    }

}
