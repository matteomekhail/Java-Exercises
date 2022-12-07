import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

@SuppressWarnings({"deprecation"})
public class server 
{
    ServerSocket server=null;
    Socket client=null;
    int port=6790;
    DataInputStream in=null;
    DataOutputStream out=null;

    public Socket aspetta()
    {
        try 
        {
            //connection
            System.out.println("Server is starting...");
            server=new ServerSocket(port);
            System.out.println("Server is ready on port: "+ port);
            client=server.accept();
            System.out.println("Connection enabled");
            server.close();

            //initialization of I/O
            in=new DataInputStream(client.getInputStream());
            out=new DataOutputStream(client.getOutputStream());
        } 
        catch(Exception e) 
        {
            e.printStackTrace();
        }

        return client;
    }

    public void comunica()
    {
        try 
        {
            System.out.println("waiting a massege from the client");
            String letto=in.readLine();
            System.out.println("response with "+letto.toUpperCase());
            out.writeBytes(letto.toUpperCase()+"\n");
            client.close();
        } 
        catch(Exception e) 
        {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) 
    {
        server s=new server();
        s.aspetta();
        s.comunica();
    }
}