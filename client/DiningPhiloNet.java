package dinningPhilo.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;

import dinningPhilo.common.DPInterface;

public class DiningPhiloNet implements DPInterface {
	
	private String host;
	private int port;
	
	public DiningPhiloNet(String host, int port) {
		this.host = host;
		this.port =port;
	}

	@Override
	public void test(int id) {
		try(Socket server = new Socket(this.host,this.port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()),true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {
			
			pw.println("FilozofGladan" +"#"+ id);
			
			String s =br.readLine();
			System.out.println(s);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	@Override
	public void signal(int id) {
		try(Socket server = new Socket(this.host,this.port);
				PrintWriter pw = new PrintWriter(new OutputStreamWriter(server.getOutputStream()),true);
				BufferedReader br = new BufferedReader(new InputStreamReader(server.getInputStream()))) {
			
			pw.println("FilozofZavrsio" + "#" + id);
			
			String s =br.readLine();
			System.out.println(s);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
