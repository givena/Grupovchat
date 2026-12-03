package ServerStuff;
import java.io.*;
import java.net.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class ChatServer implements Runnable {
    Thread thrd;
    String name;
    public static List<ClientHandler> clients=new CopyOnWriteArrayList<>();
    public ChatServer(String name){
        thrd=new Thread(this);
        this.name=name;
    }
    public void startServer(){
        thrd.start();
    }
    @Override

    public void run(){
        try(
                //ServerSocket server=new ServerSocket(1211);
                ExecutorService executer=Executors.newFixedThreadPool(4);
                ) {
            ServerSocket server=new ServerSocket(1211);
        while (true) { 
            Socket client=server.accept();
            clients.add(new ClientHandler(client));
            executer.execute(clients.getLast());

           // thrd    .start();
        }
        

        } catch (IOException e) {

        }
        finally {

        }

    }
}
