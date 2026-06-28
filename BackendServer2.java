import java.io.IOException;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class BackendServer2 {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(9002);

        System.out.println("Backend Server 2 running on port 9002");

        while (true) {

            Socket client = serverSocket.accept();

            OutputStream out = client.getOutputStream();

            String response =
                    "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/plain\r\n\r\n" +
                    "Response from BACKEND SERVER 2";

            out.write(response.getBytes());
            out.flush();

            client.close();
        }
    }
}