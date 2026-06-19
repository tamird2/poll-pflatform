package wtp.tamir.poll.backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp.tamir.poll.backend.entities.Answer;

@Repository
public interface AnswerRepository extends CrudRepository<Answer, Long> {
}