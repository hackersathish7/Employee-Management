package SpringBootCrud.Service;



import java.util.List;
import java.util.Optional;

import SpringBootCrud.Entity.Employee;

public interface EmployeeService {
    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    void deleteEmployee(Long id);

}

