package com.harsh.springboot_practice;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String role;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    public Employee(){}
    public Employee(String name,String role){
        this.name=name;
        this.role=role;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
    public String toString(){
        return "Employee: name = "+name+" role ="+role;
    }
}
