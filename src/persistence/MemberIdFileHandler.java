package persistence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MemberIdFileHandler {
    private final Path path;

    public MemberIdFileHandler(Path path) {
        this.path = path;
    }
    public int loadNextMemberID() throws IOException {
        if (!Files.exists(path)) {
            return 1;
        }
        String content = Files.readString(path);

        return Integer.parseInt(content.trim());
    }
    public void saveNextMemberID(int nextMemberID) throws IOException {
        Files.createDirectories(path.getParent());
        String content = String.valueOf(nextMemberID);
        Files.writeString(path, content);
    }

}
