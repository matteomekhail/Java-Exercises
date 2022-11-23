import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.Inet4Address;

@SuppressWarnings({"deprecation"})
public class Server 
{
	private ServerSocket server=null;
	private Socket client=null;
	private DataInputStream in=null;
	private DataOutputStream out=null;

	public Socket connection(int port)
	{
		try 
		{
			//connection
			System.out.println("Ip server: "+Inet4Address.getLocalHost().getHostAddress());
			System.out.println("Porta: "+port);
			server=new ServerSocket(port);
			client=server.accept();
			server.close();

			//initialization of I/O
			in=new DataInputStream(client.getInputStream());
			out=new DataOutputStream(client.getOutputStream());
		} 
		catch(Exception e) 
		{
			e.printStackTrace();
			System.exit(0);
		}

		return client;
	}

	public void sendMessageToClient(String msg)
	{
		try 
		{
			out.writeBytes(msg+"\n");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.exit(0);
		}
	}

	public String reciveMessage()
	{
		String response="";

		try 
		{
			response=in.readLine();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.exit(0);
		}

		return response;
	}
}