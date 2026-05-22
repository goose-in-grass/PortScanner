package portscanner;

import java.util.HashMap;
import java.util.Map;

public class KnownPorts {

    private static final Map<Integer, String> NAMES = new HashMap<>();

    static {
        NAMES.put(21, "FTP");
        NAMES.put(22, "SSH");
        NAMES.put(23, "Telnet");
        NAMES.put(25, "SMTP");
        NAMES.put(53, "DNS");
        NAMES.put(80, "HTTP");
        NAMES.put(110, "POP3");
        NAMES.put(143, "IMAP");
        NAMES.put(443, "HTTPS");
        NAMES.put(3306, "MySQL");
        NAMES.put(5432, "PostgreSQL");
        NAMES.put(6379, "Redis");
        NAMES.put(8080, "HTTP-alt");
        NAMES.put(8443, "HTTPS-alt");
        NAMES.put(27017, "MongoDB");
    }

    public static String getName(int port) {
        return NAMES.getOrDefault(port, "");
    }
}
