package ru.ranepa.hrm.service;


import org.springframework.stereotype.Service;
import ru.ranepa.hrm.model.Employee;
import ru.ranepa.hrm.repository.EmployeeRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    // Получить всех сотрудников
    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    // Найти сотрудника по ID
    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    // Создать нового сотрудника
    public Employee createEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Удалить сотрудника
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // Найти по должности
    public List<Employee> findByPosition(String position) {
        return repository.findByPosition(position);
    }

    // Найти по минимальной зарплате
    public List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary) {
        return repository.findBySalaryGreaterThanEqual(salary);
    }

    // Посчитать среднюю зарплату
    public BigDecimal calculateAverageSalary() {
        List<Employee> employees = getAllEmployees();
        if (employees.isEmpty()) {
            return BigDecimal.ZERO;
        }

        BigDecimal totalSalary = employees.stream()
                .map(Employee::getSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalSalary.divide(
                BigDecimal.valueOf(employees.size()),
                2,
                RoundingMode.HALF_UP // Исправила устаревшую константу
        );
    }

    // Найти самого высокооплачиваемого
    public Optional<Employee> findHighestPaidEmployee() {
        return getAllEmployees().stream()
                .max((e1, e2) -> e1.getSalary().compareTo(e2.getSalary()));
    }
}