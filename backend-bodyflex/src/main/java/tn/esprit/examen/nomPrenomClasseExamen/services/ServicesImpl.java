package tn.esprit.examen.nomPrenomClasseExamen.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;
import tn.esprit.examen.nomPrenomClasseExamen.repositories.*;

import java.util.List;
@Service
@RequiredArgsConstructor
@Slf4j
public class ServicesImpl implements IServices {
    private final IMemberRepository memberRepository;
    private final ISubscriptionRepository subscriptionRepository;
    private final IAttendanceRepository attendanceRepository;
    private final IStaffRepository staffRepository;
    private final IUserRepository userRepository;

    // ----------------- Member -----------------
    @Override
    public Member addMember(Member member) {
        log.info("Adding member: {}", member.getFirstName());
        return memberRepository.save(member);
    }
    @Override
    public Member updateMember(Member member) {
        log.info("Updating member: {}", member.getIdMember());
        return memberRepository.save(member);
    }

    @Override
    public void deleteMember(Long idMember) {
        log.info("Deleting member: {}", idMember);
        memberRepository.deleteById(idMember);
    }

    @Override
    public Member getMemberById(Long idMember) {
        return memberRepository.findById(idMember).orElse(null);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // ----------------- Subscription -----------------
    @Override
    public Subscription addSubscription(Subscription subscription, Long memberId) {
        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return null;
        subscription.setMember(member);
        log.info("Adding subscription for member: {}", member.getFirstName());
        return subscriptionRepository.save(subscription);
    }
    @Override
    public Subscription addSubscriptiondetails(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }


    @Override
    public Subscription updateSubscription(Subscription subscription) {
        return subscriptionRepository.save(subscription);
    }

    @Override
    public void deleteSubscription(Long idSubscription) {
        subscriptionRepository.deleteById(idSubscription);
    }

    @Override
    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    // ----------------- Attendance -----------------
    @Override
    public Attendance addAttendance(Attendance attendance, Long memberId) {
        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return null;
        attendance.setMember(member);
        log.info("Marking attendance for member: {}", member.getFirstName());
        return attendanceRepository.save(attendance);
    }

    @Override
    public List<Attendance> getAttendanceByMember(Long memberId) {
        Member member = memberRepository.findById(memberId).orElse(null);
        if (member == null) return List.of();
        return attendanceRepository.findByMember(member);
    }
    @Override
    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    // ----------------- Staff -----------------
    @Override
    public Staff addStaff(Staff staff) {
        log.info("Adding staff: {}", staff.getFirstName());
        return staffRepository.save(staff);
    }

    @Override
    public Staff updateStaff(Staff staff) {
        return staffRepository.save(staff);
    }

    @Override
    public void deleteStaff(Long idStaff) {
        staffRepository.deleteById(idStaff);
    }

    @Override
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }
    @Override
    public Staff getStaffById(Long id) {
        return staffRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Staff not found with id: " + id));
    }
 //--------User----------------
 @Override
 public User addUser(User user) {
     return userRepository.save(user);
 }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setUsername(user.getUsername());
        existing.setPassword(user.getPassword());
        existing.setRole(user.getRole());

        return userRepository.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }


    // ----------------- Scheduled Task -----------------
   /* @Scheduled(fixedDelay = 86400000)
    @Override
    public void notifyExpiringSubscriptions() {
        List<Member> members = memberRepository.findAll();
        for (Member m : members) {
            for (Subscription s : m.getSubscriptions()) {
                if (s.getEndDate().isBefore(LocalDate.now().plusDays(5)) &&
                        s.getStatus().equalsIgnoreCase("Active")) {
                    log.info("Subscription about to expire for member: {}", m.getFirstName());
                    // Add notification/email logic here
                }
            }
        }
    }*/
}