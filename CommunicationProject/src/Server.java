import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {

        ServerSocket ss = new ServerSocket(12345);
        System.out.println("Server started. Waiting for client...");

        Socket s = ss.accept();
        System.out.println("Client connected!");

        DataInputStream din = new DataInputStream(s.getInputStream());
        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String clientMsg = "", serverMsg = "";

        while (!clientMsg.equals("stop")) {

            // Receive message from client
            clientMsg = din.readUTF();
            System.out.println("Client: " + clientMsg);

            // Server writes message to client
            System.out.print("Enter message for client: ");
            serverMsg = br.readLine();

            dout.writeUTF(serverMsg);
            dout.flush();
        }

        din.close();
        dout.close();
        s.close();
        ss.close();
    }
}
