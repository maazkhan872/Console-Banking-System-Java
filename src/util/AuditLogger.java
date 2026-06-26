package util;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public final class AuditLogger {

    private static final String FILE_NAME =
            "audit.log";

    private AuditLogger() {
    }

    public static void log(String activity) {

        try (FileWriter writer =
                     new FileWriter(FILE_NAME, true)) {

            writer.write(
                    LocalDateTime.now()
                            + " | "
                            + activity
                            + System.lineSeparator()
            );

        } catch (IOException exception) {

            System.out.println(
                    "Unable To Write Audit Log."
            );
        }
    }
}