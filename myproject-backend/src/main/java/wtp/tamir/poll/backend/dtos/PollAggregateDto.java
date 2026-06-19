package wtp.tamir.poll.backend.dtos;

import java.util.List;

public record PollAggregateDto(long pollId, List<QuestionAggregateDto> questionResults) {}
