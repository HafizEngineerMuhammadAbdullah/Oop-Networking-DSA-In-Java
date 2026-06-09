import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
public class ServerTCP{
    public static void main(String[] args) throws IOException{
        try{
        ServerSocket ss=new ServerSocket(9090);//serversocket requires only port number.
        System.out.println("Server started at "+ss.getLocalPort());
        //server try to accept the connection of client.
        Socket cs=ss.accept();
        System.out.println("Client connected successfully!");
        DataInputStream dis=new DataInputStream(cs.getInputStream());
        DataOutputStream dos=new DataOutputStream(cs.getOutputStream());
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String request="";


        while(!request.equals("quit")){
        request=dis.readUTF();//UTF->Unicode transformation format.
        System.out.println("Client:"+request);
        System.out.print("You:");
        String kbinput=br.readLine();
        dos.writeUTF(kbinput);
        dos.flush();
        }
        System.out.println("Server disconnected.");
        ss.close();
        cs.close();
        dis.close();
        dos.close();
        br.close();
        }
        catch(IOException e){
            //TODO auto-generated catch-block
            e.printStackTrace();
        }
    }
}