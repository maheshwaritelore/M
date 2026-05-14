// MyRemoteImpl.java
import java.rmi.*;
import java.rmi.server.*;

 class MyRemoteImpl extends UnicastRemoteObject implements MyRemote {

    public MyRemoteImpl() throws RemoteException {
        super();
    }

    public String sayHello() throws RemoteException {
        return "Hello from RMI Server!";
    }
} 
