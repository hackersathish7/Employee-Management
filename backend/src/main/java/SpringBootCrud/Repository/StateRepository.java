package SpringBootCrud.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import SpringBootCrud.Entity.State;

public interface StateRepository extends JpaRepository<State, Long> {
    List<State> findByCountry_Id(Long countryId);
}
