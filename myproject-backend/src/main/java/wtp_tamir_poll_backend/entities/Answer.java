package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

@Entity

public class Answer {

    @Id @GeneratedValue private Long answerId;

    private String stringAnswer;
    private int intAnswer;
    private boolean boolAnswer;

    @ManyToOne
    private Question question;

    @ManyToOne
    private AppUser appUser;

    public Answer() {

    }





}
