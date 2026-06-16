package wtp_tamir_poll_backend.dtos;

import java.time.LocalDate;

public record AnswerDto(long answerId, long questionId, String stringAnswer, int intAnswer, boolean boolAnswer, LocalDate dateAnswer) {}