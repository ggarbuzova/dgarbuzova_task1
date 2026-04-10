package ru.ranepa.hrm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.ranepa.hrm.model.Employee;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // Поиск сотрудников по должности
    List<Employee> findByPosition(String position);

    // Поиск сотрудников с зарплатой выше указанной
    List<Employee> findBySalaryGreaterThanEqual(BigDecimal salary);
}