package SpringBootCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import SpringBootCrud.Entity.City;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Long> {

    @Query(value = "SELECT c.id, c.name FROM cities c WHERE c.state_id = :stateId", nativeQuery = true)
    List<Object[]> findCitiesByStateId(Long stateId);
}
