package domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PaymentManager {

    private final List<Payment> payments = new ArrayList<>();

    // Metode til at registrere en betaling

    public boolean registerPayment(int memberId, int year, int amount, LocalDate paymentDate) {
        if (hasPaid(memberId, year)) {
            return false;
        }
        Payment payment = new Payment(memberId, year, amount, paymentDate);
        payments.add(payment);
        return true;
    }
    public void removePayment(int memberId, int year) {
        payments.removeIf(payment -> payment.getMemberId() == memberId
        && payment.getYear() == year);
    }

    // Betalingsfrist
    public LocalDate getDueDate(int year) {
        return LocalDate.of(year, 1, 1);
    }


    // metode til at returnere en liste over betalinger

    public List<Payment> getPayments() {
        return List.copyOf(payments);
    }
    public void addLoadedPayment(Payment payment) {
        payments.add(payment);
    }

    //Metode til at hente betalinger for et bestemt medlem

    public List<Payment> getPaymentsForMember(int memberId) {
        List<Payment> result = new ArrayList<>();
        for (Payment payment : payments) {
            if (payment.getMemberId() == memberId) {
                 result.add(payment);
            }
        }
        return result;
    }

    public boolean hasPaid(int memberId, int year) {
        List<Payment> memberPayments = getPaymentsForMember(memberId);
        for (Payment payment : memberPayments) {
            if (payment.getYear() == year) {
                return true;
            }
        }
        return false;
    }

    public boolean isInArrears(Member member, LocalDate today) {
        int year = today.getYear();
        LocalDate dueDate = getDueDate(year);
        LocalDate creationDate = member.getCreationDate();

        if (today.isBefore(creationDate)) {
            return false;
        }
        if (creationDate.isAfter(dueDate)) {
            dueDate = creationDate;
        }

        return today.isAfter(dueDate) && !hasPaid(member.getMemberID(), year);
    }

    // getter til medlemmer der har betalt
    public List<Member> getPaidMembers(List<Member> members, int year) {

        List<Member> paidMembers = new ArrayList<>();

        for (Member member : members) {
            if (hasPaid(member.getMemberID(), year)) {
                paidMembers.add(member);
            }
        }

        return paidMembers;
    }

    // getter til medlemmer der ikke har betalt
    public List<Member> getUnpaidMembers(List<Member> members, int year) {

        List<Member> unpaidMembers = new ArrayList<>();

        for (Member member : members) {
            if (!hasPaid(member.getMemberID(), year)) {
                unpaidMembers.add(member);
            }
        }

        return unpaidMembers;
    }

    // Metode til at beregne kontingent
    public int calculateFee(int age, MembershipStatus status) {

        if (status == MembershipStatus.PASSIVE) {
            return 500;
        }
        if (status == MembershipStatus.ACTIVE) {

            if (age < 18) {
                return 1000;
            }
            if (age > 60) {
                return 1200;
            }
        }
        return 1600;
    }

    // metode til at beregne den forventede total af kontingent
    public int calculateTotal(List<Member> members) {
        int total = 0;

        for (Member member : members) {
            int age = member.getAge();
            MembershipStatus status = member.getStatus();

            int fee = calculateFee(age, status);

            total += fee;
        }

        return total;
    }
    public List<Member> getMembersInArrears(List<Member> members, LocalDate today) {
        List<Member> membersInArrears = new ArrayList<>();

        for (Member member : members) {
            if (isInArrears(member, today)) {
                membersInArrears.add(member);
            }
        }

        return membersInArrears;
    }

}
