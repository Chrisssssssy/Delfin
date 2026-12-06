import domain.Payment;
import org.junit.jupiter.api.Test;
import persistence.PaymentCsvMapper;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentCsvMapperTest {

    @Test
    void testToCsv() {
        //arrange
        PaymentCsvMapper mapper = new PaymentCsvMapper();

        Payment payment = new Payment(1,2026,1600,
                LocalDate.of(2026,1,1));

        //act
        String result = mapper.toCsv(payment);

        //assert
        assertEquals("1,2026,1600,2026-01-01",result);

    }
    @Test
    void testFromCsv() {
        //arrange
        PaymentCsvMapper mapper = new PaymentCsvMapper();

        String csvLine = "1,2026,1600,2026-01-01";

        //act
        Payment result = mapper.fromCsv(csvLine);

        //assert
        assertEquals(1,result.getMemberId());
        assertEquals(2026,result.getYear());
        assertEquals(1600,result.getAmount());
        assertEquals(LocalDate.of(2026,1,1),
                result.getPaymentDate());

    }

}
