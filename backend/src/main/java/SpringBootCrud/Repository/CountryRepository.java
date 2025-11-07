package SpringBootCrud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import SpringBootCrud.Entity.Country;

public interface CountryRepository extends JpaRepository<Country, Long> {}
