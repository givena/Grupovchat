import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Reader2 extends Thread {
    Socket Receiver;
    public Reader2(Socket Receiver){
        this.Receiver=Receiver;
    }
    @Override
    public void run() {
        try(
                BufferedReader br=new BufferedReader(new InputStreamReader(Receiver.getInputStream(), StandardCharsets.UTF_8));

        ){
            String result=null;
            while((result= br.readLine())!=null){
                System.out.println(result);
            }
        } catch (IOException e) {
            e.getMessage();
        }

    }
}
