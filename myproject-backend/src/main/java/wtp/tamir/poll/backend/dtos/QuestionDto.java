package wtp.tamir.poll.backend.dtos;

import wtp.tamir.poll.backend.QuestionType;

public record QuestionDto(long questionId, String questionString, QuestionType questionType) {}
