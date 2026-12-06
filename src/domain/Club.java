package domain;

import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

//a

public class Club {
    private ArrayList<Member>members = new ArrayList<>();
    private ArrayList<Result>results = new ArrayList<>();
    private ArrayList<Competition>competitions = new ArrayList<>();

    private int nextMemberID = 1;
    private int nextCompetitionID = 1;

    private final String juniorTrainer = "Træner Junior";
    private final String seniorTrainer = "Træner Senior";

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
       if (member == null || findMember(member.getMemberID()) != member) {
           throw new IllegalArgumentException("Medlemmet findes ikke");
       }
       if (member.getSwimmingLevel() != SwimmerType.KONKURRENCE) {
           throw new IllegalArgumentException("Medlemmet er ikke konkurrencesvømmer.");
       }
       if (member.getStatus() != MembershipStatus.ACTIVE) {
           throw new IllegalArgumentException("Medlemmet er ikke aktivt.");
       }
       if (discipline == null || !member.getDisciplines().contains(discipline)) {
           throw new IllegalArgumentException("Ugyldig disciplin for medlemmet.");
       }
       if (!Double.isFinite(time) || time <= 0) {
           throw new IllegalArgumentException("Ugyldig svømmetid");
       }
       if (date == null || date.isAfter(LocalDate.now())) {
           throw new IllegalArgumentException("Ugyldig dato.");
       }
       if (competition == null) {
           if (placering != 0) {
               throw new IllegalArgumentException("Træningsresultater må ikke have en placering.");
           }
       } else {
           if (findCompetition(competition.getCompetitionID()) != competition) {
               throw new IllegalArgumentException("Konkurrencen findes ikke.");
           }
           if (placering < 1) {
               throw new IllegalArgumentException("Ugyldig placering.");
           }
           if (!date.equals(competition.getCompetitionDate())) {
               throw new IllegalArgumentException("Datoen matcher ikke konkurrencen.");
           }
       }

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

    public boolean removeResult(Result result) {
        return results.remove(result);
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

    public String getTrainer(Member member) {
        if (member.getSwimmingLevel() != SwimmerType.KONKURRENCE) {
            return "Ingen træner";
        }
        if (member.isJunior()) {
            return juniorTrainer;
        } else {
            return seniorTrainer;
        }
    }

    public Result getBestTrainingResult(Member member, Discipline discipline) {
        Result bestResult = null;

        for (Result result : results) {
            if (result.getMember() != member) {
                continue;
            }
            if (result.getDiscipline() != discipline) {
                continue;
            }
            if (!result.isTrainingResult()) {
                continue;
            }
            if (bestResult == null || result.getTime() < bestResult.getTime()) {
                bestResult = result;
            }
        }
        return bestResult;
    }

    public List<Result> getTop5 (Discipline discipline, boolean junior){
        List<Result> bestResults = new ArrayList<>();

        for (Result result : results){
            if (result.getDiscipline() != discipline){
                continue;
            }
            if (result.getMember().isJunior() != junior) {
                continue;
            }

            if (!result.isTrainingResult()){
                continue;
            }

            if (result.getMember().getSwimmingLevel() != SwimmerType.KONKURRENCE) {
                continue;
            }
            if (result.getMember().getStatus() != MembershipStatus.ACTIVE) {
                continue;
            }

            if (findMember(result.getMember().getMemberID()) == null) {
                continue;
            }

            bestResults.add(result);
        }
        bestResults.sort(Comparator.comparingDouble(Result::getTime));

        List<Result> top5 = new ArrayList<>();
        Set<Integer> memberIDs = new HashSet<>();

        for (Result result : bestResults) {
            int memberID = result.getMember().getMemberID();

            if (memberIDs.add(memberID)) {
                top5.add(result);
            }

            if (top5.size() == 5) {
                break;
            }
        }

        return top5;

    }

}
