package wtp_tamir_poll_backend.dtos;

import java.util.List;

public record CreateParticipationDto(long pollId, List<CreateAnswerDto> answers) {
}
