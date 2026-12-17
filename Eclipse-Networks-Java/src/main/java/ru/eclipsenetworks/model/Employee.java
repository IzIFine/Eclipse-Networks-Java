package ru.eclipsenetworks.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="employees")
public class Employee {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(name="employee_code", nullable=false, unique=true, length=60) private String employeeCode;
    @Column(nullable=false) private String password;
    @Column(name="display_name", nullable=false, length=120) private String displayName;
    @Column(nullable=false, length=20) private String role="EMPLOYEE";
    @Column(name="created_at", nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public String getEmployeeCode(){return employeeCode;} public void setEmployeeCode(String v){employeeCode=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;} public String getDisplayName(){return displayName;} public void setDisplayName(String v){displayName=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;} public LocalDateTime getCreatedAt(){return createdAt;}
}
