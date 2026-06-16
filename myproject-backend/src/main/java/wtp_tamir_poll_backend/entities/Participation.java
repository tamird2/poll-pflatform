package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.ParticipationStatus;
import wtp_tamir_poll_backend.PollStatus;
import wtp_tamir_poll_backend.dtos.CreateAnswerDto;

import java.util.ArrayList;
import java.util.List;


@Entity
public class Participation {

    @Id
    @GeneratedValue
    private Long participationId;


    @OneToMany(mappedBy = "participation", cascade = CascadeType.ALL)
    private List<Answer> answers = new ArrayList<>();

    @ManyToOne
    private Poll poll;

    @ManyToOne
    private AppUser participator;

    private ParticipationStatus status;


    public Long getParticipationId() {
        return participationId;
    }

    public Participation() {
    }

    public Participation(Poll poll, AppUser participator) {
        this.poll = poll;
        this.participator = participator;
    }

    public Participation(Poll poll, AppUser participator, ParticipationStatus status, Long participationId, List<Answer> answers) {
        this.poll = poll;
        this.participator = participator;
        this.status = status;
        this.participationId = participationId;
        this.answers = answers;
    }

    public List<Answer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<Answer> answers) {
        this.answers = answers;
    }
    public void addAnswer(Answer answer) {
        answers.add(answer);
    }

    public AppUser getParticipator() {
        return participator; }
}
