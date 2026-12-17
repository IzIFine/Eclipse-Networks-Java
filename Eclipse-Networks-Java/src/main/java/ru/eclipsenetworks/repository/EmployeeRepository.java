package ru.eclipsenetworks.repository;
import ru.eclipsenetworks.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface EmployeeRepository extends JpaRepository<Employee,Long>{ Optional<Employee> findByEmployeeCode(String code); }
