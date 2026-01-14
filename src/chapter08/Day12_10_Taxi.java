package chapter08;

public class Day12_10_Taxi extends Day12_10_Vehicle{

	private int taxiNum = 1005;

	@Override
	public void run() {
		// 마찬가지로 부모 run()을 지우고 택시 기능으로 덮어씀.
		System.out.println(taxiNum +"번 택시가 달립니다.");
	}
	
	
	
}//class
