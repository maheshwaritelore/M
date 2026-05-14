// Server.java
import java.rmi.*;

public class Server {
    public static void main(String[] args) {
        try {
            MyRemoteImpl obj = new MyRemoteImpl();

            Naming.rebind("rmi://localhost/MyService", obj);

            System.out.println("RMI Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
