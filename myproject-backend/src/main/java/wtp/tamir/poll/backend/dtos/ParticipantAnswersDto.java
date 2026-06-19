package wtp.tamir.poll.backend.dtos;

import java.util.List;

public record ParticipantAnswersDto(String participantName, List<AnswerDto> answers) {}
