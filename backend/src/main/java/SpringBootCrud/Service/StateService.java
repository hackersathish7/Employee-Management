package SpringBootCrud.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import SpringBootCrud.Entity.State;
import SpringBootCrud.Repository.StateRepository;

@Service
public class StateService {
	@Autowired
	private StateRepository stateRepository;

	public List<State> getStatesByCountry(Long countryId) {
		return stateRepository.findByCountry_Id(countryId);
	}
}