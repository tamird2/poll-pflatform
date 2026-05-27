package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.PollStatus;

import java.util.Date;
import java.util.List;


@Entity

public class Poll {

    @Id @GeneratedValue private Long pollId;

    @Column(unique = true)
    private String title;

    private String description;
    private Date dueDate; //  not sure
    private PollStatus status;


    @ManyToOne
    private AppUser createdBy;

    @OneToMany  // cascade??
    private List<Question> questions;

    @OneToMany
    private List<AppUser> invitedUsers; // all users


    public Poll() {
    }

    PollStatus getStatus() {
        return status;
    }

    Date getDueDate() {
        return dueDate;
    }

    String getDescription() {
        return description;
    }
    Long getPollId() {
        return pollId;
    }

    String getTitle() {
        return title;
    }







}
