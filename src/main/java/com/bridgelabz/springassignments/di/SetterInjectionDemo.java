package com.bridgelabz.springassignments.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SetterInjectionDemo {
    private DepartmentBean departmentBean;

    @Autowired
    public void setDepartmentBean(DepartmentBean departmentBean) {
        this.departmentBean = departmentBean;
    }

    public String getDepartmentName() {
        return departmentBean.getDepartmentName();
    }
}
