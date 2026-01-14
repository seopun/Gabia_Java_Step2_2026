package chapter08;

public class Day12_10_Driver {

	// [매개변수의 다형성]
	// Vehicle vehicle: 이 자리에는 Vehicle 본체뿐만 아니라,
	// Vehicle을 상속받은 자식들도 다 들어올 수 있음.
	public void drive(Day12_10_Vehicle vehicle) { 
		// 들어온 객체가 Bus면 버스의 run()이, Taxi면 택시의 run()이 실행됨.
		vehicle.run();
	}//drive()
	
	
	
	
	
	
	
}
