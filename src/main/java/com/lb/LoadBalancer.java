import java.util.*;
import java.net.*;
import java.io.*;

public class LoadBalancer{
    public static void main(String args[]) throws IOException{
        int port;
        System.out.println("Enter port to run LB on");
        Scanner sc = new Scanner(System.in);
        port = sc.nextInt();

        ServerSocket server = new ServerSocket(port);
        System.out.println("Proxy Runnig on 8080");


        while(true){
            Socket clientSocket = server.accept();
            System.out.println("Browser connected");
            try{
                
                InputStream input = clientSocket.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(input));

                PrintWriter proxyRes = new PrintWriter(clientSocket.getOutputStream(), true);
                String line = reader.readLine();

                if (line != null){
                    Socket backendServer = new Socket("localhost",8081);
                    PrintWriter out = new PrintWriter(backendServer.getOutputStream(), true);

                    out.println(line);
                    while( (line = reader.readLine()) != null && !line.isEmpty()){
                        out.println(line);
                    }
                    out.println("");
                    System.out.println("Forwarded to backend" );

                    BufferedReader backendReader = new BufferedReader(new InputStreamReader(backendServer.getInputStream()));
                    String serverResLine= backendReader.readLine();
                    if(serverResLine != null){
                        System.out.println(serverResLine);

                        proxyRes.println(serverResLine);
                        while((serverResLine = backendReader.readLine()) != null) {
                            proxyRes.println(serverResLine);
                            System.out.println(serverResLine);
                        }

                        backendServer.close();
                    }
                }

            clientSocket.close();
                
            }catch(IOException e){
                System.out.println("Error :"+e);
            }
        }
        
    }
}