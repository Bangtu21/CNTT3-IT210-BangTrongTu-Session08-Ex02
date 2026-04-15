package data_binding.session08bt02.controller;

import data_binding.session08bt02.model.dto.EmployeeDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/employees")
public class EmployeeController {
    @GetMapping("/add")
    public String addEmployee(Model model) {
        model.addAttribute("employee", new EmployeeDto());
        return "addEmployee";
    }

    @PostMapping("/add")
    public String addEmployee(@Valid @ModelAttribute("employee") EmployeeDto employeeDto, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("employee", employeeDto);
            return "addEmployee";
        }
        return "redirect:/employees";
    }
}
