//#구현클래스 #implements #상수접근 #오버라이딩필수 #Day13
package chapter10.Interface;

public class Day13_02_InterTest02 implements Day13_02_InterTest01 {

	/*
	 * [오버라이딩 규칙] - 인터페이스 메서드는 public이므로 구현 시에도 public 필수 - 접근 범위를 좁힐 수 없음 (public →
	 * protected/default/private 불가) - @Override: 오버라이딩임을 명시 (생략 가능하지만 권장)
	 */
	@Override
	public int getA() { // public 생략하면 에러! (default 접근제어자가 되어 범위 축소)
		/*
		 * [상수 A 접근] - A는 인터페이스의 public static final 변수 - static이므로 객체 생성 없이 접근 가능 - 구현
		 * 클래스에서 그냥 A로 접근 가능 - Day13_02_InterTest01.A 로도 접근 가능 (명시적) - - final이므로 값 변경
		 * 불가: A = 200; ← 컴파일 에러
		 */
		return A; // 100 반환 (상수이므로 항상 100)
	}

}

/*
[인터페이스 구현 클래스]
- implements 키워드 사용 (extends 아님!)
- 인터페이스의 모든 추상 메서드 구현 필수
- 하나라도 구현 안 하면 abstract class로 선언해야 함
*/