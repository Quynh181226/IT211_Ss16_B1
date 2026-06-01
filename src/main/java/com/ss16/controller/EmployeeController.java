package com.ss16.controller;

import com.ss16.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {  // ✅ Sửa: Employee thay vì EmployeeControllerloyee
        // Khởi tạo danh sách 3 nhân viên
        return Arrays.asList(
                new Employee(1L, "Nguyễn Công Huồng", 6600.0),
                new Employee(2L, "Phạm Tuấn Bình", 5600.0),
                new Employee(3L, "Nguyễn Văn A", 3600.0)
        );
    }
}
