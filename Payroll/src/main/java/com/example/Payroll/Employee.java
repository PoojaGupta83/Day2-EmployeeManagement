package com.example.Payroll;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class Employee {
@Id
@GeneratedValue
private Long id;
private String name;
private String role;

Employee(){
}

Employee(String name,String role){
    this.name=name;
    this.role=role;
}

private Long getId(){
    return id;
}

private String getName(){
    return name;
}

private String getRole(){
    return role;
}
private void setId(Long id){
    this.id=id;
}

private void setName(String name){
    this.name=name;
}
private void setRole(String role){
    this.role=role;
}

@Override
public boolean equals(Object o) {
    if (this == o)
        return true;
    if (!(o instanceof Employee))
        return false;
    Employee employee = (Employee) o;
    return Objects.equals(this.id, employee.id) && Objects.equals(this.name, employee.name) && (Objects.equals(this.role, employee.role));
}

@Override
    public int hashCode(){
    return Objects.hash(this.id,this.name,this.role);
}

@Override
    public String toString(){
    return this.id+"=id"+this.name+"=name"+this.role+"=role";
}


}
