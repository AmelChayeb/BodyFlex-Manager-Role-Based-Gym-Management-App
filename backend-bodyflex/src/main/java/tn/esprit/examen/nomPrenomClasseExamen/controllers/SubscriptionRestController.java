package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.Subscription;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/subscriptions")
public class SubscriptionRestController {

    private final IServices services;

    @GetMapping("getall-subscriptions")
    public List<Subscription> getAllSubscriptions() {
        return services.getAllSubscriptions();
    }



        @DeleteMapping("delete/{id}")
    public void deleteSubscription(@PathVariable Long id) {
        services.deleteSubscription(id);
    }
}
