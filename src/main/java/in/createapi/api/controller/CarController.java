package in.createapi.api.controller;

import in.createapi.api.model.Car;
import in.createapi.api.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/api/cars",produces = MediaType.APPLICATION_JSON_VALUE)
public class CarController {
    @Autowired
    CarRepository carRepository;

    @GetMapping("")
    List<Car> getAllCar(@RequestParam(value = "name",required = false) String name){
        if(name==null)
            return carRepository.findAll();
        return carRepository.findByCarModelIgnoreCase(name);
    }


}
