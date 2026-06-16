package wtp_tamir_poll_backend.dtos;

import wtp_tamir_poll_backend.QuestionType;

public record QuestionDto(long questionId, String questionString, QuestionType questionType) {}
