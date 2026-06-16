package wtp_tamir_poll_backend.dtos;

import wtp_tamir_poll_backend.QuestionType;

public record QuestionAggregateDto(long questionId, String questionString, QuestionType questionType, long yesCount, long noCount, double average, double avgLength) {}