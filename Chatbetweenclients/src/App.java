import ServerStuff.ChatServer;
import java.io.*;
import java.io.Reader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);

        Socket sock=new Socket("localhost",1211);
        Reader2 rd=new Reader2(sock);
        rd.start();
        try (


            BufferedReader br=new BufferedReader(new InputStreamReader(sock.getInputStream(),StandardCharsets.UTF_8));
            PrintWriter bWriter=new PrintWriter(new OutputStreamWriter(sock.getOutputStream(),StandardCharsets.UTF_8),true);
            ) {

            String isAnswernull=null;
            String gosho=null;

                do {
                    //System.out.println(br.readLine());
                    gosho=sc.nextLine();
                    bWriter.println(gosho);

                } while (!(gosho.compareTo("/end")==0));
            
        } catch (Exception e) {
            // TODO: handle exception
        }
        finally{
            sc.close();
        }
    }
}
