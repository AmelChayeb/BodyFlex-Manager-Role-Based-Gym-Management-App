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

    // Add subscription with member ID (optional)
    @PostMapping("add-with-member/{memberId}")
    public Subscription addSubscription(@RequestBody Subscription subscription,
                                        @PathVariable Long memberId) {
        return services.addSubscription(subscription, memberId);
    }
    // Simple add subscription (without member lookup)
    @PostMapping("addSubscriptionDetails")
    public Subscription addSubscriptionDetails(@RequestBody Subscription subscription) {
        return services.addSubscriptiondetails(subscription);
    }

    // Update subscription
    @PutMapping("updateSubscription")
    public Subscription updateSubscription(@RequestBody Subscription subscription) {
        return services.updateSubscription(subscription);
    }

        @DeleteMapping("deleteSubscription/{id}")
    public void deleteSubscription(@PathVariable Long id) {
        services.deleteSubscription(id);
    }
}
