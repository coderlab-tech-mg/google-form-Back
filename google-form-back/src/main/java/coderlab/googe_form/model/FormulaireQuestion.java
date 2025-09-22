package coderlab.googe_form.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class FormulaireQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String type;
    private String questionText;
    private String reponseCorrecte;
    private Integer note;

    @ElementCollection
    private List<String> options;

    @ManyToOne
    @JoinColumn(name = "formulaire_id")
    @JsonBackReference
    private Formulaire formulaire;
}
