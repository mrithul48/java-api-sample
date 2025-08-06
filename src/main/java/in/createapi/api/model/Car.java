package in.createapi.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@ToString
public class Car {

    @Id
    @GeneratedValue
   private int id;
   private String carModel;

   @ManyToOne
   @JoinColumn(name = "owner_id")
   @JsonIgnore
   private Person owner;

}
