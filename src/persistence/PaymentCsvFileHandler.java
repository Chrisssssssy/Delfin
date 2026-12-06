package persistence;

import domain.Payment;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class PaymentCsvFileHandler {
    private final Path path;
    private final PaymentCsvMapper mapper;

    public PaymentCsvFileHandler(Path path, PaymentCsvMapper mapper) {
        this.path = path;
        this.mapper = mapper;
    }

    public List<Payment> loadPayments() throws IOException {
        List<Payment> payments = new ArrayList<>();

        if (!Files.exists(path)) {
            return payments;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    Payment payment = mapper.fromCsv(line);
                    payments.add(payment);
                }
            }
        }
        return payments;
    }
    public void savePayments(List<Payment> payments) throws IOException {
        Files.createDirectories(path.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Payment payment : payments) {
                writer.write(mapper.toCsv(payment));
                writer.newLine();
            }
        }
    }

}
