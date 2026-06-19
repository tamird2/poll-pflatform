package wtp.tamir.poll.backend.dtos;

import java.util.List;

public record CreateParticipationDto(long pollId, List<CreateAnswerDto> answers) {
}
