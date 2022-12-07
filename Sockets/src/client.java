import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

@SuppressWarnings({"deprecation", "resource"})
public class client 
{
	Socket client=null;
	int port;
	String ip;
	DataInputStream in=null;
	DataOutputStream out=null;
	BufferedReader tastiera=null;

	public Socket connection(String ip, int port)
	{
		try 
		{
			Socket socket=new Socket(ip, port);

			System.out.println("connected");
			in=new DataInputStream(socket.getInputStream());
			out=new DataOutputStream(socket.getOutputStream());
		} 
		catch(UnknownHostException e) 
		{
			System.err.println("Host unknown");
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

	public String reciveMassage()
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

	public static void main(String[] args) 
	{
		int port;
		String ip;

		Scanner scanner=new Scanner(System.in);

		System.out.print("Inserisci ip: ");
		ip=scanner.nextLine();
		System.out.print("Inserisci porta: ");
		port=scanner.nextInt();
		scanner.nextLine();

		client c=new client();
		c.connection(ip, port);

		while(true)
		{	
			String messaggio=scanner.nextLine();
			c.sendMessageToServer(messaggio);
			System.out.println(c.reciveMassage());
		}
	}
}