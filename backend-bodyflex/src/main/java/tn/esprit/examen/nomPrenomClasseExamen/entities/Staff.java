package tn.esprit.examen.nomPrenomClasseExamen.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
;
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Staff implements Serializable  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idStaff;

    String firstName;
    String lastName;
    String position;   // Coach, Lifeguard, Receptionist
    Double salary;
    String phoneNumber;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
     User user;
}