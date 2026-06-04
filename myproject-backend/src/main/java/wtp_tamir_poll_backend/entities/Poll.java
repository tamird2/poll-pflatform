package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.PollStatus;
import wtp_tamir_poll_backend.dtos.QuestionDto;
import wtp_tamir_poll_backend.repositories.AppUserRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity

public class Poll {

    @Id @GeneratedValue private Long pollId;

    @Column(unique = true)
    private String title;

    private String description;
    private LocalDate dueDate; //  not sure
    private PollStatus status;


    @ManyToOne
    private AppUser creator;

    @OneToMany (mappedBy = "poll", cascade = CascadeType.ALL) // ai
    private List<Question> questions;

    @OneToMany
    private List<AppUser> invitedUsers; // all users


    public Poll() {
    }
    public Poll(String title, String description, LocalDate  dueDate, AppUser creator, List<Question> questions) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.creator = creator;
        this.questions = questions;
    }

    public PollStatus getStatus() {
        return status;
    }

    public LocalDate  getDueDate() {
        return dueDate;
    }

    public String getDescription() {
        return description;
    }
    public Long getPollId() {
        return pollId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Question> getQuestions() {
        return questions;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    public void setStatus(PollStatus status) {
        this.status = status;
    }

    public void addInvitedUser(AppUser invitedUser) {
        invitedUsers.add(invitedUser);
    }

    public AppUser getCreator() {
        return creator;
    }









}
