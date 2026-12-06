package persistence;

import domain.Competition;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
public class CompetitionCsvFileHandler {
    private final Path path;
    private final CompetitionCsvMapper mapper;

    public CompetitionCsvFileHandler(Path path, CompetitionCsvMapper mapper) {
        this.path = path;
        this.mapper = mapper;
    }
    public List<Competition> loadCompetitions() throws IOException{
        List<Competition> competitions = new ArrayList<>();
        if(!Files.exists(path)) {
            return competitions;
        }
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while((line = reader.readLine()) != null){
                if (!line.isBlank()) {
                    Competition competition = mapper.formCsv(line);
                    competitions.add(competition);
                }
            }
        }
        return competitions;
    }
    public void saveCompetitions(List<Competition> competitions) throws IOException {
        Files.createDirectories(path.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (Competition competition : competitions) {
                writer.write(mapper.toCsv(competition));
                writer.newLine();
            }
        }
    }
}
