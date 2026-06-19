package wtp.tamir.poll.backend.dtos;

import jakarta.validation.constraints.NotEmpty;
import wtp.tamir.poll.backend.QuestionType;


public record CreateQuestionDto(@NotEmpty String questionString, QuestionType questionType) {

}
