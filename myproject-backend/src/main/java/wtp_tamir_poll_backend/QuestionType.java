package wtp_tamir_poll_backend;

public enum QuestionType {
    STRING_QUESTION, BOOL_QUESTION, INT_QUESTION;

    public static QuestionType fromString(String value) {
        return switch (value.toUpperCase()) {
            case "STRING_QUESTION" -> STRING_QUESTION;
            case "BOOL_QUESTION" -> BOOL_QUESTION;
            case "INT_QUESTION" -> INT_QUESTION;
            default -> throw new IllegalArgumentException("question pharsing error");
        };
    }
}