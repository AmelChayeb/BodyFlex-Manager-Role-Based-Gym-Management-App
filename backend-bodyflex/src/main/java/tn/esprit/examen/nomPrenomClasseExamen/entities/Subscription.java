package tn.esprit.examen.nomPrenomClasseExamen.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Subscription implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idSubscription;

    String type;   // Monthly, Quarterly, Yearly
    Double price;
    LocalDate startDate;
    LocalDate endDate;
    Duration duration ;

    @Enumerated(EnumType.STRING)
    Status status; //

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    Member member;
}
