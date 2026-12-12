package com.sms.repository;

import com.sms.model.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByPersonalInformationStudentNumber(String studentNumber);
    boolean existsByPersonalInformationStudentNumber(String studentNumber);
    boolean existsByPersonalInformationNic(String nic);
    boolean existsByPersonalInformationUniversityEmail(String universityEmail);
}
