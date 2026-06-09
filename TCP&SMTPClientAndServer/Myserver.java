import java.io.*;
import java.net.*;

public class Myserver {
    public static void main(String[] args) throws IOException {
        // create a server socket on port number 9090
        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is running and waiting for a client connection:...");
        // accept incoming client connection
        Socket clientSocket = serverSocket.accept();
        System.out.println("Client Connected!");
        // setup input and output streams for communication with the client
        BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
        // Read message from client
        String message = in.readLine();
        System.out.println("Client says:" + message);
        // send response to the client
        out.println("Message recieved by the server:");
        // close the clientsocket
        clientSocket.close();
        // close the server socket
        serverSocket.close();

    }
}