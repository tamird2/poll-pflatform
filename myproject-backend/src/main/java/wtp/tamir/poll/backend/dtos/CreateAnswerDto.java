package wtp.tamir.poll.backend.dtos;

import java.time.LocalDate;

public record CreateAnswerDto(long questionId, String stringAnswer, int intAnswer, boolean boolAnswer, LocalDate dateAnswer) {
}
