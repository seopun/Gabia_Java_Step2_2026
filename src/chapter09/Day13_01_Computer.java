//2026.01.07. 시작
//#추상클래스 #추상메서드 #abstract #상속강제 #오버라이딩필수
//#바디가 없는 메서드, #추상메서드
package chapter09;

/*
[추상 메서드란?]
- Body(구현부 {})가 없고 세미콜론(;)으로 끝남
- abstract 키워드 필수
- 자식 클래스에서 반드시 오버라이딩해야 함 (강제성)
- "이런 기능은 꼭 만들어라"는 설계 도면 역할
*/

public abstract class Day13_01_Computer {

	/*
	[추상 메서드란?]
	- Body(구현부 {})가 없고 세미콜론(;)으로 끝남
	- abstract 키워드 필수
	- 자식 클래스에서 반드시 오버라이딩해야 함 (강제성)
	- "이런 기능은 꼭 만들어라"는 설계 도면 역할
	*/
	public abstract void display();
	
	public abstract void typing();
	
	/*
	[일반 메서드]
	- Body가 있는 완성된 메서드
	- 모든 컴퓨터가 공통으로 사용하는 기능
	- 자식 클래스에서 그대로 물려받아 사용 가능 (오버라이딩 선택)
	*/
	public void turnOn() {
		System.out.println("전원을 켭니다");
	}
	public void turnOff() {
		System.out.println("전원을 끕니다");
	}
	
	
	
	
	
	
}
