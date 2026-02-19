package Chap12;

import java.rmi.RemoteException;

// Implements remote methods
public class Lab2_MessageImp implements Lab2_IMessage {

    @Override
    public void sayHello() throws RemoteException {
        System.out.println("Hello from RMI Server");
    }

    @Override
    public String saySomething() throws RemoteException {
        return "Message from RMI Server";
    }
}
