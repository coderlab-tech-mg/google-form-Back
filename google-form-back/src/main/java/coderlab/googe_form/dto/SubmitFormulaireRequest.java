package coderlab.googe_form.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SubmitFormulaireRequest {
    private int formulaireId;
    private List<ReponseQuestionRequest> reponses;
}
