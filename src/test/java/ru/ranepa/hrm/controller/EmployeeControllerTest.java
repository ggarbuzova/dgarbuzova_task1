package ru.ranepa.hrm.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import ru.ranepa.hrm.HrmApplication;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = HrmApplication.class)
class EmployeeControllerTest {

    @Test
    void contextLoads() {
        assertTrue(true, "Spring context loaded successfully");
    }
}