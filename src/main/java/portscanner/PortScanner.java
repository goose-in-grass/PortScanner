package portscanner;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PortScanner {

    private static final int TIMEOUT_MS = 1000;
    private static final int THREAD_COUNT = 200;

    public List<Integer> scan(String host, int startPort, int endPort) throws UnknownHostException {
        // Резолвим хост один раз — чтобы не делать DNS-запрос для каждого порта
        InetAddress address = InetAddress.getByName(host);

        ExecutorService executor = Executors.newFixedThreadPool(THREAD_COUNT);
        List<Future<Integer>> futures = new ArrayList<>();

        for (int port = startPort; port <= endPort; port++) {
            final int p = port;
            // Callable<Integer>: возвращает номер порта если открыт, -1 если закрыт
            futures.add(executor.submit(() -> isOpen(address, p) ? p : -1));
        }

        // shutdown() не убивает уже запущенные задачи — просто запрещает добавлять новые
        executor.shutdown();

        List<Integer> openPorts = new ArrayList<>();
        for (Future<Integer> future : futures) {
            try {
                int result = future.get(); // блокируемся и ждём результат каждой задачи
                if (result != -1) {
                    openPorts.add(result);
                }
            } catch (InterruptedException | ExecutionException ignored) {
                // задача упала с исключением — считаем порт закрытым
            }
        }

        Collections.sort(openPorts);
        return openPorts;
    }

    private boolean isOpen(InetAddress address, int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress(address, port), TIMEOUT_MS);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
