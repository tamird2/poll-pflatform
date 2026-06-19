package wtp.tamir.poll.backend.entities;

import jakarta.persistence.*;
import wtp.tamir.poll.backend.ParticipationStatus;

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


    public List<Answer> getAnswers() {
        return answers;
    }

    public AppUser getParticipator() {
        return participator; }
}
