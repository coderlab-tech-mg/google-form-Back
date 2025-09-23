package coderlab.googe_form.repository;

import coderlab.googe_form.model.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface StudentInfoRepository extends JpaRepository<StudentInfo, UUID> {
    StudentInfo findByStd(String std);
}
