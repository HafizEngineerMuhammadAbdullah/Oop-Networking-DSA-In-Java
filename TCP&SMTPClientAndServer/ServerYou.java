
// import java.io.BufferedReader;
// import java.io.BufferedWriter;
// import java.io.InputStreamReader;
// import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.ServerSocket;
import java.io.*;
import java.io.IOException;
import java.util.Scanner;

public class ServerYou {
    public static void main(String[] args) {
        Socket socket = null;
        BufferedReader bufferedreader = null;
        BufferedWriter bufferedwriter = null;
        InputStreamReader inputstreamreader = null;
        OutputStreamWriter outputstreamwriter = null;
        ServerSocket serversocket = null;

        serversocket = new ServerSocket(1234);
        while (true) {
            try {
                socket = serversocket.accept();
                inputstreamreader = new InputStreamReader(socket.getInputStream());
                outputstreamwriter = new OutputStreamWriter(socket.getOutputStream());
                bufferedreader = new BufferedReader(inputstreamreader);
                bufferedwriter = new BufferedWriter(outputstreamwriter);
                while (true) {
                    String msgfromclient = bufferedreader.readLine();
                    System.out.println("Client:" + msgfromclient);
                    bufferedwriter.write("MSG Received");
                    bufferedwriter.newLine();
                    bufferedwriter.flush();
                    if (msgfromclient.equalsIgnoreCase("Bye"))
                        ;
                    break;

                }
                socket.close();
                inputstreamreader.close();
                outputstreamwriter.close();
                bufferedreader.close();
                bufferedwriter.close();
                serversocket.close();
            }

            catch (IOException e) {
                e.printStackTrace();
            }

        }

    }
}