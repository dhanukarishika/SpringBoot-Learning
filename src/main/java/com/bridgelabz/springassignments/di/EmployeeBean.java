package com.bridgelabz.springassignments.di;

import org.springframework.stereotype.Component;

@Component
public class EmployeeBean {
    private int id;
    private String name;
    private final DepartmentBean departmentBean;

    // Constructor injection: Spring provides DepartmentBean automatically.
    // @Autowired is optional when a class has only one constructor.
    public EmployeeBean(DepartmentBean departmentBean) {
        this.departmentBean = departmentBean;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public DepartmentBean getDepartmentBean() {
        return departmentBean;
    }

    public String showEmployeeDetails() {
        return "Employee ID: " + id + ", Name: " + name
                + ", Department: " + departmentBean.getDepartmentName();
    }
}
