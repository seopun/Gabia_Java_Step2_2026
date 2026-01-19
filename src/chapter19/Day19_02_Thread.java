//#
package chapter19;

public class Day19_02_Thread extends Thread{

	private int[] temp;
	
	public Day19_02_Thread() {
		temp=new int[10];
		for (int i = 0; i < temp.length; i++) {
			temp[i] = i;
		}
	}//

	@Override
	public void run() {
		for(int i:temp) {
			
			try {
				Thread.sleep(1000); //1초
			} catch (Exception e) {
				e.printStackTrace();
			}//try
			
			System.out.println("temp: " + temp[i]);
			
		}//for
	}//run
	
}
//Thread.sleep?
