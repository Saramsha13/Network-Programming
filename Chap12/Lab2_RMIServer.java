package Chap12;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

// RMI Server program
public class Lab2_RMIServer {

    public static void main(String[] args) throws Exception {

        // Create remote object
        Lab2_MessageImp obj =
                new Lab2_MessageImp();

        // Export object
        Lab2_IMessage stub =
                (Lab2_IMessage) UnicastRemoteObject.exportObject(obj, 0);

        // Create and bind registry
        Registry registry =
                LocateRegistry.createRegistry(8070);
        registry.bind("IMessage", stub);

        System.out.println("RMI Server is ready...");
    }
}
