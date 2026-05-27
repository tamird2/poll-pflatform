package wtp_tamir_poll_backend.dtos;

import wtp_tamir_poll_backend.PollStatus;

import java.util.Date;

public record CreateQuestionDto(String questionString, String questionType, int questionIndex) {

}
