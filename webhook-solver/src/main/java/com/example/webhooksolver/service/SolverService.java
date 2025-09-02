package com.example.webhooksolver.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SolverService {
    private final Logger log = LoggerFactory.getLogger(SolverService.class);

    /**
     * Solve the SQL problem based on the extracted text from PDF
     */
    public String solveFromText(String extractedText, int questionNumber, int lastTwoDigits) {
        log.info("Solving question {} for regNo ending with: {}", questionNumber, lastTwoDigits);
        
        if (questionNumber == 1) {
            return solveQuestion1();
        } else if (questionNumber == 2) {
            return solveQuestion2();
        }
        
        return "SELECT 'Unknown question number';";
    }

    /**
     * Solution for Question 1: Highest salary not on 1st day of month
     */
    private String solveQuestion1() {
        String sqlQuery = "SELECT " +
            "    p.AMOUNT AS SALARY, " +
            "    CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) AS NAME, " +
            "    TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) AS AGE, " +
            "    d.DEPARTMENT_NAME " +
            "FROM " +
            "    PAYMENTS p " +
            "JOIN " +
            "    EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
            "JOIN " +
            "    DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
            "WHERE " +
            "    DAY(p.PAYMENT_TIME) != 1 " +
            "ORDER BY " +
            "    p.AMOUNT DESC " +
            "LIMIT 1;";
        
        log.info("Generated SQL for Question 1: {}", sqlQuery);
        return sqlQuery;
    }

    /**
     * Solution for Question 2: Count younger employees in same department
     */
    private String solveQuestion2() {
        String sqlQuery = "SELECT " +
            "    e1.EMP_ID, " +
            "    e1.FIRST_NAME, " +
            "    e1.LAST_NAME, " +
            "    d.DEPARTMENT_NAME, " +
            "    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT " +
            "FROM " +
            "    EMPLOYEE e1 " +
            "JOIN " +
            "    DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID " +
            "LEFT JOIN " +
            "    EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT " +
            "              AND e2.DOB > e1.DOB " +  // e2 is younger than e1
            "GROUP BY " +
            "    e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME " +
            "ORDER BY " +
            "    e1.EMP_ID DESC;";
        
        log.info("Generated SQL for Question 2: {}", sqlQuery);
        return sqlQuery;
    }

    /**
     * Alternative solution for Question 2 using correlated subquery
     */
    private String solveQuestion2Alternative() {
        String sqlQuery = "SELECT " +
            "    e.EMP_ID, " +
            "    e.FIRST_NAME, " +
            "    e.LAST_NAME, " +
            "    d.DEPARTMENT_NAME, " +
            "    (SELECT COUNT(*) " +
            "     FROM EMPLOYEE e2 " +
            "     WHERE e2.DEPARTMENT = e.DEPARTMENT " +
            "       AND e2.DOB > e.DOB) AS YOUNGER_EMPLOYEES_COUNT " +
            "FROM " +
            "    EMPLOYEE e " +
            "JOIN " +
            "    DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
            "ORDER BY " +
            "    e.EMP_ID DESC;";
        
        return sqlQuery;
    }
}