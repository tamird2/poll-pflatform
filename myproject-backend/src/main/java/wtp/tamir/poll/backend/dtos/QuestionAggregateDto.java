package wtp.tamir.poll.backend.dtos;

import wtp.tamir.poll.backend.QuestionType;

public record QuestionAggregateDto(long questionId, String questionString, QuestionType questionType, long yesCount, long noCount, double average, double avgLength) {}