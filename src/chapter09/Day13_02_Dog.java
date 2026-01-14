//#구체클래스 #생성자초기화 #this키워드 #오버라이딩완료 #Day13
package chapter09;

/*
[구체 클래스 완성]
- Animal의 추상 메서드 sound()를 구현
- 이제 객체 생성 가능 (new Day13_02_Dog())
*/
public class Day13_02_Dog extends Day13_02_Animal {

// [생성자]
// Dog 객체 생성 시 자동 실행
// 부모의 kind 변수를 "포유류"로 초기화
// 반환 타입 없음 (void도 없음)
	public Day13_02_Dog() {
		this.kind = "포유류"; // this = 생성된 Dog 객체 자신
	}

// [추상 메서드 구현]
// Animal의 sound()를 Dog 버전으로 구체화
// 반환 타입(void) 반드시 부모와 일치해야 함
// @Override로 오버라이딩임을 명시 (생략 가능하지만 권장)
	@Override
	public void sound() {
		System.out.println("멍멍~~~~~~~");
	}

}
