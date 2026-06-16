package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity

public class Answer {

    @Id @GeneratedValue private Long answerId;

    private String stringAnswer;
    private int intAnswer;
    private boolean boolAnswer;
    private LocalDate dateAnswer;


    @ManyToOne
    private Question question;

    @ManyToOne
    private AppUser appUser;

    @ManyToOne
    private Participation participation;

    public Answer() {}

    public Answer(String stringAnswer, int intAnswer, boolean boolAnswer, LocalDate dateAnswer) {
        this.stringAnswer = stringAnswer;
        this.intAnswer = intAnswer;
        this.boolAnswer = boolAnswer;
        this.dateAnswer = dateAnswer;

    }


    public Long getAnswerId() {
        return answerId;
    }

    public void setQuestion(Question question) {
        this.question = question;
    }

    public void setAppUser(AppUser appUser) {
        this.appUser = appUser;
    }

    public void setParticipation(Participation participation) {
        this.participation = participation;
    }

    public String getStringAnswer() { return stringAnswer; }
    public int getIntAnswer() { return intAnswer; }
    public boolean isBoolAnswer() { return boolAnswer; }
    public LocalDate getDateAnswer() { return dateAnswer; }
    public Question getQuestion() { return question; }
    public AppUser getAppUser() { return appUser; }

    public boolean getBoolAnswer() {
        return boolAnswer;
    }
}
