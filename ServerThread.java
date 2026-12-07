
import java.io.*;
import java.net.*;
import java.util.Date;

class ServerThread extends Thread {

    private Socket clientSock;
    private PrintWriter out;
    private PrintWriter logfile;
    private BufferedReader in;

    public ServerThread(Socket clientSock, PrintWriter logfile) {
        this.clientSock = clientSock;
        this.logfile = logfile;
    }

    public void run() {
        int port = clientSock.getPort();

        try {
            synchronized (logfile) {
                logfile.println("Got a connection: " + new Date()
                    + " " + clientSock.getInetAddress()
                    + " Port: " + port);
            }

            out = new PrintWriter(
                clientSock.getOutputStream(), true);

            in = new BufferedReader(
                new InputStreamReader(clientSock.getInputStream()));

            String message;

            while ((message = in.readLine()) != null) {

                if (message.equalsIgnoreCase("quit")) {
                    out.println("Good Bye!");
                    break;
                }

                out.println(message);

                if (out.checkError()) {
                    throw new IOException("Could not send reply.");
                }
            }

        } catch (IOException e) {
            synchronized (logfile) {
                logfile.println("ServerThread IOException: " + e);
            }

        } catch (RuntimeException e) {
            synchronized (logfile) {
                logfile.println("ServerThread RuntimeException: " + e);
            }

        } finally {
            try {
                clientSock.close();
            } catch (IOException e) {
                synchronized (logfile) {
                    logfile.println("Socket close exception: " + e);
                }
            }

            synchronized (logfile) {
                logfile.println("Connection closed. Port: " + port);
            }
        }
    }
}
