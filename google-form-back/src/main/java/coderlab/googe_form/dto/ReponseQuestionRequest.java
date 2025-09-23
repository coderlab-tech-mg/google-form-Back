package coderlab.googe_form.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ReponseQuestionRequest {
    private UUID questionId;
    private String questionText;
    private Object answer;
}