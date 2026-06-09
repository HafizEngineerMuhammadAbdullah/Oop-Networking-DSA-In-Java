// import java.util.Scanner;
// import java.io.*;
// import java.io.File;
// import java.io.IOException;
// import java.net.URL;
// import java.InputStreamReader; 
//  public class practice1{
//   public static void main(String[] args) {
//     try{
//     String path=("C:\\Users\\ThinkPad\\DESKTOP\\Notepad.txt");
//     Process process=Runtime.getRuntime().exec(path);
//     }
//     catch(IOException e)
//     {
//       System.out.println("An Error Occured");
//       e.printStackTrace();
//     }

//     }
//   }

//   import java.io.IOException;

// public class practice1 {
//     public static void main(String[] args) {
//         try {
//             String path = "C:\\Users\\ThinkPad\\downloads\\file.txt";
//             Process process = Runtime.getRuntime().exec(path);
//         } catch (IOException e) {
//             System.out.println("An error occurred while trying to open the file.");
//             e.printStackTrace();
//         }
//     }
// // }
// import java.io.InputStreamReader;
// import java.io.InputStream;
// import java.net.URI;
// import java.net.URISyntaxException;
// import java.net.URL;
// import java.io.BufferedReader;
// import java.io.FileWriter;    
// import java.io.IOException;
// public class WebsiteReader {
//   public static void main(String[] args) throws IOException {
//     URL url = new URL("https://www.codewithharry.com/"); 
//     InputStream inputStream = url.openStream();
//     InputStreamReader isr = new InputStreamReader(inputStream);
//     BufferedReader br = new BufferedReader(isr);
//     FileWriter mywriter = new FileWriter("index.html");
//     String content=br.readLine();
//     while ((content = br.readLine()) != null) {
//       mywriter.write(content+"\n");
//     }
//     Runtime.getRuntime().exec("cmd /c start chrome.exe C:\\Users\\A1\\Desktop\\java\\index.html");
// br.close();
// mywriter.close();
// System.out.println("website content is present at index.html");
// }
//   }
/**My First Program in Java */
public class WebsiteReader{
  public static void main(String[] args)
  {
    java.util.Scanner input=new java.util.Scanner(System.in);
    String a=input.nextLine();
    System.out.println(a);


  }
}
