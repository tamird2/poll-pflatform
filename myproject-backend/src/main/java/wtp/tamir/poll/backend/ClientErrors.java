package wtp.tamir.poll.backend;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

public class ClientErrors {

    public static ResponseStatusException unauthorized() {
        return new ResponseStatusException(HttpStatus.UNAUTHORIZED, "invalid credentials ");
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

    public static ResponseStatusException missingAnswers() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "all questions must be answered");
    }

    public static ResponseStatusException cantDeleteOtherUser() {
        return new ResponseStatusException(HttpStatus.FORBIDDEN, "you can only delete your own account");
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

    public static ResponseStatusException invalidScaleValue() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "numeric answer must be between 1 and 5");
    }

    public static ResponseStatusException pollNeedsQuestions() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "poll must have at least one question");
    }

    public static ResponseStatusException missingCredentials() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "username and password must not be blank");
    }

    public static ResponseStatusException pollTitleEmpty() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "fill the poll name");
    }

    public static ResponseStatusException emptyDueDate() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "date must be filled");
    }

    public static ResponseStatusException noInviteesProvided() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "you must invite at least one user");
    }

    public static ResponseStatusException questionTextEmpty() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "question text must not be empty");
    }

    public static ResponseStatusException questionTypeRequired() {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, "question type must be specified");
    }

}