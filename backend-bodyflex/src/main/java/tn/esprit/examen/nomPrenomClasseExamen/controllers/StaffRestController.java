package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

import java.time.LocalDate;
import java.util.List;
@RestController
@RequestMapping("/staff")
@RequiredArgsConstructor
public class StaffRestController {
    private final IServices services;
    @PostMapping("/add-staff")
    public Staff addStaff(@RequestBody Staff staff) {
        return services.addStaff(staff);
    }

    @GetMapping("/all-staff")
    public List<Staff> getAllStaff() {
        return services.getAllStaff();
    }

    @GetMapping("/getstaff-byid/{id}")
    public Staff getStaffById(@PathVariable Long id) {
        return services.getStaffById(id);
    }

    @PutMapping("/update")
    public Staff updateStaff(@RequestBody Staff staff) {
        return services.updateStaff(staff);
    }

    @DeleteMapping("/delete-staff/{id}")
    public void deleteStaff(@PathVariable Long id) {
        services.deleteStaff(id);
    }
}

