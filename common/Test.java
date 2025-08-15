package dinningPhilo.common;

import dinningPhilo.client.DiningPhiloNet;
import dinningPhilo.client.Philosopher;

public class Test {
	
	public static void main(String[] args) {
		int nP =5;
		
		DiningPhiloNet dp = new DiningPhiloNet("localhost", 5555);
		
		Thread philosophers[] = new Thread[nP];
		
		for(int i=0;i<nP;i++) {
			philosophers[i] = new Philosopher(dp);
		}
		
		for(int i=0;i<nP;i++) {
			philosophers[i].start();
		}
	}

	
	
	
}
