package dinningPhilo.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import dinningPhilo.common.DPInterface;

public class RequestHandler extends Thread {

	Socket sock;
	DPInterface dp;
	public RequestHandler(Socket sock, DPInterface dp) {
		this.sock = sock;
		this.dp = dp;
	}
	
	@Override
	public void run() {
		
		try(Socket client = this.sock; 
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(client.getOutputStream()),true);
				BufferedReader br = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
			String mess = br.readLine();
			String data[] = mess.split("#");
			String op = data[0];
			
			int id = Integer.parseInt(data[1]);
			
			switch(op) {
			case "FilozofGladan":
				dp.test(id);
				pw.println("Filozof " + id+ " moze da jede u vreme: " + System.currentTimeMillis());
				break;
			case "FilozofZavrsio":
				dp.signal(id);
				pw.println("Filozof " +id+ " vratio viljuske u vreme: " + System.currentTimeMillis());
				break;
			default:
				throw new IllegalArgumentException("Unexpexted operation code: " + op);
			
			}
			
		}catch (IOException e) {
			e.printStackTrace();
			System.out.println("Konekcija prekinuta!");
		}
	}
	
	
}
