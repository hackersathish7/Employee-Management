package SpringBootCrud.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import SpringBootCrud.Entity.State;
import SpringBootCrud.Service.StateService;

@RestController
@RequestMapping("/api/states")
@CrossOrigin(origins = "http://localhost:4200")
public class StateController {
	@Autowired
	private StateService stateService;

	@GetMapping("/{countryId}")
	public List<State> getStatesByCountry(@PathVariable Long countryId) {
		return stateService.getStatesByCountry(countryId);
	}
}