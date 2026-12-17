package ru.eclipsenetworks.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="training_results")
public class TrainingResult {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) @JoinColumn(name="employee_id") private Employee employee;
    @ManyToOne(optional=false) @JoinColumn(name="scenario_id") private Scenario scenario;
    @Column(nullable=false) private boolean correct;
    @Column(name="selected_option",nullable=false,length=1) private String selectedOption;
    @Column(name="completed_at",nullable=false) private LocalDateTime completedAt=LocalDateTime.now();
    public Long getId(){return id;} public Employee getEmployee(){return employee;} public void setEmployee(Employee v){employee=v;} public Scenario getScenario(){return scenario;} public void setScenario(Scenario v){scenario=v;}
    public boolean isCorrect(){return correct;} public void setCorrect(boolean v){correct=v;} public String getSelectedOption(){return selectedOption;} public void setSelectedOption(String v){selectedOption=v;} public LocalDateTime getCompletedAt(){return completedAt;}
}
