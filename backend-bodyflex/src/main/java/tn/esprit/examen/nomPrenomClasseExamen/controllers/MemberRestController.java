package tn.esprit.examen.nomPrenomClasseExamen.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/member")
@RequiredArgsConstructor
public class MemberRestController {

    private final IServices services;

        // ----------------- CRUD -----------------
        @PostMapping("/add-member")
        public Member addMember(@RequestBody Member member) {
            return services.addMember(member);
        }

        @PutMapping("/update-member")
        public Member updateMember(@RequestBody Member member) {
            return services.updateMember(member);
        }

        @DeleteMapping("/delete-member/{id}")
        public void deleteMember(@PathVariable("id") Long idMember) {
            services.deleteMember(idMember);
        }

        @GetMapping("/get-member-byId/{id}")
        public Member getMember(@PathVariable("id") Long idMember) {
            return services.getMemberById(idMember);
        }

        @GetMapping("/getall-members")
        public List<Member> getAllMembers() {
            return services.getAllMembers();
        }

        // ----------------- Subscriptions -----------------
        @PostMapping("/{id}/add-subscriptiontomember")
        public Subscription addSubscription(
                @PathVariable("id") Long memberId,
                @RequestBody Subscription subscription) {
            return services.addSubscription(subscription, memberId);
        }

    @GetMapping("/{id}/get-subscriptions")
        public List<Subscription> getSubscriptions(@PathVariable("id") Long memberId) {
        return services.getAllSubscriptions().stream()
                .filter(s -> s.getMember() != null && memberId.equals(s.getMember().getIdMember()))
                .toList();
    }


    }
