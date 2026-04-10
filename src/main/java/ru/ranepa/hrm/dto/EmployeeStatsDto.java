package ru.ranepa.hrm.dto;

import java.math.BigDecimal;

public class EmployeeStatsDto {

    private BigDecimal averageSalary;
    private EmployeeResponseDto highestPaidEmployee;

    // Геттеры и сеттеры
    public BigDecimal getAverageSalary() {
        return averageSalary;
    }

    public void setAverageSalary(BigDecimal averageSalary) {
        this.averageSalary = averageSalary;
    }

    public EmployeeResponseDto getHighestPaidEmployee() {
        return highestPaidEmployee;
    }

    public void setHighestPaidEmployee(EmployeeResponseDto highestPaidEmployee) {
        this.highestPaidEmployee = highestPaidEmployee;
    }
}