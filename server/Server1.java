package dinningPhilo.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import dinningPhilo.common.DPInterface;
import dinningPhilo.common.DiningPhilo;

public class Server1 implements Runnable {

	private ServerSocket serverSocket;
	private volatile boolean terminated = false;
	private ExecutorService pool;
	DPInterface dp;
	
	private void start(int port,int poolSize,int cap) throws IOException {
		try {
			this.serverSocket = new ServerSocket(port);
			pool = Executors.newCachedThreadPool();
			pool.submit(this);
			dp = new DiningPhilo(cap);
		} catch (IOException e) {
			throw new IOException("Server ne moze da se kreira na portu " + port);
		}
	}
	
	
	
	public void shutdown() throws IOException{
		try {
			this.terminated = true;
			serverSocket.close();
			
		} catch (IOException e) {
			throw new IOException("Shut down failed - serverski soket ne moze da se zatvori!");
			
		}
		
	}
	
	public static void safeShutdown(ExecutorService threadPool) {
		threadPool.shutdown();
		try {
			if(!threadPool.awaitTermination(60, TimeUnit.SECONDS)) {
				threadPool.shutdownNow();
				
				if(!threadPool.awaitTermination(60,TimeUnit.SECONDS)) {
					System.err.println("Service did not terminate!");
				}
			}
			
		} catch (InterruptedException e) {
			threadPool.shutdownNow();
			Thread.currentThread().interrupt();
		}
	}

	@Override
	public void run() {
		
		try {
			while(!terminated) {
				try {
					Socket client = serverSocket.accept();
					
					protocolMethod(client);
					
				} catch (IOException e) {
					System.out.println("ServerSocket terminated");
                    Thread.currentThread().interrupt();
				}
			}
		} finally{
			safeShutdown(pool);
			
		}
		
	}



	public void protocolMethod(Socket client) {
		Future<Void> future = pool.submit(new Callable<Void>() {

			@Override
			public Void call() {
				
				RequestHandler wt = new RequestHandler(client,dp);
				wt.run();
				return null;
			}
		});
	}

	public static void main(String[] args) {
		Server1 server = new Server1();
		try {
			server.start(5555, 20, 5);
			System.in.read(); // Ceka Enter

		    server.shutdown(); //gasi server
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		 
		System.out.println("Server started. Press enter to terminate.");
		
	}
}
