import java.io.*;
import java.net.Socket;

public class ClientHandler {

    private Socket clientSocket;

    private static LoadBalancer loadBalancer = new LoadBalancer();

    public ClientHandler(Socket clientSocket) {

        this.clientSocket = clientSocket;

    }

    public void handleClient() {

        try {

            int backendPort = loadBalancer.getNextServer();

            Socket backendSocket =
                    new Socket("localhost", backendPort);

            BufferedReader backendInput =
                    new BufferedReader(
                            new InputStreamReader(
                                    backendSocket.getInputStream()));

            OutputStream clientOutput =
                    clientSocket.getOutputStream();

            String line;

            while ((line = backendInput.readLine()) != null) {

                clientOutput.write((line + "\n").getBytes());

            }

            clientOutput.flush();

            backendSocket.close();

            clientSocket.close();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}