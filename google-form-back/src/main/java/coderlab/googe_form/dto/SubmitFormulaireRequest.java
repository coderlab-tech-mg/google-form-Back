package coderlab.googe_form.dto;

import coderlab.googe_form.model.StudentInfo;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SubmitFormulaireRequest {
    private int formulaireId;
    private StudentInfo studentInfos;
    private List<ReponseQuestionRequest> reponses;
}
