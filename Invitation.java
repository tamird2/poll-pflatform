package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;

@Entity

public class Invitation {

    @Id @GeneratedValue private Long invitationId;


    @ManyToOne
    private Poll poll;
    @ManyToOne
    private User recipient;


    public Invitation() {

    }







}