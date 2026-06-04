package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.entities.Poll;
import wtp_tamir_poll_backend.entities.Question;

import java.util.Optional;



public interface QuestionRepository extends CrudRepository<Question, Long> {
    Optional<Question> findByQuestionId(long questionId);


}