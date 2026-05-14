package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import wtp_tamir_poll_backend.entities.User;
import java.util.Optional;

import java.util.List;


public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByUserId(long userId);
}
