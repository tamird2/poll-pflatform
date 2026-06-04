package wtp_tamir_poll_backend;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;



public class ClientErrors {
    private static final Logger logger = LoggerFactory.getLogger(ClientErrors.class);

    public static ResponseStatusException unauthorized() {
        return log(new ResponseStatusException(HttpStatus.UNAUTHORIZED, "valid Basic credentials required"));
    }

    public static ResponseStatusException pollNotFound(long id) {
        return log(new ResponseStatusException(HttpStatus.NOT_FOUND, "school with id " + id));
    }


    public static ResponseStatusException userNotFound(String name) {
        return log(new ResponseStatusException(HttpStatus.NOT_FOUND, "user with name " + name));
    }

    public static ResponseStatusException userNameTaken(String name) {
        return log(new ResponseStatusException(HttpStatus.BAD_REQUEST, "user name already taken: " + name));
    }

    public static ResponseStatusException pollTitleTaken(String name) {
        return log(new ResponseStatusException(HttpStatus.BAD_REQUEST, "Poll name already taken: " + name));
    }

    public static ResponseStatusException userAlreadyInvited(String name) {
        return log(new ResponseStatusException(HttpStatus.BAD_REQUEST, "this user is already invited: " + name));
    }

    public static ResponseStatusException notOwner() {
        return log(new ResponseStatusException(HttpStatus.BAD_REQUEST, "you are not the poll owner, cant change status" ));
    }

    public static ResponseStatusException cantInviteOwner(String name) {
        return log(new ResponseStatusException(HttpStatus.BAD_REQUEST, "you cant invite yourself: " + name));
    }

    private static ResponseStatusException log(ResponseStatusException e) {
        logger.error("{}\n{}", ExceptionUtils.getMessage(e), ExceptionUtils.getStackTrace(e));
        return e;
    }
}
