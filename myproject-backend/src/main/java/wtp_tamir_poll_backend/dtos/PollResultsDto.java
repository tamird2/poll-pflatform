package wtp_tamir_poll_backend.dtos;

import java.util.List;

public record PollResultsDto(long pollId, List<ParticipantAnswersDto> participantAnswers) {}