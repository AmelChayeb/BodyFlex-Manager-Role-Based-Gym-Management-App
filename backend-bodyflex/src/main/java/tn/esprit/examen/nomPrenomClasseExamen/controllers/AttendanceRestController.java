package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Attendance;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/attendance")
public class AttendanceRestController {

    private final IServices services;

    @GetMapping("/all")
    public List<Attendance> getAllAttendance() {
        return services.getAllAttendance();
    }
    @GetMapping("/member/{memberId}")
    public List<Attendance> getAttendanceByMember(@PathVariable Long memberId) {
        return services.getAttendanceByMember(memberId);
    }
    @PostMapping("/member/{memberId}/add")
    public Attendance addAttendance(
            @PathVariable Long memberId,
            @RequestBody Attendance attendance) {
        return services.addAttendance(attendance, memberId);
    }
}

