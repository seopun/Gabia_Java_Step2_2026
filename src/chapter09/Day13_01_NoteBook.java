//#부분구현 #여전히추상클래스 #상속체인
package chapter09;

/*
[부분 구현된 추상 클래스]
- Computer의 추상 메서드 2개 중 1개만 구현
- typing()은 여전히 구현 안 됨 → 여전히 추상 클래스
- abstract 키워드 붙여야 에러 안 남
- 객체 생성 여전히 불가 (new NoteBook() 불가)
*/

public abstract class Day13_01_NoteBook extends Day13_01_Computer{

	// display()만 구현 (typing()은 아직 미구현)
	@Override
	public void display() {
		System.out.println("NoteBook Display()");
		
	}

	// typing()은 구현 안 함 → 자식(MyNoteBook)이 반드시 구현해야 함


}
