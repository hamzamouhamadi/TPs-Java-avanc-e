import java.io.*;
import java.net.Socket;
import java.time.LocalDateTime;

public class ClientHandler implements Runnable {

    private Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            BufferedReader in =
                    new BufferedReader(
                            new InputStreamReader(socket.getInputStream())
                    );

            PrintWriter out =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true
                    );

            System.out.println(
                    "Thread "
                    + Thread.currentThread().getName()
                    + " traite le client"
            );

            String message;

            while((message = in.readLine()) != null) {

                System.out.println("Message reçu : "
                        + message
                );

                if(message.equalsIgnoreCase("hello")) {

                    out.println("Bonjour client !");

                }
                else if(message.equalsIgnoreCase("time")) {

                    out.println(LocalDateTime.now());

                }
                else if(message.equalsIgnoreCase("bye")) {

                    out.println("Connexion fermée");
                    break;

                }
                else {

                    out.println(
                            "Message reçu : "
                            + message
                    );
                }
            }

            socket.close();

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}
