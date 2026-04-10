import java.io.*;
import java.net.*;
import java.util.*;

public class SimpleServer {
    public static void main(String[] args) throws IOException {
        // 1. Create a server that listens on port 8080
        ServerSocket server = new ServerSocket(8080);
        System.out.println("Server started on port 8080. Waiting for someone to knock...");

        while (true) {
            // 2. Wait for a connection (This line 'pauses' the code until someone visits localhost:8080)
            Socket clientSocket = server.accept(); 
            System.out.println("New client connected!");

            // 3. Prepare to send a message back to the client
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

		//4.0 Listening to browser
		InputStream input = clientSocket.getInputStream();
		BufferedReader reader = new BufferedReader(new InputStreamReader(input));

		

		String line = reader.readLine();

		if(line != null && !line.isEmpty()){
		System.out.println("Browser says: "+ line);
		String path = line.split(" ")[1];
		
		while((line= reader.readLine()) != null && !line.isEmpty()){};
		

		// 4. Send a basic HTTP response (This is how browsers understand the data) (talking to browser)
		out.println("HTTP/1.1 200 OK");
           	out.println("Content-Type: text/html");
		out.println("Connection: close");
           	out.println(""); // Important: Blank line separates headers from body
	
		if(path.equals("/secret")){
	            out.println("Hello from /secret");	
		}else if(path.equals("/")){
	            out.println("Hello from Home");
		}else{
	            out.println("Resource not found, but I am acknowledging your request.");
		}
		}//if        


            // 5. Hang up the phone
            clientSocket.close();
        }
    }
}