import java.io.File;
import java.util.concurrent.TimeUnit;

/**
 * Java-Agent für Server-Hoster ohne Shell in der Startzeile (z.B. Kinetic).
 * Läuft vor der Main-Klasse von server.jar: startet packwiz-installer-bootstrap.jar
 * als eigenen Prozess, wartet darauf und lässt dann den Server starten.
 *
 * Aufruf: java <Hoster-Flags> -javaagent:packwiz-agent.jar=<URL zu pack.toml> -jar server.jar
 *
 * Schlägt packwiz fehl oder dauert es länger als 15 Minuten, startet der Server
 * trotzdem mit dem Stand, der schon da ist (wie ";" in der Startzeile am Heimserver).
 */
public class PackwizAgent {
    public static void premain(String args) {
        if (args == null || args.isBlank()) {
            System.err.println("[packwiz-agent] Keine Pack-URL angegeben, packwiz wird übersprungen.");
            return;
        }
        String javaBin = ProcessHandle.current().info().command()
                .orElse(System.getProperty("java.home") + File.separator + "bin" + File.separator + "java");
        ProcessBuilder pb = new ProcessBuilder(javaBin, "-jar", "packwiz-installer-bootstrap.jar",
                "-g", "-s", "server", args.trim());
        pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        System.out.println("[packwiz-agent] Gleiche Pack ab: " + args.trim());
        try {
            Process p = pb.start();
            if (!p.waitFor(15, TimeUnit.MINUTES)) {
                p.destroyForcibly();
                System.err.println("[packwiz-agent] packwiz nach 15 Minuten abgebrochen, Server startet mit altem Stand.");
                return;
            }
            System.out.println("[packwiz-agent] packwiz fertig (Exit-Code " + p.exitValue() + "), Server startet.");
        } catch (Exception e) {
            System.err.println("[packwiz-agent] packwiz fehlgeschlagen, Server startet mit altem Stand: " + e);
        }
    }
}
