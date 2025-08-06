package in.createapi.api.model;



import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private int age;
    private String place;
    @OneToMany(mappedBy = "owner",cascade = CascadeType.ALL)
    List<Car> ownedCars; // owned_cars_id


}
