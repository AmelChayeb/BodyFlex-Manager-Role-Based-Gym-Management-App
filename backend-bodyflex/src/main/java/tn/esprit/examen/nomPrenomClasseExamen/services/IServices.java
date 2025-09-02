package tn.esprit.examen.nomPrenomClasseExamen.services;

import org.springframework.scheduling.annotation.Scheduled;
import tn.esprit.examen.nomPrenomClasseExamen.entities.*;

import java.util.List;

public interface IServices {
    // ----------------- Member -----------------
    Member addMember(Member member);

    Member updateMember(Member member);

    void deleteMember(Long idMember);

    Member getMemberById(Long idMember);

    List<Member> getAllMembers();

    // ----------------- Subscription -----------------
    Subscription addSubscription(Subscription subscription, Long memberId);

    Subscription addSubscriptiondetails(Subscription subscription);

    Subscription updateSubscription(Subscription subscription);

    void deleteSubscription(Long idSubscription);

    List<Subscription> getAllSubscriptions();

    // ----------------- Attendance -----------------
    Attendance addAttendance(Attendance attendance, Long memberId);

    List<Attendance> getAttendanceByMember(Long memberId);

    // ----------------- Staff -----------------
    Staff addStaff(Staff staff);

    Staff updateStaff(Staff staff);

    void deleteStaff(Long idStaff);

    List<Staff> getAllStaff();

    Staff getStaffById(Long id);

    List<Attendance> getAllAttendance();
//------------------------User-----------------------
    User addUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    User updateUser(Long id, User user);
    void deleteUser(Long id);




    // ----------------- Scheduled Task -----------------
//    @Scheduled(fixedDelay = 86400000) // runs every 24h
  //  void notifyExpiringSubscriptions();
}
