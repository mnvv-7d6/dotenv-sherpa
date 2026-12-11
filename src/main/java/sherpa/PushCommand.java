package sherpa;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;
import picocli.CommandLine.Command;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.Callable;

@Command(name = "push", mixinStandardHelpOptions = true, description = "Upload tracked files to the server")
public class PushCommand implements Callable<Integer> {
    @Override
    public Integer call() {
        try (SSHClient sshClient = new SSHClient()) {
            SherpaConfig config = ConfigLoader.load(Path.of("sherpa.yml"));

            //SSHJ
            sshClient.loadKnownHosts();
            sshClient.connect(config.host);
            sshClient.authPublickey(config.user);

            //SFTP
            try (SFTPClient sftpClient = sshClient.newSFTPClient()) {
                for (TrackedFile file : config.files) {
                    sftpClient.put(file.local, file.remote);
                    System.out.println("Pushed " + file.local + " -> " + config.host + ":" + file.remote);
                }

            }
            return 0;

        } catch (IOException e) {
            System.err.println("push failed: " + e.getMessage());
            return 1;
        }
    }
}
