package in.createapi.api.service;

import in.createapi.api.model.Car;
import in.createapi.api.model.Person;
import in.createapi.api.repository.CarRepository;
import in.createapi.api.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    PersonRepository personRepository;

    @Autowired
    CarRepository carRepository;

    public ResponseEntity<?> updateAndSavePerson(Integer id,Person person){
    final Optional<Person> optionalPerson = personRepository.findById(id);
        if (optionalPerson.isEmpty()) {
        return ResponseEntity.badRequest().body("could not found any person");
    }
    Person updatePerson = optionalPerson.get();
        updatePerson.setName(person.getName());
        updatePerson.setAge(person.getAge());
        updatePerson.setPlace(person.getPlace());


    Person savedPerson = personRepository.save(updatePerson);
        return ResponseEntity.ok(savedPerson);
}

    public List<Car> getAllCarOwnedBy(Integer id){
        return  carRepository.findAllByOwnerId(id);
    }
}
