package SpringBootCrud.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import SpringBootCrud.Repository.CityRepository;

import java.util.*;

@RestController
@RequestMapping("/api/cities")
@CrossOrigin(origins = "http://localhost:4200")
public class CityController {

    @Autowired
    private CityRepository cityRepository;
    
    

    @GetMapping("/by-state/{stateId}")
    public List<Map<String, Object>> getCitiesByState(@PathVariable Long stateId) {
        List<Object[]> rows = cityRepository.findCitiesByStateId(stateId);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Object[] row : rows) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", row[0]);
            map.put("name", row[1]);
            result.add(map);
        }

        return result;
    }
}

