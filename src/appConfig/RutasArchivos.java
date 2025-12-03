package appConfig;

import java.nio.file.Path;
import java.nio.file.Paths;

public class RutasArchivos {

    private static final String BASE = "src/resources";
    private static final String FILE_CSV = "eventos.csv";
    private static final String FILE_BIN = "eventos.dat";

    public static Path getRutaCSV() {
        return Paths.get(BASE, FILE_CSV);
    }

    public static Path getRutaBin() {
        return Paths.get(BASE, FILE_BIN);
    }

    public static String getRutaCSVString() {
        return getRutaCSV().toString();
    }

    public static String getRutaBINString() {
        return getRutaBin().toString();
    }
}