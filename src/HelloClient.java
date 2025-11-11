import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class HelloClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost",1099);
            HelloService service = (HelloService) registry.lookup("Hello service");

            String response = service.sayHello("Student");
            System.out.println("Server response: "+response);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}