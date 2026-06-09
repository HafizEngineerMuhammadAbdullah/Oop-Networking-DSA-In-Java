import java.io.*;
import java.net.*;
public class MyClient{
    public static void main(String[] args) throws IOException{
        //create a socket to connect to the server running on localhost at port number 9090.
        Socket socket=new Socket("localhost",9090);
        //setup output stream to send data to the server:
        PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
        //setup inputstream to receive data from the server:
        BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
        //send message to the client:
        out.println("Hello from client!");
        //Receive response from the server:
        String response=in.readLine();
        System.out.println("Server says:"+response);
        //close the socket:
        socket.close();



    }
}