//#
package chapter19;

public class Day19_05_ThreadMulti extends Thread{

	@Override
	public void run() {
		for (int i = 0; i < 50; i++) {
			System.out.println(1);
		}
	}
}
