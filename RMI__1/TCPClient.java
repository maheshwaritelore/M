// TCPClient.java
import java.io.*;
import java.net.*;

 class TCPClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("127.0.0.1", 12345);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("Hello Server");

            String response = in.readLine();
            System.out.println("Server says: " + response);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
