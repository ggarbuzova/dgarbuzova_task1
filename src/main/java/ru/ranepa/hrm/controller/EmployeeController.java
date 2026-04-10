package ru.ranepa.hrm.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.ranepa.hrm.dto.EmployeeRequestDto;
import ru.ranepa.hrm.dto.EmployeeResponseDto;
import ru.ranepa.hrm.dto.EmployeeStatsDto;
import ru.ranepa.hrm.model.Employee;
import ru.ranepa.hrm.service.EmployeeService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // GET /api/employees - получить всех сотрудников
    @GetMapping
    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeService.getAllEmployees().stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    // GET /api/employees/{id} - получить сотрудника по ID
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id)
                .map(this::convertToResponseDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/employees - создать нового сотрудника
    @PostMapping
    public ResponseEntity<EmployeeResponseDto> createEmployee(@RequestBody EmployeeRequestDto requestDto) {
        Employee employee = new Employee();
        employee.setName(requestDto.getName());
        employee.setPosition(requestDto.getPosition());
        employee.setSalary(requestDto.getSalary());
        employee.setHireDate(requestDto.getHireDate());

        Employee createdEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(convertToResponseDto(createdEmployee));
    }

    // DELETE /api/employees/{id} - удалить сотрудника
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (employeeService.getEmployeeById(id).isPresent()) {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // GET /api/employees/position/{position} - найти по должности
    @GetMapping("/position/{position}")
    public List<EmployeeResponseDto> findByPosition(@PathVariable String position) {
        return employeeService.findByPosition(position).stream()
                .map(this::convertToResponseDto)
                .collect(Collectors.toList());
    }

    // GET /api/employees/stats - получить статистику
    @GetMapping("/stats")
    public ResponseEntity<EmployeeStatsDto> getStats() {
        EmployeeStatsDto stats = new EmployeeStatsDto();
        stats.setAverageSalary(employeeService.calculateAverageSalary());

        employeeService.findHighestPaidEmployee()
                .map(this::convertToResponseDto)
                .ifPresent(stats::setHighestPaidEmployee);

        return ResponseEntity.ok(stats);
    }

    // Вспомогательный метод: конвертация Employee → EmployeeResponseDto
    private EmployeeResponseDto convertToResponseDto(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setPosition(employee.getPosition());
        dto.setSalary(employee.getSalary());
        dto.setHireDate(employee.getHireDate());
        dto.setCreatedAt(employee.getCreatedAt());
        return dto;
    }
}