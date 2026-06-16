package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.PollStatus;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Poll {

    @Id @GeneratedValue private Long pollId;

    @Column(unique = true)
    private String title;

    private String description;
    private LocalDate dueDate;
    private PollStatus status;
    private boolean anonymous = false;

    @ManyToOne
    private AppUser creator;

    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL)
    private List<Question> questions;

    @OneToMany(mappedBy = "poll")
    private List<Participation> participations = new ArrayList<>();

    @ManyToMany // got help from AI*
    @JoinTable(
            name = "poll_invited_users",
            joinColumns = @JoinColumn(name = "poll_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private List<AppUser> invitedUsers = new ArrayList<>();

    public Poll() {}

    public Poll(String title, String description, LocalDate dueDate, AppUser creator, List<Question> questions) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.creator = creator;
        this.questions = questions;
    }

    public PollStatus getStatus() { return status; }
    public LocalDate getDueDate() { return dueDate; }
    public String getDescription() { return description; }
    public Long getPollId() { return pollId; }
    public String getTitle() { return title; }
    public List<Question> getQuestions() { return questions; }
    public AppUser getCreator() { return creator; }
    public List<AppUser> getInvitedUsers() { return invitedUsers; }
    public List<Participation> getParticipations() { return participations; }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public void setStatus(PollStatus status) { this.status = status; }

    public void addInvitedUser(AppUser invitedUser) { invitedUsers.add(invitedUser); }
    public void addParticipation(Participation participation) { participations.add(participation); }

    public boolean isAnonymous() {
        return anonymous;
    }

    public void setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
    }

}








