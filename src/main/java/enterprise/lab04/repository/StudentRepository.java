package enterprise.lab04.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import enterprise.lab04.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

  void deleteByName(String name);
}
