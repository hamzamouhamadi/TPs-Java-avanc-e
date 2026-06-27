import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MultiThreadServer {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            ExecutorService pool = Executors.newFixedThreadPool(5);

            System.out.println("Serveur démarré");

            while(true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println(
                        "Client connecté : " + clientSocket.getInetAddress()
                );

                pool.execute(
                        new ClientHandler(clientSocket)
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}