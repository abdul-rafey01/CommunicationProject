import java.io.*;
import java.net.Socket;

public class Client {
    public static void main(String[] args) throws IOException {

        Socket s = new Socket("localhost", 12345);
        System.out.println("Connected to server");

        DataOutputStream dout = new DataOutputStream(s.getOutputStream());
        DataInputStream dinp = new DataInputStream(s.getInputStream());

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String str1 = "", str2 = "";

        while (!str1.equals("stop")) {
            System.out.print("Enter your message: ");
            str1 = br.readLine();
            dout.writeUTF(str1);
            dout.flush();
            str2 = dinp.readUTF();
            System.out.println("Server says: " + str2);
        }

        dout.close();
        dinp.close();
        s.close();
    }
}
