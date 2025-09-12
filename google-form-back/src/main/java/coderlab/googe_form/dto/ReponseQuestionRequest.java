package coderlab.googe_form.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReponseQuestionRequest {
    private int questionId;
    private String questionText;
    private Object answer;
}