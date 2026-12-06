package domain;

import java.time.LocalDate;

public class Payment {

    private int memberId;
    private int year;
    private int amount;
    private LocalDate paymentDate;

    //Constructor
    public Payment(int memberId, int year, int amount, LocalDate paymentDate) {
        this.memberId = memberId;
        this.year = year;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    //Getters
      public int getMemberId() {
        return memberId;
    }
    public int getYear() {
        return year;
    }
    public int getAmount() {
        return amount;
    }
    public LocalDate getPaymentDate() {
        return paymentDate;
    }

}
