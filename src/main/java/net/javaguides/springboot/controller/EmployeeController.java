package net.javaguides.springboot.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import net.javaguides.springboot.model.Employee;
import net.javaguides.springboot.service.EmployeeService;

/**
 * -------------------------------------------------------
 * Project     : WorkSync Portal
 * Controller  : Employee Controller
 * Description : Handles employee management operations
 *               including Create, Read, Update, Delete,
 *               Sorting and Pagination.
 * -------------------------------------------------------
 */
@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /**
     * Displays the Employee Dashboard.
     */
    @GetMapping("/")
    public String viewHomePage(Model model) {
        return findPaginated(1, "firstName", "asc", model);
    }

    /**
     * Displays Add Employee page.
     */
    @GetMapping("/showNewEmployeeForm")
    public String showNewEmployeeForm(Model model) {

        Employee employee = new Employee();

        model.addAttribute("employee", employee);

        return "new_employee";
    }

    /**
     * Saves a new employee.
     */
    @PostMapping("/saveEmployee")
    public String saveEmployee(
            @ModelAttribute("employee") Employee employee) {

        employeeService.saveEmployee(employee);

        return "redirect:/";
    }

    /**
     * Displays Update Employee page.
     */
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(
            @PathVariable("id") long id,
            Model model) {

        Employee employee = employeeService.getEmployeeById(id);

        model.addAttribute("employee", employee);

        return "update_employee";
    }

    /**
     * Deletes an employee.
     */
    @GetMapping("/deleteEmployee/{id}")
    public String deleteEmployee(
            @PathVariable("id") long id) {

        employeeService.deleteEmployeeById(id);

        return "redirect:/";
    }

    /**
     * Displays paginated and sorted employee list.
     */
    @GetMapping("/page/{pageNo}")
    public String findPaginated(
            @PathVariable("pageNo") int pageNo,
            @RequestParam("sortField") String sortField,
            @RequestParam("sortDir") String sortDir,
            Model model) {

        int pageSize = 5;

        Page<Employee> page = employeeService.findPaginated(
                pageNo,
                pageSize,
                sortField,
                sortDir);

        List<Employee> listEmployees = page.getContent();

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);

        model.addAttribute(
                "reverseSortDir",
                sortDir.equals("asc") ? "desc" : "asc");

        model.addAttribute("listEmployees", listEmployees);

        return "index";
    }

}