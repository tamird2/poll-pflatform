package wtp_tamir_poll_backend.entities;

import jakarta.persistence.*;
import wtp_tamir_poll_backend.ParticipationStatus;
import wtp_tamir_poll_backend.PollStatus;


@Entity
public class Participation {

    @Id
    @GeneratedValue
    private Long participationId;

    @OneToOne
    private Poll poll;


    @ManyToOne
    private AppUser invitedUser;

    private ParticipationStatus status;




}
