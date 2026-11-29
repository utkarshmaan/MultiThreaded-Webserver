import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.function.Consumer;

public class Server {
    public static final int TIMEOUT = 20000;
    public Consumer<Socket> getConsumer(){
        return (clientSocket)->{
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream(),true);
                toClient.println("Hello from the server");
                toClient.close();
                clientSocket.close();
            }catch(IOException ex){
                ex.printStackTrace();
            }
        };
    }

    public static void main(String[] args){
        int port =8010;
        Server server = new Server();
        try{
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(TIMEOUT);
            System.out.println("Server is listening on port : "+port);
            while(true){
                Socket acceptedSocket = serverSocket.accept();
                Thread thread = new Thread(()->server.getConsumer().accept(acceptedSocket));
                thread.start();
            }
        }catch(SocketTimeoutException ex){
            System.out.println("No clients for "+TIMEOUT/1000+" seconds. Shutting down");
        }
        catch(Exception ex){
            ex.printStackTrace();
        }
    }
}
