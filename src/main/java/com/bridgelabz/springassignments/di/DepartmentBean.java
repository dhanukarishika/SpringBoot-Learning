package com.bridgelabz.springassignments.di;

import org.springframework.stereotype.Component;

@Component
public class DepartmentBean {
    private String departmentName = "Information Technology";

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
