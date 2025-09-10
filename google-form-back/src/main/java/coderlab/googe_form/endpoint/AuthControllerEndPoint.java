package coderlab.googe_form.endpoint;

import coderlab.googe_form.dto.LoginRequest;
import coderlab.googe_form.dto.SignUpRequest;
import coderlab.googe_form.model.Student;
import coderlab.googe_form.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthControllerEndPoint {

    private final StudentRepository studentRepository;

    public AuthControllerEndPoint(StudentRepository employerRepository) {
        this.studentRepository = employerRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        Student student = studentRepository.findByEmailAndPassword(request.getEmail(), request.getPassword());

        if (student != null) {
            return ResponseEntity.ok("Login successful!");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email ou mot de passe incorrect");
        }
    }

    @PostMapping("/sign-up")
    public ResponseEntity<String> signUp(@RequestBody SignUpRequest request) {
        if (studentRepository.findByEmail(request.getEmail()) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email déjà utilisé");
        }

        Student student = new Student();
        student.setNom(request.getNom());
        student.setPrenom(request.getPrenom());
        student.setEmail(request.getEmail());
        student.setPassword(request.getPassword());
        student.setSTD(request.getSTD());

        studentRepository.save(student);
        return ResponseEntity.ok("Inscription réussie");
    }

}
