package com.lcwd.mvc.SpringMvcProject.models;

public class Student {
    private String name;
    private  int EmpId;
    private  String  department;
    private  int phone;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmpId() {
        return EmpId;
    }

    public void setEmpId(int empId) {
        EmpId = empId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getPhone() {
        return phone;
    }

    public void setPhone(int phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", EmpId=" + EmpId +
                ", department='" + department + '\'' +
                ", phone=" + phone +
                '}';
    }
}
