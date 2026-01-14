//#추상메서드구현 #오버라이딩필수 #구체클래스
package chapter09;

/*
[구체 클래스 (Concrete Class)]
- 추상 클래스를 상속받아 모든 추상 메서드를 구현한 클래스
- 이제 객체 생성 가능 (new DeskTop() 가능)
*/
public class Day13_01_DeskTop extends Day13_01_Computer {

// 추상 클래스를 상속받으면 추상 메서드는 반드시 구현해야 함
// 안 하면 컴파일 에러: "Add unimplemented methods" 경고
	@Override
	public void display() {
		System.out.println("DeskTop Display()");
	}

	@Override
	public void typing() {
		System.out.println("DeskTop typing()");
	}

}