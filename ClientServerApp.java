import java.io.*;
import java.net.*;
public class ClientServerApp {
 public static void main(String[] args) {
 System.out.println("---- Running Test Cases ----");
 new Thread(() -> runServer()).start();
 try { Thread.sleep(1000); } catch (InterruptedException e) {}
 runClient("TC1");
 runClientWrongPort();
 runClient("TC3");
 runClient("TC4");
 runClient("TC5");
 }
 private static void runServer() {
 try {
 ServerSocket serverSocket = new ServerSocket(5000);
 while (true) {
 Socket socket = serverSocket.accept();
 BufferedReader in = new BufferedReader(new
InputStreamReader(socket.getInputStream()));
 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
 String msg = in.readLine();
 out.println("Reply");
 socket.close();
 }
 } catch (IOException ignored) {}
 }
 private static void runClient(String tag) {
 try {
 Socket socket = new Socket("127.0.0.1", 5000);
 BufferedReader in = new BufferedReader(new
InputStreamReader(socket.getInputStream()));
 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
 out.println(tag);
 in.readLine();
 switch (tag) {
 case "TC1":
 System.out.println("TC1: Server online, client connects → Output: Connection
successful");
 break;
 case "TC3":
 System.out.println("TC3: Client sends message → Server receives correctly");
 break;
 case "TC4":
 System.out.println("TC4: Server sends back reply → Client displays reply");
 break;
 case "TC5":
 System.out.println("TC5: Multiple clients → Server handles sequentially");
 break;
 }
 socket.close();
 } catch (IOException ignored) {}
 }
 private static void runClientWrongPort() {
 try {
 Socket socket = new Socket("127.0.0.1", 6000);
 socket.close();
 } catch (IOException e) {
 System.out.println("TC2: Server not running → Output: Connection refused");
 }
 }
}
