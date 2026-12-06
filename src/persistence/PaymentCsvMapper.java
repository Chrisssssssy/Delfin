package persistence;

import domain.Payment;

import java.time.LocalDate;

public class PaymentCsvMapper {

    private final String delimiter = ",";

    public Payment fromCsv(String line) {
        String[] fields = line.split(delimiter, -1);
        int memberId = Integer.parseInt(fields[0]);
        int year = Integer.parseInt(fields[1]);
        int amount = Integer.parseInt(fields[2]);
        LocalDate paymentDate = LocalDate.parse(fields[3]);

        return new Payment(memberId, year, amount, paymentDate);
    }
    public String toCsv(Payment payment) {
       return payment.getMemberId() + delimiter +
        payment.getYear() + delimiter +
        payment.getAmount() + delimiter +
        payment.getPaymentDate();

    }
}

