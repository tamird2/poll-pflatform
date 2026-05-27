package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.PollStatus;
import wtp_tamir_poll_backend.entities.Poll;
import wtp_tamir_poll_backend.entities.AppUser;
import java.util.Optional;


public interface PollRepository extends CrudRepository<Poll, Long> {
    Optional<Poll> findByPollId(long pollId);
}