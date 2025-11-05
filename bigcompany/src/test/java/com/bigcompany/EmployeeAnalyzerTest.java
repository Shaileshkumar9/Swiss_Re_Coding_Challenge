package com.bigcompany;

import com.bigcompany.model.Employee;
import com.bigcompany.service.AnalyzerService;
import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class EmployeeAnalyzerTest {

    @Test
    public void testUnderOverPaid() {
        Employee m = new Employee(1, "A", "Manager", 100, null);
        Employee s1 = new Employee(2, "B", "Sub", 50, 1);
        Employee s2 = new Employee(3, "C", "Sub", 60, 1);
        m.getSubordinates().addAll(Arrays.asList(s1, s2));

        AnalyzerService analyzer = new AnalyzerService();

        List<String> under = analyzer.findUnderpaidManagers(List.of(m));
        assertTrue(under.isEmpty()); // should be within range

        m = new Employee(1, "A", "Manager", 60, null);
        m.getSubordinates().addAll(Arrays.asList(s1, s2));
        under = analyzer.findUnderpaidManagers(List.of(m));
        assertFalse(under.isEmpty());
    }
}
