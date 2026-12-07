# apc400-multithreaded-java-server
An APC 400 Java project that accepts TCP connections, handles each client on a separate thread, and logs connection activity.

# Multithreaded Java TCP Server

This is a Java networking project I built for APC 400. The server listens for TCP connections on port 5525, starts a separate thread for each client, and records connection activity in a log. 

## How to run it

I used Java 21 for this project.

1. Download or clone the repository.
2. Open a terminal in the folder containing `Server.java` and `ServerThread.java`.
3. Compile and start the server.

   ```sh
   javac Server.java ServerThread.java
   java Server
   ```

4. Leave the server running. In a separate PowerShell window on the same computer, check that it accepts a TCP connection.

   ```powershell
   Test-NetConnection -ComputerName 127.0.0.1 -Port 5525
   ```

5. Look for `TcpTestSucceeded : True` in PowerShell. Check `prog2.log` for the connection entry. Press Ctrl+C in the server terminal when you’re done.

## Project files

- `Server.java` starts the server and accepts incoming connections.
- `ServerThread.java` handles an individual client connection.
- `prog2.log` contains connection activity recorded when the server runs.
