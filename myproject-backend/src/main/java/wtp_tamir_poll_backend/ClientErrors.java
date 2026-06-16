package wtp_tamir_poll_backend;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

public class ClientErrors {

    public static ResponseStatusException unauthorized() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "valid Basic credentials required");
    }

    public static ResponseStatusException pollNotFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "poll with id " + id + " not found");
    }

    public static ResponseStatusException userNotFound(String name) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "user with name " + name + " not found");
    }

    public static ResponseStatusException userNameTaken(String name) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "username already taken: " + name);
    }

    public static ResponseStatusException pollTitleTaken(String name) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "poll title already taken: " + name);
    }

    public static ResponseStatusException userAlreadyInvited(String name) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "user already invited: " + name);
    }

    public static ResponseStatusException notOwner() {
        return new ResponseStatusException(HttpStatus.FORBIDDEN, "you are not the poll owner");
    }

    public static ResponseStatusException cantInviteOwner(String name) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "cannot invite poll creator: " + name);
    }

    public static ResponseStatusException cantParticipate(String name) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "user cannot participate: " + name);
    }

    public static ResponseStatusException userNotInvited(String name) {
        return new ResponseStatusException(HttpStatus.FORBIDDEN, "user not invited: " + name);
    }

    public static ResponseStatusException pollAlreadyFinished() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "poll is already finished");
    }

    public static ResponseStatusException alreadyParticipated() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "user has already participated in this poll");
    }

    public static ResponseStatusException questionNotFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "question with id " + id + " not found");
    }

    public static ResponseStatusException answerNotFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "answer with id " + id + " not found");
    }


    public static ResponseStatusException pollNotFinished() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "poll is not finished yet");
    }

    public static ResponseStatusException participationNotFound(long id) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, "participation with id " + id + " not found");
    }

    public static ResponseStatusException dateAlreadyEnded() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "date already ended");
    }



}