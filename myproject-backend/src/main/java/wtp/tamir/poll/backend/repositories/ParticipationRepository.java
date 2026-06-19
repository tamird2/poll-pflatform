package wtp.tamir.poll.backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp.tamir.poll.backend.entities.AppUser;
import wtp.tamir.poll.backend.entities.Participation;
import wtp.tamir.poll.backend.entities.Poll;

import java.util.Optional;


@Repository
public interface ParticipationRepository extends CrudRepository<Participation, Long> {
    boolean existsByPollAndParticipator(Poll poll, AppUser currentUser);
}