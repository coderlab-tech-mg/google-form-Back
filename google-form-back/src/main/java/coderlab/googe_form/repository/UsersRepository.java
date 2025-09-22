package coderlab.googe_form.repository;

import coderlab.googe_form.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Integer> {
    Users findByEmailAndPassword(String email, String password);
    Users findByEmail(String email);
}
