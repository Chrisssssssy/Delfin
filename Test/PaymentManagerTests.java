import domain.Member;
import domain.MembershipStatus;
import domain.PaymentManager;
import domain.SwimmerType;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentManagerTests {

    @Test
    void testFeeCalculatorActiveMemberAge17() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(17, MembershipStatus.ACTIVE);

        //Assert
        assertEquals(1000, result);
    }

    @Test
    void testFeeCalculatorActiveMemberAge18() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(18, MembershipStatus.ACTIVE);

        //Assert
        assertEquals(1600, result);

    }

    @Test
    void testFeeCalculatorActiveMemberAge60() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(60, MembershipStatus.ACTIVE);

        //Assert
        assertEquals(1600, result);
    }
    @Test
    void testFeeCalculatorActiveMemberAge61() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(61, MembershipStatus.ACTIVE);

        //Assert
        assertEquals(1200, result);
    }
    @Test
    void testFeeCalculatorPassiveMemberAge44() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(44, MembershipStatus.PASSIVE);

        //Assert
        assertEquals(500, result);
    }
    @Test
    void testFeeCalculatorPassiveMemberAge16() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        //Act
        int result = calculator.calculateFee(16, MembershipStatus.PASSIVE);

        //Assert
        assertEquals(500, result);
    }
    @Test
    void testCalculateTotalWithThreeMembers() {
        //Arrange
        PaymentManager calculator = new PaymentManager();
        Member member1 = new Member("Hans", LocalDate.now().minusYears(17), 13, SwimmerType.MOTIONIST, MembershipStatus.ACTIVE, LocalDate.now());
        Member member2 = new Member("Kirsten", LocalDate.now().minusYears(35), 11, SwimmerType.MOTIONIST, MembershipStatus.ACTIVE, LocalDate.now());
        Member member3 = new Member("Niels", LocalDate.now().minusYears(70), 12, SwimmerType.KONKURRENCE, MembershipStatus.PASSIVE, LocalDate.now());

        List<Member> members = new ArrayList<>(List.of(member1, member2, member3));

        //Act
        int result = calculator.calculateTotal(members);

        //Assert
        assertEquals(3100, result);
    }
    @Test
    void testCalculateTotalWithNoMembers() {
        //Arrange
        PaymentManager calculator = new PaymentManager();

        List<Member> members = new ArrayList<>(List.of());

        //Act
        int result = calculator.calculateTotal(members);

        //Assert
        assertEquals(0, result);
    }
    @Test
    void testRegisterPayment() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();
        LocalDate paymentDate = LocalDate.of(2026, 12, 3);

        //Act
        boolean result = paymentManager.registerPayment(1,2026,1600, paymentDate);

        //Assert
        assertTrue(result);
        assertEquals(1, paymentManager.getPayments().size());

    }
    @Test
    void testRegisterDuplicatePayment() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();
        LocalDate paymentDate = LocalDate.of(2026,12,3);

        paymentManager.registerPayment(1,2026,1600, paymentDate);

        //Act
        boolean result = paymentManager.registerPayment(1,2026,1600, paymentDate);

        //Assert
        assertFalse(result);
        assertEquals(1,paymentManager.getPayments().size());

    }
    @Test
    void testRegisterPaymentForDifferentYear() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        paymentManager.registerPayment(1,2026,1600,
                LocalDate.of(2026,1,1));

        //Act
        boolean result = paymentManager.registerPayment(1,2027,1600,
                LocalDate.of(2027,1,1));

        //Assert
        assertTrue(result);
        assertEquals(2, paymentManager.getPayments().size());

    }
    @Test
    void testHasPaidWhenPaymentExists() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        paymentManager.registerPayment(1,2026,1600,
                LocalDate.of(2026,1,1));

        //Act
        boolean result = paymentManager.hasPaid(1, 2026);

        //Assert
        assertTrue(result);

    }
    @Test
    void testHasPaidWhenNoPaymentsExists() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        //Act
        boolean result = paymentManager.hasPaid(1, 2026);

        //Assert
        assertFalse(result);

    }
    @Test
    void testHasPaidForDifferentYear() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        paymentManager.registerPayment(1,2025,1600,
                LocalDate.of(2025,1,1));

        //Act
        boolean result = paymentManager.hasPaid(1,2026);

        //Assert
        assertFalse(result);
    }
    @Test
    void testHasPaidForDifferentMember() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        paymentManager.registerPayment(1,2026, 1600,
                LocalDate.of(2026,1,1));

        //Act
        boolean result = paymentManager.hasPaid(2, 2026);

        //Assert
        assertFalse(result);

    }
    @Test
    void testRemovedPayment() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        paymentManager.registerPayment(1,2026, 1600,
                LocalDate.of(2026,1,1));

        //act
        paymentManager.removePayment(1, 2026);

        //assert
        assertEquals(0, paymentManager.getPayments().size());
        assertFalse(paymentManager.hasPaid(1, 2026));

    }
    @Test
    void testGetDueDate() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();

        //act
        LocalDate result = paymentManager.getDueDate(2026);

        //assert
        assertEquals(LocalDate.of(2026,1,1), result);

    }
    @Test
    void testIsInArrearsAfterDueDate() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2025,1,2));
        LocalDate today = LocalDate.of(2026,1,2);

        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertTrue(result);

    }
    @Test
    void testIsNotInArrearsOnDueDate() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2025,1,2));
        LocalDate today = LocalDate.of(2026,1,1);

        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertFalse(result);
    }
    @Test
    void testIsNotInArrearsWhenPaid() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2025,1,2));
        LocalDate today = LocalDate.of(2026,1,2);
        paymentManager.registerPayment(member.getMemberID(), 2026, 1600, LocalDate.of(2026, 1, 1));

        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertFalse(result);

    }
    @Test
    void testIsNotInArrearsBeforeJoining() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2026,6,1));
        LocalDate today = LocalDate.of(2026,5,31);


        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertFalse(result);

    }
    @Test
    void testIsNotInArrearsOnCreationDate() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2026,6,1));
        LocalDate today = LocalDate.of(2026,6,1);


        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertFalse(result);

    }
    @Test
    void testIsNotInArrearsAfterCreationDate() {
        //arrange
        PaymentManager paymentManager = new PaymentManager();
        Member member = new Member("Peter", LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE, LocalDate.of(2026,6,1));
        LocalDate today = LocalDate.of(2026,6,2);


        //act
        boolean result = paymentManager.isInArrears(member, today);

        //assert
        assertTrue(result);

    }
    @Test
    void testGetMemberInArrears() {
        //Arrange
        PaymentManager paymentManager = new PaymentManager();

        Member member1 = new Member("Peter",LocalDate.of(2000,5,15),1,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE,LocalDate.of(2025,6,1));
        Member member2 = new Member("Hans",LocalDate.of(2008,5,15),2,SwimmerType.MOTIONIST,
                MembershipStatus.ACTIVE,LocalDate.of(2025,6,1));
        Member member3 = new Member("Lars",LocalDate.of(1960,5,15),3,SwimmerType.MOTIONIST,
                MembershipStatus.PASSIVE,LocalDate.of(2025,6,1));

        List<Member> members = List.of(member1,member2,member3);

        paymentManager.registerPayment(1,2026,1600,
                LocalDate.of(2026,1,1));

        LocalDate today = LocalDate.of(2026,1,2);

        //act
        List<Member> result = paymentManager.getMembersInArrears(members,today);

        //assert
        assertEquals(2,result.size());
        assertTrue(result.contains(member2));
        assertTrue(result.contains(member3));
        assertFalse(result.contains(member1));
    }

}