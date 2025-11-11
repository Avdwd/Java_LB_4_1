import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;


public class HelloServer implements HelloService{
    @Override
    public String sayHello(String name)throws RemoteException{
        return "Hi, " + name + "! This RMI!";
    }

    public static void main(String[]args){
        try{
            HelloServer server = new HelloServer();
            HelloService stub = (HelloService) UnicastRemoteObject.exportObject(server, 0 );

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("Hello service", stub);

            System.out.println("Server started");
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }

    }
}
