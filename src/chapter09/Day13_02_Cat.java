//#구체클래스 #생성자초기화 #오버라이딩완료 #Day13
package chapter09;

/*
[Dog와 동일한 패턴]
- 생성자에서 kind 초기화
- sound() 메서드를 Cat만의 방식으로 구현
*/
public class Day13_02_Cat extends Day13_02_Animal {

// [생성자]
// Cat 객체 생성 시 kind를 "포유류"로 설정
// Dog와 동일한 로직이지만 각 객체마다 독립적으로 실행
	public Day13_02_Cat() {
		this.kind = "포유류";
	}

// [추상 메서드 구현]
// Animal의 sound()를 Cat 버전으로 구체화
// Dog와 메서드명은 같지만 출력 내용이 다름
	@Override
	public void sound() {
		System.out.println("야~~~~~~옹");
	}

}
