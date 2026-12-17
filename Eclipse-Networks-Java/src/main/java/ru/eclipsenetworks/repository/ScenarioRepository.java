package ru.eclipsenetworks.repository;
import ru.eclipsenetworks.model.Scenario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ScenarioRepository extends JpaRepository<Scenario,Long>{ boolean existsByTitle(String title); }
