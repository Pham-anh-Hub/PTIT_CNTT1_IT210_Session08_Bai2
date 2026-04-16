package org.example.ptit_cntt1_it210_session08_bai2.controller;


import jakarta.validation.Valid;
import org.example.ptit_cntt1_it210_session08_bai2.dto.EmployeeDTO;
import org.example.ptit_cntt1_it210_session08_bai2.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("")
public class EmployeeController {

    public List<Employee> employeeList = new ArrayList<>(
            Arrays.asList(
                    new Employee(1L, "Nguyen Van A",25 , "Kế Toán", 20000000.0)
            )
    );

    @GetMapping("/hr/add-form")
    public  String employess(Model model){
        model.addAttribute("employeeDTO", employeeList.get(0)); // chỉ mô phỏng
        return "employee-form";
    }


    @PostMapping("/hr/add-employee")
    public String saveEmployee(
            @Valid @ModelAttribute EmployeeDTO employeeDTO,
            BindingResult bindingResult,
            Model model
            ){
        if (bindingResult.hasErrors()){
            model.addAttribute("employeeDTO", employeeDTO);
            return "employee-form";
        }
        Employee employeeCheck  = employeeList.stream().max(Comparator.comparingLong(Employee::geteId)).orElse(null);
        Long newEmId = employeeCheck == null ? 1 :employeeCheck.geteId();

        Employee newEmployee =new Employee(
                newEmId,
                employeeDTO.geteName(),
                employeeDTO.getAge(),
                employeeDTO.getDepartment(),
                employeeDTO.getSalary()
        );

        System.out.println(newEmployee);
        employeeList.add(newEmployee);

        return "redirect:/"; // cần tạo thêm trang success để hiển thị


    }
}
