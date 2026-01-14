package chapter08;

public class Day11_05_Washer extends Day11_05_Appliance {

	public Day11_05_Washer(String brand) { //멤버변수
        // 자식이 받은 브랜드를 부모에게 토스(toss).
        // 부모 생성자를 호출해야 부모 필드(this.brand)가 초기화됨.
		super(brand); //매개변수
	}
    // (각주: super 안 쓰면 기본생성자 찾다가 에러 남. 
	// 받은 재료(brand)는 상위 책임자(부모)한테 넘겨서 저장시키는 구조.)
	
	@Override
	void turnOn() {
		// TODO Auto-generated method stub
		super.turnOn();
		System.out.println("세탁기를 작동시킵니다.");
	}
    // (각주: super.메서드()는 '부모가 가진 원래 기능'을 그대로 쓰고 싶을 때 호출함. 완전 덮어쓰기 싫을 때 유용함.)

	@Override
	void turnOff() {
		// TODO Auto-generated method stub
		super.turnOff();
	}
	
}//class
