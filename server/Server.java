package dinningPhilo.server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import dinningPhilo.common.DPInterface;
import dinningPhilo.common.DiningPhilo;

public class Server {
	
	int port;
	int cap;
	public Server(int port, int cap) {
		this.port = port;
		this.cap = cap;
	}
	
	private static  void run(int port, int CAP) {
		DPInterface dp = new DiningPhilo(CAP);
		ExecutorService pool = Executors.newCachedThreadPool();
		try(ServerSocket server = new ServerSocket(port)){
			while(true) {
				Socket client = server.accept();
				pool.execute(new RequestHandler(client,dp));
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		run(5555,5);
	}
	
	
	
	
	
	

}
