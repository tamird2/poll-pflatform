package wtp_tamir_poll_backend.dtos;

import java.util.List;

public record PollAggregateDto(long pollId, List<QuestionAggregateDto> questionResults) {}
