package sherpa;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import picocli.CommandLine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ConfigLoaderTest {
    @Test
    public void missingFileThrowsProperly(@TempDir Path dir) {
        assertThrows(NoSuchFileException.class, () -> ConfigLoader.load(dir.resolve("fake.yml")));
    }

    @Test
    public void configLoaderLoadsProperly(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("sherpa.yml");
        Files.writeString(file, """
            host: myserver.com
            user: deploy
            key: ~/.ssh/id_ed25519
            files:
              - local: .env
                remote: /srv/app/.env
            """);

        SherpaConfig config = ConfigLoader.load(file);

        assertEquals("myserver.com", config.host);
        assertEquals("deploy", config.user);
    }
}
