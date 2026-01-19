//#
package chapter18.lambda;

public class Day19_04_StringConCatimpleMain {

	public static void main(String[] args) {

		String s1 = "Hello";
		String s2 = "World";

		// 인스턴수 변수 => 객체
		System.out.println("---인스턴스 변수 => 객체--");
		Day19_04_StringConCatImple concat1 = new Day19_04_StringConCatImple();
		concat1.makeString(s1, s2);

		System.out.println();

///==========================================================================

		// 람다식
		System.out.println("---람다식(익명의 메서드) 구현--");
		Day19_04_StringConcat concat2 = (s3, s4) -> System.out.println(s3 + ", " + s4);
		concat2.makeString("Hello", "World");

		System.out.println();

///==========================================================================		

		// 익명의 내부 클래스 방식
		Day19_04_StringConcat concat3 = new Day19_04_StringConcat() {

			@Override
			public void makeString(String x, String y) {

				System.out.println(x + ", " + y);
			}
		};
		concat3.makeString(s1, s2);

	}
}
// main을 먼저 보고 클래스랑 인터페이스를 만드는 식이었다. 클래스를 인터페이스로 만드는 바람에 애먹었다.
// 익명의 내부 클래스가 뭐더라.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_04_StringConcat.java / Day19_04_StringConCatImple.java / Day19_04_StringConCatimpleMain.java
//주제: 람다식, 익명 클래스, 인터페이스 구현 3가지 방식 비교
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 인터페이스 구현 3가지 방식]
//→ 동일한 함수형 인터페이스를 1) 일반 클래스로 구현, 2) 람다식으로 구현, 3) 익명 클래스로 구현하는 세 가지 방법을 비교하는 코드입니다.
//→ 자바 8 이전에는 1번과 3번만 가능했지만, 자바 8 이후로는 함수형 인터페이스에 한해 2번 람다식도 사용 가능합니다.
//
//1. "concat1.makeString(s1, s2);는 반환값이 없으니까 void"
//→ 판단: 맞음
//→ 설명: makeString이 void를 반환하므로 결과를 변수에 담거나 출력할 수 없고, 메서드 내부에서 System.out.println 같은 동작만 수행합니다.
//→ 관련 코드: public void makeString(String x, String y)
//
//2. "아, 인터페이스로는 인터페이스 상속 못 받지? 바보 짓하고 있었네."
//→ 판단: 틀림
//→ 설명: 인터페이스는 다른 인터페이스를 상속받을 수 있습니다. 다만 클래스와 달리 implements가 아니라 extends 키워드를 씁니다. 인터페이스끼리는 extends로, 클래스가 인터페이스를 구현할 때만 implements를 씁니다. 또한 인터페이스는 여러 개를 동시에 상속받을 수 있습니다(다중 상속 허용).
//→ 관련 코드: interface A extends B, C {} / class D implements A {}
//
//3. "main을 먼저 보고 클래스랑 인터페이스를 만드는 식이었다. 클래스를 인터페이스로 만드는 바람에 애먹었다."
//→ 설명: 실무에서도 "먼저 사용처를 설계하고 나서 인터페이스/클래스를 만드는" TDD(테스트 주도 개발) 방식을 많이 씁니다. 다만 인터페이스는 "계약"이고 클래스는 "구현체"이므로, "어떤 동작이 필요한가"를 먼저 정하면 인터페이스, "어떤 상태와 동작을 함께 가지는가"를 정하면 클래스로 만드는 식으로 구분하면 됩니다.
//→ 관련 코드: Day19_04_StringConcat(인터페이스) vs Day19_04_StringConCatImple(클래스)
//
//4. "익명의 내부 클래스가 뭐더라."
//→ 설명: 익명 클래스는 "이름 없는 일회용 클래스"로, new 인터페이스명() { 메서드 구현 } 형태로 선언과 동시에 인스턴스를 만듭니다. 주로 인터페이스나 추상 클래스를 한 번만 쓸 때 별도 클래스 파일을 만들지 않고 즉석에서 구현하는 용도로 씁니다. 람다식이 나오기 전까지는 콜백이나 이벤트 리스너를 익명 클래스로 많이 작성했습니다.
//→ 관련 코드: new Day19_04_StringConcat() { @Override ... }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Day19_04_StringConcat - 두 문자열을 받아서 출력하는 동작을 표현하는 함수형 인터페이스
//• Day19_04_StringConCatImple - 위 인터페이스를 일반 클래스로 구현한 구현체
//• 람다식 (s3, s4) -> System.out.println(...) - 함수형 인터페이스를 한 줄로 구현하는 방식
//• 익명 클래스 - 이름 없이 new 인터페이스명() { 구현 } 형태로 선언과 동시에 인스턴스를 만드는 일회용 클래스
//└ 어원: anonymous(익명의) + inner class(내부 클래스) = "이름 없는 즉석 구현"
//• interface extends - 인터페이스끼리 상속받을 때 사용하는 키워드(다중 상속 가능)
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 인터페이스는 다른 인터페이스를 extends로 여러 개 상속받을 수 있습니다(interface A extends B, C {}).
//• 클래스는 인터페이스를 implements로 구현하고, 다른 클래스를 extends로 상속받습니다(단일 상속만 가능).
//• 람다식과 익명 클래스는 같은 결과를 만들지만, 람다식은 함수형 인터페이스에만 쓸 수 있고 익명 클래스는 모든 인터페이스/추상 클래스에 쓸 수 있습니다.
//└ 검색어: "java interface extends", "자바 익명 클래스 람다 차이", "java anonymous inner class"

