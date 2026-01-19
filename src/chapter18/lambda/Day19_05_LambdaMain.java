//#apply #BiFunction #중요
package chapter18.lambda;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;

public class Day19_05_LambdaMain {

	public static void main(String[] args) {

		// 두 개의 인자를 받아서 합 리턴
		BiFunction<Integer, Integer, Integer> f1 = (x, y) -> x + y;
		System.out.println("15와 24의 합은: " + f1.apply(15, 24));

		// 두 개의 String을 받아서 하나의 문자열로 합하여 리턴
		BiFunction<String, String, String> f2 = (s1, s2) -> s1.concat(s2);
		System.out.println(f2.apply("람다", "식"));

		// 두 개의 인자를 받아서 큰 수 리턴
		BiConsumer<Integer, Integer> f3 = (x, y) -> System.out.println(x > y ? x : y);
		System.out.print("10과 9 중 큰 수 출력: ");
		f3.accept(10, 9);

		// 매개변수(인자)로 받은 문자열과 숫자가 동일한 크기 인지 판별
		BiPredicate<String, Integer> f4 = (x, y) -> x.length() == y;
		System.out.println("apple은 5자이다: "+f4.test("apple", 5));
		System.out.println("fineapple은 5자이다: "+f4.test("fineapple", 5));

	}

}
// 여기서부터는 그냥 암기네. BiFunction도 알아야 하고, apply도 알아야 하고
// 근데 BiFunction<Integer, Integer, Integer>에서 <Integer, Integer, Integer>는 왜 필요한 거임?
// concat은 String 클래스에서 주는 거임.
// accept는 또 뭐야. BiConsumer는 또 뭐고?
// 그리고 f1이랑 f3에서 똑같이 x, y를 쓰는데 오류가 안 나는 이유는 또 뭐고
// test는 또 뭐야? BiPredicate는 또 뭐고?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_05_LambdaMain.java
//주제: 자바 표준 함수형 인터페이스 (BiFunction, BiConsumer, BiPredicate)
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - 자바 표준 함수형 인터페이스]
//→ 자바는 java.util.function 패키지에 자주 쓰는 함수형 인터페이스를 미리 만들어 뒀습니다.
//→ BiFunction, BiConsumer, BiPredicate는 "두 개 인자 받는" 표준 인터페이스로, 직접 인터페이스를 만들지 않고도 람다식을 바로 쓸 수 있게 해 줍니다.
//
//1. "여기서부터는 그냥 암기네. BiFunction도 알아야 하고, apply도 알아야 하고"
//→ 설명: BiFunction은 "두 개 받아서 하나 리턴"하는 패턴이 자주 쓰여서 자바가 미리 만들어 둔 인터페이스입니다. 매번 interface 만드는 게 귀찮으니까 표준으로 제공하는 겁니다. apply는 BiFunction의 메서드 이름인데, "이 함수를 실행해라"라는 의미입니다. Function, BiFunction 같은 함수형 인터페이스는 전부 apply를 씁니다.
//→ 관련 코드: BiFunction<Integer, Integer, Integer> f1 = (x, y) -> x + y;
//
//2. "BiFunction<Integer, Integer, Integer>에서 <Integer, Integer, Integer>는 왜 필요한 거임?"
//→ 설명: BiFunction은 제네릭 인터페이스라서 "첫 번째 인자 타입, 두 번째 인자 타입, 리턴 타입"을 명시해야 합니다. <첫 번째, 두 번째, 리턴> 순서입니다. 예를 들어 BiFunction<String, Integer, Boolean>이면 "String과 Integer를 받아서 Boolean을 리턴"한다는 뜻입니다. 이걸 안 쓰면 컴파일러가 타입을 모르니까 오류가 납니다.
//→ 관련 코드: BiFunction<Integer, Integer, Integer> f1
//
//3. "concat은 String 클래스에서 주는 거임."
//→ 판단: 맞음
//→ 설명: concat은 String 클래스의 인스턴스 메서드로, 문자열 끝에 다른 문자열을 붙여서 새 문자열을 만듭니다. s1.concat(s2)는 s1 + s2와 같은 결과입니다.
//→ 관련 코드: s1.concat(s2)
//
//4. "accept는 또 뭐야. BiConsumer는 또 뭐고?"
//→ 설명: BiConsumer는 "두 개 받아서 아무것도 리턴 안 함(void)"인 인터페이스입니다. Consumer 계열은 결과를 리턴하지 않고 내부에서 출력이나 상태 변경만 합니다. accept는 BiConsumer의 메서드 이름인데, "받아들여서 실행해라"라는 뜻입니다. BiFunction은 apply, BiConsumer는 accept, BiPredicate는 test 이렇게 메서드 이름이 정해져 있습니다.
//→ 관련 코드: BiConsumer<Integer, Integer> f3 = (x, y) -> System.out.println(x > y ? x : y);
//
//5. "f1이랑 f3에서 똑같이 x, y를 쓰는데 오류가 안 나는 이유는 또 뭐고"
//→ 설명: 람다식의 매개변수는 "람다 블록 안에서만 유효한 지역 변수"입니다. f1의 x, y와 f3의 x, y는 서로 다른 스코프(범위)에 있어서 이름이 같아도 충돌하지 않습니다. 마치 메서드 A와 메서드 B에서 둘 다 int i를 쓸 수 있는 것과 같습니다.
//→ 관련 코드: (x, y) -> ... / (x, y) -> ...
//
//6. "test는 또 뭐야? BiPredicate는 또 뭐고?"
//→ 설명: BiPredicate는 "두 개 받아서 true/false 리턴"하는 인터페이스입니다. Predicate 계열은 조건 검사용으로, 항상 boolean을 리턴합니다. test는 BiPredicate의 메서드 이름으로, "조건을 검사해라"라는 뜻입니다. 실무에서는 필터링, 유효성 검사, if 조건 분리할 때 많이 씁니다.
//→ 관련 코드: BiPredicate<String, Integer> f4 = (x, y) -> x.length() == y;
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• BiFunction<T, U, R> - 두 개 인자(T, U)를 받아서 하나(R)를 리턴하는 표준 함수형 인터페이스
//└ 메서드: R apply(T t, U u) - "함수를 적용해라"
//• BiConsumer<T, U> - 두 개 인자를 받아서 void 리턴(소비만 함)하는 표준 함수형 인터페이스
//└ 메서드: void accept(T t, U u) - "받아들여서 실행해라"
//• BiPredicate<T, U> - 두 개 인자를 받아서 boolean 리턴(조건 검사)하는 표준 함수형 인터페이스
//└ 메서드: boolean test(T t, U u) - "조건을 검사해라"
//• concat(String str) - String 클래스 메서드로, 문자열 끝에 다른 문자열을 붙여서 새 문자열 반환
//• 람다 매개변수 스코프 - 람다식 안에서만 유효한 지역 변수이므로, 여러 람다가 같은 변수명을 써도 충돌 안 남
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 자바 표준 함수형 인터페이스 요약
//- Function<T, R> - 하나 받아서 하나 리턴, 메서드는 apply
//- BiFunction<T, U, R> - 두 개 받아서 하나 리턴, 메서드는 apply
//- Consumer<T> - 하나 받아서 void, 메서드는 accept
//- BiConsumer<T, U> - 두 개 받아서 void, 메서드는 accept
//- Predicate<T> - 하나 받아서 boolean, 메서드는 test
//- BiPredicate<T, U> - 두 개 받아서 boolean, 메서드는 test
//- Supplier<T> - 아무것도 안 받고 하나 리턴, 메서드는 get
//• 이 인터페이스들을 쓰면 직접 @FunctionalInterface를 만들지 않아도 됩니다.
//• 스트림 API, Optional, 콜백 패턴에서 이 인터페이스들이 매우 자주 쓰입니다.
//└ 검색어: "java standard functional interfaces", "java BiFunction BiConsumer BiPredicate 차이", "자바 함수형 인터페이스 정리"
