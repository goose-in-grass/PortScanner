package portscanner;

import java.net.UnknownHostException;
import java.util.List;

public class CommandHandler {

    private static final int MIN_PORT = 1;
    private static final int MAX_PORT = 65535;

    private final PortScanner scanner = new PortScanner();

    // Возвращает false когда нужно выйти из программы
    public boolean handle(String input) {
        String[] parts = input.trim().split("\\s+");
        if (parts.length == 0 || parts[0].isEmpty()) {
            return true;
        }

        switch (parts[0].toLowerCase()) {
            case "scan":
                handleScan(parts);
                break;
            case "help":
                printHelp();
                break;
            case "quit":
                return false;
            default:
                System.out.println("Неизвестная команда. Введите 'help' для справки.");
        }
        return true;
    }

    private void handleScan(String[] parts) {
        if (parts.length != 4) {
            System.out.println("Использование: scan <хост> <начальный_порт> <конечный_порт>");
            return;
        }

        String host = parts[1];
        int startPort, endPort;

        try {
            startPort = Integer.parseInt(parts[2]);
            endPort = Integer.parseInt(parts[3]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: порты должны быть числами.");
            return;
        }

        if (startPort < MIN_PORT || startPort > MAX_PORT || endPort < MIN_PORT || endPort > MAX_PORT) {
            System.out.printf("Ошибка: порт должен быть в диапазоне от %d до %d.%n", MIN_PORT, MAX_PORT);
            return;
        }
        if (startPort > endPort) {
            System.out.println("Ошибка: некорректный диапазон портов.");
            return;
        }

        System.out.printf("Сканирование %s [%d–%d]...%n", host, startPort, endPort);

        try {
            List<Integer> openPorts = scanner.scan(host, startPort, endPort);
            printResult(host, openPorts);
        } catch (UnknownHostException e) {
            System.out.println("Ошибка: хост недоступен или не существует.");
        }
    }

    private void printResult(String host, List<Integer> openPorts) {
        if (openPorts.isEmpty()) {
            System.out.println("Нет открытых портов в указанном диапазоне.");
            return;
        }

        System.out.printf("Открытые порты на хосте %s:%n", host);
        for (int port : openPorts) {
            String name = KnownPorts.getName(port);
            String label = name.isEmpty() ? String.valueOf(port) : port + " (" + name + ")";
            System.out.println("+ " + label);
        }
    }

    private void printHelp() {
        System.out.println("Доступные команды:");
        System.out.println("  scan <хост> <начальный_порт> <конечный_порт>  — сканировать порты");
        System.out.println("  help                                          — справка");
        System.out.println("  quit                                          — выход");
        System.out.println();
        System.out.println("Пример: scan example.com 80 443");
    }
}
