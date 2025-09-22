package coderlab.googe_form.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
public class ReponseFormulaireUtilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "formulaire_id")
    private Formulaire formulaire;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "reponse_id")
    private List<ReponseChaqueQuestion> reponses;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentInfo student;

    private Integer totalPoints;
}
