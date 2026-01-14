//#인터페이스 #추상메서드 #default메서드 #static메서드 #private메서드 #상수자동 #Day13
package chapter10.Interface;

/*
[인터페이스란?]
- 클래스가 구현해야 할 메서드들의 "계약서"
- 객체 생성 불가 (new Calc() 불가)
- 다중 구현 가능 (class A implements B, C, D)
- Java 8부터 default, static 메서드 허용
- Java 9부터 private 메서드 허용
*/
public interface Day13_01_Calc {

	/*
	 * [멤버변수 = 상수] - 인터페이스의 모든 변수는 자동으로 public static final - 
	 * public: 어디서든 접근 가능 - static: 객체 생성 없이 클래스명으로 접근 (Calc.PI) - final: 값 변경 불가 (상수)
	 * - 명시적으로 써도 되고 생략해도 컴파일러가 자동 추가
	 */
	public static final double PI = 3.14; // 명시적 작성
	int ERROR = -9999999; // 생략해도 자동으로 public static final 붙음

	/*
	 * [추상 메서드 - 인터페이스의 기본] - Body({}) 없이 세미콜론(;)으로 끝남 - 자동으로 public abstract 붙음 (생략	가능)
	 * - 구현 클래스에서 반드시 오버라이딩 필요 - 주의: default 접근제어자(아무것도 안 쓴 것)와 다름! → 인터페이스
	 * 메서드는 무조건 public
	 */
	int add(int num1, int num2); // 자동으로 public abstract int add(...)

	int substaract(int num1, int num2);

	int times(int num1, int num2);

	int divide(int num1, int num2);

	/*
	 * [일반 메서드 사용 불가 - Java 7까지] - 인터페이스는 "계약서"이므로 구현부 있는 메서드 불가 - Java 8부터 default,
	 * static으로만 가능
	 */

	// public void display() { } // ❌ 오류: default나 static 없이 Body 불가

	/*
	 * [default 메서드 - Java 8+] - default 키워드 필수 (접근제어자 아님!) - Body({}) 있음 (구현부 제공) -
	 * 구현 클래스에서 오버라이딩 선택 (안 해도 됨) - 자동으로 public (명시 안 해도 됨) - - 용도: 기존 인터페이스에 새 기능
	 * 추가 시 하위 호환성 유지 - private 메서드 호출 가능
	 */
	default void description() {
		myMethod(); // private 메서드 호출 가능
		System.out.println("정수 계산기");
	}

	/*
	 * [static 메서드 - Java 8+] - static 키워드 필수 - Body({}) 있음 (구현부 제공) - 객체 생성 없이
	 * 인터페이스명.메서드명() 호출 - 오버라이딩 불가 (상속 안 됨) - private static 메서드 호출 가능
	 */
	static int total(int[] arr) {
		int total = 0;

		for (int i : arr) { // 향상된 for문: arr의 요소를 i에 하나씩 담음
			total += i;
		}
		myStaticMethod(); // private static 메서드 호출
		return total;
	}

	/*
	 * [private 메서드 - Java 9+] - 인터페이스 내부에서만 사용 가능 - default 메서드나 다른 private 메서드에서 호출용 - 코드 중복 제거 목적 
	 * - 주의: static 메서드에서는 호출 불가 → private는 인스턴스 메서드 (힙 메모리) → static은 메타스페이스(클래스 영역) → 메모리 영역이 달라서 접근 불가
	 */
	private void myMethod() {
		System.out.println("private 메서드");
	}

	/*
	 * [private static 메서드 - Java 9+] - 정적 메서드 내부에서만 사용 - 객체 생성 없이 존재
	 * - static 메서드나 다른 private static에서 호출용
	 */
	private static void myStaticMethod() {
		System.out.println("private static 메서드");
	}

}// interface
