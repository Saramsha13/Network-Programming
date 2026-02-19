package Chap12;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

// RMI Client program
public class Lab2_RMIClient {

    public static void main(String[] args) throws Exception {

        // Get registry from server
        Registry registry =
                LocateRegistry.getRegistry("localhost", 8070);

        // Lookup remote object
        Lab2_IMessage stub =
                (Lab2_IMessage) registry.lookup("IMessage");

        // Invoke remote methods
        stub.sayHello();
        System.out.println(stub.saySomething());

        System.out.println("Remote method invoked");
    }
}
