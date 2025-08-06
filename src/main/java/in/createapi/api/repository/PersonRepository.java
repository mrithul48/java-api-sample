package in.createapi.api.repository;


import in.createapi.api.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person,Integer> {
List<Person> findByNameIgnoreCase(String name);

}
