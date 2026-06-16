package wtp_tamir_poll_backend.dtos;

import java.util.List;

public record ParticipantAnswersDto(String participantName, List<AnswerDto> answers) {}
