package ru.eclipsenetworks.repository;
import ru.eclipsenetworks.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TrainingResultRepository extends JpaRepository<TrainingResult,Long>{ List<TrainingResult> findByEmployeeOrderByCompletedAtDesc(Employee employee); long countByEmployeeAndCorrectTrue(Employee employee); }
