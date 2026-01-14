//2026.01.07. 시작
//#다형성 #추상클래스객체생성불가 #부모타입자식객체
package chapter09;

public class Day13_01_ComputerMain {

	public static void main(String[] args) {
		
		// [추상클래스는 직접 객체 생성 불가]
		// Day13_01_Computer c1 = new Day13_01_Computer(); 
		// ❌ 에러: Cannot instantiate the type Day13_01_Computer
		// 이유: 추상 메서드(display, typing)가 구현 안 된 상태라 실행 불가능

		// [다형성 활용]
		// 부모 타입(Computer) 변수에 자식 객체(DeskTop) 담기;
		Day13_01_Computer c3 = new Day13_01_DeskTop();
		c3.typing();  // 출력: DeskTop typing()  <- 오버라이딩된 자식 메서드 실행
		c3.display(); // 출력: DeskTop Display()

		// 부모 타입(Computer) 변수에 손자 객체(MyNoteBook) 담기
		Day13_01_Computer c4 = new Day13_01_MyNoteBook();
		c4.typing();  // 출력: MyNoteBook Typing()  <- MyNoteBook에서 오버라이딩
		c4.display(); // 출력: NoteBook Display()   <- NoteBook에서 오버라이딩된 것 사용
		
			
		
		
		
		
	}

}
