package wtp_tamir_poll_backend.dtos;

import wtp_tamir_poll_backend.PollStatus;

import java.util.Date;
import jakarta.validation.constraints.NotEmpty;
import wtp_tamir_poll_backend.QuestionType;


public record CreateQuestionDto(@NotEmpty String questionString, QuestionType questionType) {

}
