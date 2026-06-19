package wtp.tamir.poll.backend.dtos;

import java.util.List;

public record PollResultsDto(long pollId, List<ParticipantAnswersDto> participantAnswers) {}