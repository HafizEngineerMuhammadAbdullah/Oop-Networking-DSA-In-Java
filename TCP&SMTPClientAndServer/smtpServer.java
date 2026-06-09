import java.net.Socket;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
//import java.io.UnknownHostException;
public class smtpServer{
    public static void main(String[] args) throws IOException {
     Socket cs=new Socket("smtp.freeserver.com",25);
     System.out.println("System successfully connected!");
     InputStreamReader isr=new InputStreamReader(cs.getInputStream());
     Printwriter pw=new PrintWriter(cs.getOutputStream());
     BufferedReader bf=new BufferedReader(cs.getInputStreamReader());
     



    }

}