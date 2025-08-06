package in.createapi.api.controller;

import in.createapi.api.model.Person;
import in.createapi.api.repository.PersonRepository;
import in.createapi.api.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/person",produces = MediaType.APPLICATION_JSON_VALUE)
public class PersonController {

    @Autowired
    PersonRepository personRepository;

    @Autowired
    PersonService personService;

    @GetMapping("")
    List<Person> getPersons(@RequestParam(value = "name", required = false) String name) {
        if (name == null)
            return personRepository.findAll();

        return personRepository.findByNameIgnoreCase(name);
    }

    @GetMapping("/{id}")
    ResponseEntity findByPerson(@PathVariable("id") Integer id) {
        final Optional<Person> optionalPerson = personRepository.findById(id);
        if (optionalPerson.isPresent()) {
            return ResponseEntity.ok(optionalPerson.get());
        }
        return ResponseEntity.badRequest().body("user not found id: " + id);
    }

    @GetMapping("/{id}/cars")
    ResponseEntity getOwnerByCars(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(personService.getAllCarOwnedBy(id));
    }

    @PutMapping(value = "/{id}")
    ResponseEntity updateByPerson(@PathVariable("id") Integer id, @RequestBody Person person) {
        return personService.updateAndSavePerson(id, person);
    }

    @DeleteMapping(value = "/{id}")
    ResponseEntity deletePerson(@PathVariable("id") Integer id){
        personRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    ResponseEntity createPerson(@RequestBody Person person, UriComponentsBuilder uriComponentsBuilder){
        if(person.getOwnedCars()!=null)
            person.getOwnedCars().forEach(car -> car.setOwner(person));
       final Person newPerson = personRepository.save(person);
       final URI location = uriComponentsBuilder.path("/api/person/").buildAndExpand(newPerson.getId()).toUri();
       return ResponseEntity.created(location).body(newPerson);
    }
}