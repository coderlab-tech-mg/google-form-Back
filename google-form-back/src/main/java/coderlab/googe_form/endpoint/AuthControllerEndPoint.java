package coderlab.googe_form.endpoint;

import coderlab.googe_form.dto.LoginRequest;
import coderlab.googe_form.dto.SignUpRequest;
import coderlab.googe_form.model.Users;
import coderlab.googe_form.repository.UsersRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthControllerEndPoint {

    private final UsersRepository studentRepository;

    public AuthControllerEndPoint(UsersRepository employerRepository) {
        this.studentRepository = employerRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        Users users = studentRepository.findByEmailAndPassword(request.getEmail(), request.getPassword());

        if (users != null) {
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

        Users users = new Users();
        users.setEmail(request.getEmail());
        users.setPassword(request.getPassword());

        studentRepository.save(users);
        return ResponseEntity.ok("Inscription réussie");
    }

}
