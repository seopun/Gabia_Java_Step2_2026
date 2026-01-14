package chapter08;

public class Day12_10_DriverMain {

	public static void main(String[] args) {
		Day12_10_Driver driver=new Day12_10_Driver();
		//[버스가 달리게 하기]
		
		// 방법 1 (변수 사용): 우리가 내놓은 답
		// - Bus 객체를 만들고 'bus'라는 변수에 담아둠.
		// - 장점: 나중에 bus 변수를 또 쓸 수 있음 (재사용 가능).
		// Bus bus = new Bus();
		// driver.drive(bus);
		
		// 방법 2 (일회용 객체): 강사가 의도한 답 
		// - 변수 없이 객체를 생성하자마자 바로 매개변수로 던짐.
		// - 장점: 코드가 간결함. 어차피 한 번 쓰고 말 거면 굳이 변수 만들 필요 없음.
		driver.drive(new Day12_10_Bus());
		
		
		// [택시가 달리게 하기]
		
		// 방법 1: 다형성 활용
		// - Driver 클래스의 drive() 메서드 하나로 택시까지 커버 가능.
		driver.drive(new Day12_10_Taxi());
		
		// 방법 2: 직접 호출
		// - Driver(운전기사) 없이 택시가 혼자 달리는 셈.
		Day12_10_Taxi taxi = new Day12_10_Taxi();
		taxi.run();
		
		
	}//main

}
