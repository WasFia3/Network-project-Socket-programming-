import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Scanner;

public class UDPServer {
    public static void main(String[] args) {
        final int port = 1039; // Fixed port for server

        try (DatagramSocket serverSocket = new DatagramSocket(port)) {
            byte[] buffer = new byte[1024];
            System.out.println("Server is listening on port: " + port);

            while (true) {
                // Receive a packet
                DatagramPacket receivedPacket = new DatagramPacket(buffer, buffer.length);
                serverSocket.receive(receivedPacket);
                String receivedMessage = new String(receivedPacket.getData(), 0, receivedPacket.getLength());
                System.out.println("Message from " + receivedMessage );

                // Get input from the console to send back to the client
                Scanner scan = new Scanner(System.in);
                System.out.print("Enter your message to send to client: ");
                String fullMessage = scan.nextLine();

                // Prepare the message to be sent back to the client
                byte[] bufferServer = fullMessage.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(bufferServer, bufferServer.length,
                        receivedPacket.getAddress(), receivedPacket.getPort());

                // Send the packet to the client
                serverSocket.send(sendPacket);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
