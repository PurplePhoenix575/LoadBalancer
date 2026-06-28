import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private int port;
    private ExecutorService threadPool;

    public Server(int port) {
        this.port = port;
        this.threadPool = Executors.newFixedThreadPool(10);
    }

    public void start() {

        try {

            ServerSocket serverSocket = new ServerSocket(port);

            System.out.println("Load Balancer started on port " + port);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println("Client Connected : "
                        + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket);

                threadPool.execute(() -> {
                    handler.handleClient();
                });

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}