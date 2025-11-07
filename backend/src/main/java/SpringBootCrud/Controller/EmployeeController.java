package SpringBootCrud.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import SpringBootCrud.Entity.City;
import SpringBootCrud.Entity.Country;
import SpringBootCrud.Entity.Employee;
import SpringBootCrud.Entity.State;
import SpringBootCrud.Repository.CityRepository;
import SpringBootCrud.Repository.CountryRepository;
import SpringBootCrud.Repository.EmployeeRepository;
import SpringBootCrud.Repository.StateRepository;
import SpringBootCrud.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:4200")
public class EmployeeController {
	
	
	
	@Autowired
	private EmployeeService employeeService;
	 @Autowired
	    private EmployeeRepository employeeRepository;

	    @Autowired
	    private CountryRepository countryRepository;

	    @Autowired
	    private StateRepository stateRepository;
	    
	    @Autowired
	    private CityRepository cityRepository;

    
	    @PostMapping("/employees")
	    public Employee saveEmployee(@RequestBody Employee employee) {
	        Country country = countryRepository.findById(employee.getCountryId())
	                .orElseThrow(() -> new RuntimeException("Country not found"));

	        State state = stateRepository.findById(employee.getStateId())
	                .orElseThrow(() -> new RuntimeException("State not found"));

	        City city = cityRepository.findById(employee.getCityId())
	                .orElseThrow(() -> new RuntimeException("City not found"));

	        employee.setCountryName(country.getName());
	        employee.setStateName(state.getName());
	        employee.setCityName(city.getName());

	        return employeeRepository.save(employee);
	    }
	    
	    
	    @PutMapping("/{id}")
	    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
	        Employee employee = employeeRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        // update fields
	        employee.setName(employeeDetails.getName());
	        employee.setEmail(employeeDetails.getEmail());
	        employee.setGender(employeeDetails.getGender());
	        employee.setDob(employeeDetails.getDob());
	        employee.setCountryId(employeeDetails.getCountryId());
	        employee.setStateId(employeeDetails.getStateId());
	        employee.setCityId(employeeDetails.getCityId());
	        employee.setCountryName(employeeDetails.getCountryName());
	        employee.setStateName(employeeDetails.getStateName());
	        employee.setCityName(employeeDetails.getCityName());

	        Employee updatedEmployee = employeeRepository.save(employee);
	        return ResponseEntity.ok(updatedEmployee);
	    }


	    
	    @GetMapping("/{id}")
	    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
	        Employee employee = employeeRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));
	        return ResponseEntity.ok(employee);
	    }

   
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }

    }
