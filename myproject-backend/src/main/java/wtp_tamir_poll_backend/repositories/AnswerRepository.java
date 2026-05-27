package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.entities.Invitation;
import java.util.Optional;


public interface AnswerRepository extends CrudRepository<Invitation, Long> {
    Optional<Invitation> findByInvitationId(long answerId);
}