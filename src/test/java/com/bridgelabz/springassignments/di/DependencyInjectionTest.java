package com.bridgelabz.springassignments.di;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DependencyInjectionTest {
    @Autowired private ApplicationContext context;
    @Autowired private EmployeeBean employeeBean;
    @Autowired private FieldInjectionDemo fieldInjectionDemo;
    @Autowired private SetterInjectionDemo setterInjectionDemo;

    @Test
    void employeeReceivesSpringManagedDepartment() {
        DepartmentBean department = context.getBean(DepartmentBean.class);
        assertSame(department, employeeBean.getDepartmentBean());
        assertEquals("Information Technology", department.getDepartmentName());
    }

    @Test
    void bothOtherInjectionStylesAlsoWork() {
        assertEquals("Information Technology", fieldInjectionDemo.getDepartmentName());
        assertEquals("Information Technology", setterInjectionDemo.getDepartmentName());
    }
}
