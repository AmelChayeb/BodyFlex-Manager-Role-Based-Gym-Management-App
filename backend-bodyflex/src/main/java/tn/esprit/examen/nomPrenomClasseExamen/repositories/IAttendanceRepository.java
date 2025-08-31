package tn.esprit.examen.nomPrenomClasseExamen.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Attendance;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Member;
import tn.esprit.examen.nomPrenomClasseExamen.entities.User;

import java.util.List;

public interface IAttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByMember(Member member);
}
