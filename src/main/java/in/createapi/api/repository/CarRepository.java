package in.createapi.api.repository;

import in.createapi.api.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car,Integer> {
  List<Car> findByCarModelIgnoreCase(String name);
  List<Car> findAllByOwnerId(Integer id);
}

