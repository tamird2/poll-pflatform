package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.entities.Invitation;
import java.util.Optional;

import java.util.List;


public interface InvitationRepository extends CrudRepository<Invitation, Long> {
    Optional<Invitation> findByInvitationId(long invitationId);
}