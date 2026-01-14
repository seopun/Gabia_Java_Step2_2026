package chapter08;

public class Day11_07_CellPhone {

	// [필드]
	String model;
	String color;

	/* 
	 * [생성자]
	 * 매개변수가 있는 생성자를 명시적으로 선언함.
	 * 주의: 이렇게 명시적 생성자를 만들면 컴파일러가 '기본 생성자(public CellPhone(){})'를 자동으로 만들어주지 않음.
	 * 따라서 자식 클래스에서 단순히 super()를 호출하면 에러가 발생할 수 있음.
	 */

	public Day11_07_CellPhone(String model, String color) {
		// super(); 
		// 여기서 super는 java.lang.Object 클래스의 생성자를 가리킴. 
		// 모든 클래스는 Object의 자식이라 자동으로 호출되므로 지워도 문제 안 생김.
		this.model = model;
		this.color = color;
	}


	// [메서드]
	void powerOn() {
		System.out.println("전원을 켭니다.");
	}

	void powerOff() {
		System.out.println("전원을 끕니다.");
	}

	void bell() {
		System.out.println("벨이 울립니다.");
	}

	void sendVoice(String message) {
		System.out.println("자기자신 : " + message);
	}

	void receiveVoice(String message) {
		System.out.println("상대방 : " + message);
	}

	void hangUp() {
		System.out.println("전원을 끕니다.");
	}

}// class
