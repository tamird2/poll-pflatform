package wtp.tamir.poll.backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp.tamir.poll.backend.entities.Question;


@Repository
public interface QuestionRepository extends CrudRepository<Question, Long> {
}