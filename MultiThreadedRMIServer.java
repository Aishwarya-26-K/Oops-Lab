mport java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
// Remote Interface
interface ChatInterface extends Remote {
 String sendMessage(String clientName, String message) throws RemoteException;
}
// Server Class
class ChatServer extends UnicastRemoteObject implements ChatInterface {
 private ExecutorService executor;
 protected ChatServer() throws RemoteException {
 executor = Executors.newFixedThreadPool(5); // Multi-threaded pool
 }
 public String sendMessage(String clientName, String message) throws RemoteException
{
 executor.submit(() -> {
 System.out.println("[" + Thread.currentThread().getName() + "] " +
 "Received from " + clientName + ": " + message);
 });
 return "Message from " + clientName + " processed by server.";
 }
}
// Client Class (for testing)
public class MultiThreadedRMIServer {
 public static void main(String[] args) {
 try {
 // Start RMI Registry
 LocateRegistry.createRegistry(1099);
 // Create and bind server
 ChatServer server = new ChatServer();
 Naming.rebind("rmi://localhost:1099/ChatServer", server);
 System.out.println("Server is running and waiting for clients...");
 // Simulate multiple clients
 ChatInterface stub = (ChatInterface)
Naming.lookup("rmi://localhost:1099/ChatServer");
 System.out.println(stub.sendMessage("Client1", "Hello Server!"));
 System.out.println(stub.sendMessage("Client2", "How are you?"));
 System.out.println(stub.sendMessage("Client3", "Goodbye!"));
 } catch (Exception e) {
 e.printStackTrace();
 }
 }
}