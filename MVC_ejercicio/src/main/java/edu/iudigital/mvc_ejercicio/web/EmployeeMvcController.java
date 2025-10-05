package edu.iudigital.mvc_ejercicio.web;

import edu.iudigital.mvc_ejercicio.model.EmployeeEntity;
import edu.iudigital.mvc_ejercicio.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeMvcController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/")
    public String listEmployees(Model model) {
        model.addAttribute("employees", service.getAllEmployees());
        return "list-employees";
    }

    @GetMapping("/employee/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new EmployeeEntity());
        return "add-edit-employee";
    }

    @PostMapping("/employee/save")
    public String saveEmployee(@ModelAttribute EmployeeEntity employee) {
        service.saveEmployee(employee);
        return "redirect:/";
    }

    @GetMapping("/employee/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        EmployeeEntity employee = service.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "add-edit-employee";
    }

    @GetMapping("/employee/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return "redirect:/";
    }
}