package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp_tamir_poll_backend.entities.Answer;

@Repository
public interface AnswerRepository extends CrudRepository<Answer, Long> {
}