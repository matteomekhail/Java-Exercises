import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

@SuppressWarnings({"resource", "deprecation"})
public class Client 
{
	private Socket client=null;
	private DataInputStream in=null;
	private DataOutputStream out=null;

	public Socket connection(String ip, int port)
	{
		try 
		{
			Socket socket=new Socket(ip, port);
			in=new DataInputStream(socket.getInputStream());
			out=new DataOutputStream(socket.getOutputStream());
		} 
		catch(UnknownHostException e) 
		{
			System.err.println("Host unknown");
			System.exit(0);
		}       
		catch(Exception e) 
		{
			System.err.println("Impossible to connect");
		}

		return client;
	}

	public void sendMessageToServer(String msg)
	{
		try 
		{
			out.writeBytes(msg+"\n");
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}

	public String reciveMessage()
	{
		String response="";

		try 
		{
			response=in.readLine();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}

		return response;
	}
}
