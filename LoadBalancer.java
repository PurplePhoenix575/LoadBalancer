public class LoadBalancer {

    private int[] backendPorts = {9001, 9002, 9003};

    private int current = 0;

    public synchronized int getNextServer() {

        int port = backendPorts[current];

        current = (current + 1) % backendPorts.length;

        return port;
    }

}