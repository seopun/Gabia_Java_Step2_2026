//#매개변수다형성 #익명객체 #정적메서드 #void통일성 #Day13
package chapter09;

public class Day13_02_AnimalMain {

	public static void main(String[] args) {

		// [익명 객체 활용]
		// new Day13_02_Dog()를 변수에 담지 않고 바로 메서드에 전달
		// 일회성 사용: 메서드 실행 후 객체 자동 소멸
		animalSound(new Day13_02_Dog()); // 출력: 멍멍~~~~~~~
		animalSound(new Day13_02_Cat()); // 출력: 야~~~~~~옹

		/*
		 * [비교: 변수에 담는 방식] Day13_02_Animal dog = new Day13_02_Dog(); animalSound(dog);
		 * animalSound(dog); // 같은 객체 재사용 가능 → 같은 객체를 여러 번 써야 할 때 사용
		 */
	}

// [매개변수 다형성 핵심]
// Day13_02_Animal 타입 하나로 Dog, Cat, Bird 등 모든 자식 객체 받기 가능
// 메서드 반환 타입 void: 추상 메서드가 void였으므로 통일
// static: main에서 객체 생성 없이 바로 호출하기 위함
	public static void animalSound(Day13_02_Animal a) {

		// [다형성 실행 원리]
		// 실제 실행되는 건 전달된 객체의 오버라이딩된 메서드
		// a가 Dog 객체면 → Dog의 sound() 실행
		// a가 Cat 객체면 → Cat의 sound() 실행
		// 이것을 "동적 바인딩" 또는 "런타임 다형성"이라고 함
		a.sound();
	}

}
