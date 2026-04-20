package com.employee.controller;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Controller
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping({"/", "/employees"})
    public String list(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        List<Employee> employees = employeeService.search(keyword);
        model.addAttribute("employees", employees);
        model.addAttribute("keyword", keyword == null ? "" : keyword);
        return "employee-list";
    }

    @GetMapping("/employees/new")
    public String showCreateForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("pageTitle", "Add Employee");
        model.addAttribute("isEdit", false);
        return "employee-form";
    }

    @PostMapping("/employees/new")
    public String create(@Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, @RequestParam("imageFile") MultipartFile imageFile, Model model) {
        if (employee.getId() != null && !employee.getId().isBlank()) {
            if (employeeService.isIdExists(employee.getId())) {
                bindingResult.rejectValue("id", "duplicate", "Mã nhân viên này đã tồn tại!!");
            }
        }

        if (bindingResult.hasErrors() || !employeeService.isValidImage(imageFile)) {
            model.addAttribute("pageTitle", "Add Employee");
            model.addAttribute("isEdit", false);
            return "employee-form";
        }

        String imagePath = employeeService.saveImage(imageFile, null);
        employee.setAvatar(imagePath);
        employeeService.save(employee);

        return "redirect:/employees";
    }

    @GetMapping("/employees/{id}/edit")
    public String showEditForm(@PathVariable("id") String id, Model model) {
        Employee employee = employeeService.findById(id);
        if (employee == null) {
            return "redirect:/employees";
        }

        model.addAttribute("employee", employee);
        model.addAttribute("pageTitle", "Update Employee");
        model.addAttribute("isEdit", true);
        return "employee-form";
    }

    @PostMapping("/employees/{id}/edit")
    public String update(@PathVariable("id") String id, @Valid @ModelAttribute("employee") Employee employee, BindingResult bindingResult, @RequestParam("imageFile") MultipartFile imageFile, Model model) {
        Employee existing = employeeService.findById(id);
        if (existing == null) {
            return "redirect:/employees";
        }

        employee.setId(id);

        if (bindingResult.hasErrors() || !employeeService.isValidImage(imageFile)) {
            model.addAttribute("pageTitle", "Update Employee");
            model.addAttribute("isEdit", true);
            return "employee-form";
        }

        String imagePath = employeeService.saveImage(imageFile, existing.getAvatar());
        employee.setAvatar(imagePath);
        employeeService.save(employee);

        return "redirect:/employees";
    }

    @PostMapping("/employees/{id}/delete")
    public String delete(@PathVariable("id") String id) {
        employeeService.deleteById(id);
        return "redirect:/employees";
    }
}