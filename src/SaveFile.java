import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/** Saves and reads the chat transcript for one game. */
public class SaveFile {
    private final Path file;
    private final PrintWriter printWriter;

    public SaveFile(String fileName) {
        Path directory = Path.of("saves");
        file = directory.resolve(fileName + ".txt");
        try {
            Files.createDirectories(directory);
            printWriter = new PrintWriter(Files.newBufferedWriter(
                    file, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND), true);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not open the game transcript.", e);
        }
    }

    public synchronized String read() {
        try {
            return "S-----O-----H\n" + Files.readString(file, StandardCharsets.UTF_8) + "E-----O-----H";
        } catch (IOException e) {
            return "The game transcript could not be read.";
        }
    }

    public synchronized void write(String msg) {
        printWriter.println(msg);
    }

    public synchronized void close() {
        printWriter.close();
    }
}
