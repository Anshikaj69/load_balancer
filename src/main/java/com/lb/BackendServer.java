import java.util.*;
import java.net.*;
import java.io.*;

public class BackendServer{
    public static void main(String args[]) throws IOException{
        int port;
        System.out.println("Enter port to run Backend on");
        Scanner sc = new Scanner(System.in);
        port = sc.nextInt();

        ServerSocket server = new ServerSocket(8081);
        System.out.println("Backend Running on 8081");
        

        while(true){
            Socket clientSocket = server.accept();
            System.out.println("Proxy connected");
            try{
                
                InputStream input = clientSocket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));

                String line = reader.readLine();
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

                if (line != null){

                    System.out.println("Browser says: " + line + "\n");

                    while((line = reader.readLine()) != null && !(line.isEmpty()) ){
                    System.out.println(line);
                    }

                    out.println("HTTP/1.1 200 OK");
					out.println("Content-Type: text/html");
				    out.println("Connection: close");
					out.println(""); // Important: Blank line separates headers from body
                    out.println("Hello from Backend Server");
                }

            clientSocket.close();
                

            }catch(IOException e){
                System.out.println("Error :"+e);
            }
        }
        
    }
}