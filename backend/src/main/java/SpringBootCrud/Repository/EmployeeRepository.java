package SpringBootCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import SpringBootCrud.Entity.Employee;



public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
