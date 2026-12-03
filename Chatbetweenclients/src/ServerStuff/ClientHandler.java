package ServerStuff;
import java.io.*;

import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class ClientHandler implements Runnable {
    private final Socket ClientSocket;
    private String name;
    //private boolean isOver=false;
    protected PrintWriter pr;

    public ClientHandler(Socket client) {
        ClientSocket=client;
    }
    public Socket getClientSocket(){
        return ClientSocket;
    }
    public String getName(){
        return name;
    }
    @Override
    public void run()  {
        sendmessage();

        
    }
    public void sendmessage(){

          
        try (
            BufferedReader br=new BufferedReader(new InputStreamReader(ClientSocket.getInputStream(),StandardCharsets.UTF_8));
            PrintWriter bWriter=new PrintWriter(new OutputStreamWriter(ClientSocket.getOutputStream(),StandardCharsets.UTF_8),true);) {

            bWriter.println("Моля въведете име на вашия user");
            name=br.readLine();
            bWriter.println("Искате ли да изпратите на определен user лично съобщение");
            pr=bWriter;
            //bWriter.flush();
            int proverka=Integer.parseInt(br.readLine());
            switch (proverka){
                case 1: {
                    String message;
                    while ((message = br.readLine()) != null) {

                        if ("/end".equals(message.toLowerCase())) {
                            //isOver=true;
                            break;
                        }

                        System.out.printf("[%s] %s\n", name, message);
                        //bWriter.println("["+name+"] "+message);
                        broadcast2(message, name);

                    }
                    break;
                }

                    case 2:{
                        String message;
                        bWriter.println("Кажете на кого да се изпрати съобщението");
                        for(int i=0;i<ChatServer.clients.size();i++){
                            bWriter.println(i+" "+ChatServer.clients.get(i).name);

                        }
                        String nameforUser=br.readLine();
                        while ((message = br.readLine()) != null) {

                            if ("/end".equals(message.toLowerCase())) {
                                //isOver=true;
                                break;
                            }
                            for(ClientHandler hs: ChatServer.clients){
                                if(hs.name.equals(nameforUser)){
                                    hs.pr.printf("[%s] %s\n", name, message);
                                }
                            }
                            System.out.printf("[%s] %s\n", name, message);

                        }
                        break;
                }
            }





            //bWriter.flush();
        } catch (IOException e) {
            // TODO: handle exception
        }
        finally {
            try {
                pr.close();
                ChatServer.clients.remove(this);
                ClientSocket.close();
                System.out.println("Client " + name + " disconnected.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    /*public void broadcast(String message,String name){
        //BufferedReader br=null;
        //PrintWriter bWriter2=null;
        try {
            for (ClientHandler hs : ChatServer.clients) {
                //BufferedReader br=new BufferedReader(new InputStreamReader(ClientSocket.getInputStream(),StandardCharsets.UTF_8));

                    pr = new PrintWriter(new OutputStreamWriter(hs.ClientSocket.getOutputStream(), StandardCharsets.UTF_8), true);
                    pr.printf("[%s] %s\n", name, message);

            }
        }catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }*/
    public void broadcast2(String message, String name) {
        for (ClientHandler hs : ChatServer.clients) {
            PrintWriter clientWriter = hs.pr;
            if (clientWriter != null) {
                clientWriter.printf("[%s] %s\n", name, message);
            }
        }
    }

}
