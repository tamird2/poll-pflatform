package wtp_tamir_poll_backend.repositories;

import jakarta.servlet.http.Part;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.entities.Participation;
import wtp_tamir_poll_backend.entities.Poll;

import java.util.Optional;


@Repository
public interface ParticipationRepository extends CrudRepository<Participation, Long> {
    Optional<Participation> findByParticipationId(long participationId);
    boolean existsByPollAndParticipator(Poll poll, AppUser currentUser);
}