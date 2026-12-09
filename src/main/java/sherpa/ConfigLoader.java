package sherpa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;

public class ConfigLoader {

    private static final Logger log = LoggerFactory.getLogger(ConfigLoader.class);

    static SherpaConfig load(Path path) throws IOException{
        Yaml yaml = new Yaml(new Constructor(SherpaConfig.class, new LoaderOptions()));

        try (Reader reader = Files.newBufferedReader(path)) {
            SherpaConfig sherpaConfig = yaml.load(reader);
            if (sherpaConfig == null) {
                throw new IOException((path + " is empty"));
            }
            return sherpaConfig;
        }

    }
}
