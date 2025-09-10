package coderlab.googe_form.repository;

import coderlab.googe_form.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    Student findByEmailAndPassword(String email, String password);
    Student findByEmail(String email);
}
