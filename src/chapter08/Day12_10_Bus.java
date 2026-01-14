package chapter08;

public class Day12_10_Bus extends Day12_10_Vehicle{

	private int busNum = 1004;

	@Override
	public void run() {
		// 부모의 run()을 무시하고 새로 만듦 (재정의).
		// 이름 겹치는 변수가 없으니 this.busNum 대신 그냥 busNum 써도 무방함.
		System.out.println(busNum+"번 버스가 달립니다.");

	}
	
	
	
	
	
	
}//class
