package dinningPhilo.client;

import dinningPhilo.common.DPInterface;

public class Philosopher extends Thread {

	public int id;
	public static int running_id2 = 0;
	
	private DiningPhiloNet dp;

	public Philosopher(DiningPhiloNet dp) {
		
		this.id = running_id2++;
		this.dp = dp;
	}
	
	@Override
	public void run() {
		System.out.println("Filozof " + id + " startovan !");
		dp.test(id);
		
		try {
			Thread.sleep((int)(Math.random()*1000));
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
		dp.signal(id);
		
	}
	
	
	
	
}
