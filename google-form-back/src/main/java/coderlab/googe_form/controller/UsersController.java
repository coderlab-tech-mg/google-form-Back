package coderlab.googe_form.controller;

import coderlab.googe_form.model.Users;
import coderlab.googe_form.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class UsersController {

    @Autowired
    private UsersRepository repository;

    @GetMapping
    public List<Users> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Users> getById(@PathVariable int id) {
        return repository.findById(id);
    }

    @PostMapping
    public Users create(@RequestBody Users users) {
        return repository.save(users);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        repository.deleteById(id);
    }
}
