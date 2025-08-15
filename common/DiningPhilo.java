package dinningPhilo.common;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class DiningPhilo implements DPInterface {
	final int num;
	ReentrantLock lock;
	int forks[];
	Condition wforks;

	public DiningPhilo(int num) {
		this.num = num;
		lock = new ReentrantLock();
		wforks = lock.newCondition();
		forks = new int[num];
		for(int i=0;i<num;i++) {
			forks[i] = 2;
		}
		
	}
	@Override
	public void test(int id) {
		lock.lock();
		try {
			int left = (id-1 +num)%num;
			int right = (id+1 +num)%num;
			while(forks[id] !=2) {
				wforks.awaitUninterruptibly();
				
			}
			forks[left]--;
			forks[right]--;
			
		}finally{
			lock.unlock();
		}
		
	}
	

	
	
	@Override
	public void signal(int id) {
		lock.lock();
		try {
			int left = (id-1 +num)%num;
			int right = (id+1 +num)%num;
			forks[left]++;
			forks[right]++;
			if(lock.hasWaiters(wforks)) {
				wforks.signalAll();
			}
		}finally{
			lock.unlock();
		}
		
	}

}
