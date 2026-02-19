package Chap12;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface
public interface Lab2_IMessage extends Remote {

    void sayHello() throws RemoteException;
    String saySomething() throws RemoteException;
}
