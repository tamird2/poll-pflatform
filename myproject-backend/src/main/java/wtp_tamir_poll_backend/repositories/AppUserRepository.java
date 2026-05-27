package wtp_tamir_poll_backend.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import wtp_tamir_poll_backend.entities.AppUser;
import java.util.Optional;


@Repository
public interface AppUserRepository extends CrudRepository<AppUser, Long> {
    Optional<AppUser> findByUserId(long userId);
    Optional<AppUser> findByUserName(String userName);

}
