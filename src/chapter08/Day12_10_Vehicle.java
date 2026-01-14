package chapter08;
//부모 클래스: Vehicle.java
public class Day12_10_Vehicle {
	
	// [필드]
	// static: 메타스페이스(공용 구역)에 저장됨. 
	// final: "값 변경 불가".
	// private: "외부 접근 불가".
	private static final int price = 1000;

	
	// [메서드 (Getter 역할)]
	// void가 아니므로 return 값이 반드시 필요함.
	// price가 private이라 밖에서 못 쓰니까, 대신 꺼내주는 역할을 함 (Getter).
	public int vehiclePrice() {
		// void가 아니므로 return 필수.
		// 원래 static 변수는 this(객체 자신)보다 클래스명(Vehicle.price)으로 접근하는 게 정석.
		// 여기선 이름 겹치는 지역변수가 없으니 this 생략해도 됨.
		return Day12_10_Vehicle.price;
	}//vehiclePrice()
	
	
	// [일반 메서드]
	// 자식들이 오버라이딩(재정의)해서 사용할 예정.
	public void run() {
		System.out.println("차량이 달립니다.");
	}//run()
	
	
	
	

}//class

//getter/setter는 표준화된 return 메서드라고 생각하면 됨.

