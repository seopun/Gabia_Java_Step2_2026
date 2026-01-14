package chapter08;

public class Day11_05_Appliance {

	String brand;
	
	
	//===== 오버로딩 생성자 =====
	public Day11_05_Appliance(String brand) {
		this.brand = brand;
	}
	// (각주: 자식이 super(brand)로 보낸 데이터를 여기서 받아서 실제 메모리에 저장함.)
	
	
	
	void turnOn() {
		System.out.println(brand + " 전원을 켭니다.");
	}
	void turnOff() {
		System.out.println(brand + " 전원을 끕니다.");
	}
	
}//class
