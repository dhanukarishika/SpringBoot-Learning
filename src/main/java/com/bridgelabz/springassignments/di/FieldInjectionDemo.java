package com.bridgelabz.springassignments.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FieldInjectionDemo {
    // For demonstration only. Constructor injection is recommended in real projects.
    @Autowired
    private DepartmentBean departmentBean;

    public String getDepartmentName() {
        return departmentBean.getDepartmentName();
    }
}
