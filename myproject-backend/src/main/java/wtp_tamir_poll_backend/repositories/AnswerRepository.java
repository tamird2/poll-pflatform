package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp_tamir_poll_backend.entities.AppUser;
import wtp_tamir_poll_backend.entities.Poll;
import wtp_tamir_poll_backend.entities.Answer;

import java.util.Optional;

@Repository
public interface AnswerRepository extends CrudRepository<Answer, Long> {
}