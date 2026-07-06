package wtp.tamir.poll.backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp.tamir.poll.backend.entities.Poll;
import wtp.tamir.poll.backend.entities.AppUser;

import java.util.List;
import java.util.Optional;


public interface PollRepository extends CrudRepository<Poll, Long> {
    Optional<Poll> findByPollId(long pollId);
    Optional<Poll> findByTitle(String title);
    List<Poll> findByCreator(AppUser creator);
    List<Poll> findByInvitedUsersContainingOrderByDueDateDesc(AppUser user);
}