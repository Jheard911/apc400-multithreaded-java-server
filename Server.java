
import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
        new Server().run();
    }

    public void run() {
        try (ServerSocket serverSocket = new ServerSocket(5525);
             PrintWriter logfile = new PrintWriter(
                 new FileOutputStream("prog2.log", true), true)) {

            System.out.println("Server started on port 5525.");
            System.out.println("Waiting for clients...");

            while (true) {
                try {
                    Socket clientSock = serverSocket.accept();

                    ServerThread thread =
                        new ServerThread(clientSock, logfile);

                    thread.start();

                } catch (IOException e) {
                    System.out.println("Server IOException: " + e);
                } catch (RuntimeException e) {
                    System.out.println("Server RuntimeException: " + e);
                }
            }

        } catch (IOException e) {
            System.out.println("Server IOException: " + e);
        } catch (RuntimeException e) {
            System.out.println("Server RuntimeException: " + e);
        }
    }
}
