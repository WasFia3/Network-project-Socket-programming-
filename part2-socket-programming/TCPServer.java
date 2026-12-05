import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(1039)) {
            System.out.println("Server is listening on port 1039...");

            while(true) { //Infinite loop to accept clients
                try (Socket clientSocket = serverSocket.accept(); //Waits for a client to connect when a client connects
                     //a new Socket object (clientSocket) is created to handle the communication with the client.

                     BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                     // to read data sent from the client^

                     PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true)) {
                    //Sets up an output stream to send data back to the client.
                    //The true flag enables auto-flushing, so the output is sent immediately.

                    System.out.println("Connected to client successfully!"); //Indicated that the server
                    // has connected to a client.
                    String inputLine = input.readLine(); //Reads from client

                    if (inputLine != null) { //If client sends something then:

                        String updatedLine = inputLine.replaceAll("[aeiouAEIOU]", "#");
                        //Replaces all vowels in the input string with the # character^
                        output.println(updatedLine); //Sends the modified string back to the client.
                        System.out.println(updatedLine);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
