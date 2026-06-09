import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
public class ClientTCP
{
    public static void main(String args[]) throws IOException
    {
        try{
        Socket cs=new Socket("Localhost",9090);//client socket requires ip address and port number.
        System.out.println("Server connected successfully!");
        DataInputStream dis=new DataInputStream(cs.getInputStream());
        DataOutputStream dos=new DataOutputStream(cs.getOutputStream());
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        String request="hi";
        while(!request.equals("quit"));
        {
            System.out.println("You:");
            String kbinput=br.readLine();
            dos.writeUTF(kbinput);
            dos.flush();
            request=dis.readUTF();
            System.out.println("Server: "+request);  
        }
        System.out.println("Client disconnected.");
        cs.close();
        dis.close();
        dos.close();
        br.close();
    }
    catch(IOException e){
        //TODO auto-generated catch block
        e.printStackTrace();
    }
}
}
// Sicket ip address, port
// 2 ibj , inp and out
// Bufferinput jo phr ham input data stream ko dainga 