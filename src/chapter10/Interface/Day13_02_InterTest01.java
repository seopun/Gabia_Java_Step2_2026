//#인터페이스 #변수는상수 #메서드는추상 #자동public #오후수업시작 #Day13
package chapter10.Interface;

/*
[인터페이스의 기본 규칙]
- 모든 변수는 자동으로 public static final (상수)
- 모든 메서드는 자동으로 public abstract (추상 메서드)
- 키워드 생략 가능하지만 컴파일러가 자동으로 추가
*/
public interface Day13_02_InterTest01 {

	/*
	 * [멤버변수 = 상수] - 선언과 동시에 자동으로 public static final 붙음 - final: 값 변경 불가 (상수) -
	 * static: 객체 생성 없이 인터페이스명.변수명으로 접근 가능 - public: 어디서든 접근 가능 - - 명시적으로 final만 써도
	 * 나머지(public static)는 자동 추가됨
	 */
	final int A = 100;
// 실제로는: public static final int A = 100;

	/*
	 * [추상 메서드] - abstract 키워드 생략 가능 (자동으로 붙음) - public도 생략 가능 (자동으로 붙음) - Body({})
	 * 없이 세미콜론(;)으로 끝남 - 구현 클래스에서 반드시 오버라이딩 필요 - - 주의: "바디가 있는 메서드는 public 사용 못 함"이
	 * 아니라 → 인터페이스에서 바디 있는 메서드는 default나 static 키워드 필수 → 일반 메서드(바디만 있는 것)는 인터페이스에 올
	 * 수 없음 (Java 7까지)
	 */
	abstract int getA();
// 실제로는: public abstract int getA();

// int getA();  ← 이렇게만 써도 자동으로 public abstract 붙음

}
