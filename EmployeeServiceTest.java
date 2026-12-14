package com.business.service;

import com.business.exception.EmployeeNotFoundException;
import com.business.exception.InvalidSalaryException;
import com.business.model.Developer;
import com.business.model.EmployeeRecord;
import com.business.model.Manager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {
    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
        service.addEmployee(new Manager(1, "Asha", 60000, 4));
        service.addEmployee(new Developer(2, "Bala", 45000, "Java"));
        service.addEmployee(new Developer(3, "Charan", 55000, "Python"));
    }

    @Test
    void addsEmployeesAndTracksCount() {
        assertEquals(3, service.getEmployeeCount());
    }

    @Test
    void rejectsDuplicateEmployeeIds() {
        assertThrows(IllegalArgumentException.class,
                () -> service.addEmployee(new Developer(1, "Duplicate", 30000, "C++")));
    }

    @Test
    void findsEmployeeById() throws Exception {
        assertEquals("Bala", service.findById(2).getName());
    }

    @Test
    void throwsCheckedExceptionForUnknownEmployee() {
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(999));
    }

    @Test
    void sortsEmployeesBySalaryAscending() {
        List<EmployeeRecord> result = service.sortBySalaryAscending();
        assertEquals(List.of(45000.0, 55000.0, 60000.0),
                result.stream().map(EmployeeRecord::salary).toList());
    }

    @Test
    void filtersEmployeesByMinimumSalary() {
        assertEquals(List.of("Asha", "Charan"),
                service.findByMinimumSalary(55000).stream().map(EmployeeRecord::name).toList());
    }

    @Test
    void rejectsNegativeSalaryWithUncheckedCustomException() {
        assertThrows(InvalidSalaryException.class,
                () -> new Developer(4, "Dinesh", -1, "Java"));
    }

    @Test
    void removesEmployeeFromAllCollections() throws Exception {
        assertTrue(service.removeEmployee(2));
        assertEquals(2, service.getEmployeeCount());
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(2));
    }

    @Test
    void calculatesTotalSalaryExpense() {
        assertEquals(160000.0, service.getTotalSalaryExpense(), 0.001);
    }
}
