package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.entities.Poll;
import java.util.Optional;



public interface QuestionRepository extends CrudRepository<Poll, Long> {
    Optional<Poll> findByQuestionId(long questionId);
}