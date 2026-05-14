package wtp_tamir_poll_backend.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Invitation {

    @Id
    private Long InvitationId;


    public Invitation() {

    }
}
