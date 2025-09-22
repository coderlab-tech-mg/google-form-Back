package coderlab.googe_form.repository;

import coderlab.googe_form.model.StudentInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentInfoRepository extends JpaRepository<StudentInfo, Integer> {
    StudentInfo findByStd(String std);
}
