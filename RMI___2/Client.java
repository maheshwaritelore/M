// Client.java
import java.rmi.*;

public class Client {
    public static void main(String[] args) {
        try {
            MyRemote obj = (MyRemote) Naming.lookup("rmi://localhost/MyService");

            String response = obj.sayHello();
            System.out.println("Server says: " + response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



// javac *.java
// rmiregistry
// new terminal   
//            javac Server.java
//            java Server

// new terminal
//           javac Client.java
//           java Client