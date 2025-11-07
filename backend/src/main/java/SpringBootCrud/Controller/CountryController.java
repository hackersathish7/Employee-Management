package SpringBootCrud.Controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import SpringBootCrud.Entity.Country;
import SpringBootCrud.Service.CountryService;

@RestController
@RequestMapping("/api/countries")
@CrossOrigin(origins = "http://localhost:4200")
public class CountryController {
	@Autowired
	private CountryService countryService;

	@GetMapping
	public List<Country> getAllCountries() {
		return countryService.getAllCountries();
	}
}