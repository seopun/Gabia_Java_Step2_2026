//#구체클래스완성 #상속체인끝 #조부모-부모-자식
package chapter09;

/*
[상속 체인 완성]
- Computer(조부모): display, typing 추상 메서드 선언
- NoteBook(부모): display만 구현, typing 미구현
- MyNoteBook(자식): typing 구현 → 모든 추상 메서드 해결!
- 이제 객체 생성 가능 (new MyNoteBook() 가능)
*/
public class Day13_01_MyNoteBook extends Day13_01_NoteBook{

// NoteBook에서 구현 안 한 typing()을 여기서 구현
@Override
public void typing() {
	System.out.println("MyNoteBook Typing()");
}

// display()는 NoteBook에서 이미 구현했으므로 생략 가능
// (물려받아서 그대로 사용)

}
