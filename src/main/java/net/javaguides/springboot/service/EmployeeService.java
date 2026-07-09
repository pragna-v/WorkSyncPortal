package net.javaguides.springboot.service;

import java.util.List;

import org.springframework.data.domain.Page;

import net.javaguides.springboot.model.Employee;

/**
 * -------------------------------------------------------
 * Project : WorkSync Portal
 * Interface : Employee Service
 * Description : Defines employee management operations.
 * -------------------------------------------------------
 */
public interface EmployeeService {

    List<Employee> getAllEmployees();

    void saveEmployee(Employee employee);

    Employee getEmployeeById(long id);

    void deleteEmployeeById(long id);

    Page<Employee> findPaginated(
            int pageNo,
            int pageSize,
            String sortField,
            String sortDirection);

}