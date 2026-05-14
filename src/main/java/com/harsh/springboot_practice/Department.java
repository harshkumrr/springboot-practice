package com.harsh.springboot_practice;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL)
    private List<Employee> employees = new ArrayList<>();
    public Department(){}
    public Department(String name){
        this.name=name;
    }

    public void addEmployee(Employee e){
        employees.add(e);
        e.setDepartment(this);
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
    public String toString(){
        return "Department: name = "+name;
    }
}
