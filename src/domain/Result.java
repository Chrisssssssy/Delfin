package domain;

import java.time.LocalDate;

public class Result {
    private final Member member;
    private final Discipline discipline;
    private final Competition competition;
    private final int placering;
    private final double time;
    private final LocalDate date;

    public Result(Member member, Discipline discipline, Competition competition,
                  int placering, double time, LocalDate date) {
        this.member = member;
        this.discipline = discipline;
        this.competition = competition;
        this.placering = placering;
        this.time = time;
        this.date = date;
    }

    public Member getMember() {
        return member;
    }

    public Discipline getDiscipline() {
        return discipline;
    }

    public Competition getCompetition() {
        return competition;
    }

    public int getPlacering() {
        return placering;
    }
    public double getTime() {
        return time;
    }
    public LocalDate getDate() {
        return date;
    }

    public boolean isTrainingResult() {
        return competition == null;
    }

}
