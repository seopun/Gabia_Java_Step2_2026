//#구체클래스 #인터페이스완전구현 #오버라이딩 #Day13
package chapter10.Interface;

/*
[최종 구현 클래스]
- CompletCalc1을 상속받아 나머지 메서드 구현
- 모든 추상 메서드 완성 → 객체 생성 가능
*/
public class Day13_01_CompleteCalc2 extends Day13_01_CompleteCalc1 {

// 부모가 구현 안 한 나머지 메서드 구현
	@Override
	public int times(int num1, int num2) {
		return num1 * num2;
	}

	/*
	 * [ERROR 상수 활용] - Calc.ERROR로 접근 가능한 이유: → 인터페이스 변수는 자동으로 public static final
	 *  → static이므로 객체 생성 없이 클래스명.변수명으로 접근
	 */
	@Override
	public int divide(int num1, int num2) {
		if (num2 != 0) {
			return num1 / num2;
		} else {
			return Day13_01_Calc.ERROR; // 인터페이스의 상수 (static이므로 가능)
		}
		// try-catch는 예외 처리 문법 (나중에 배움)
	}

	/*
	 * [default 메서드 오버라이딩] - default 메서드는 오버라이딩 선택 가능 - super.description():
	 * 부모(인터페이스)의 default 메서드 호출 - 자동으로 public으로 변환: 
	 * 인터페이스 메서드가 public이므로 → 오버라이딩 시 접근 범위를 좁힐 수 없음 (public → private 불가)
	 */
	@Override
	public void description() {
		super.description(); // 부모의 "정수 계산기" 출력 + private 메서드 실행
		System.out.println("공학용 계산기 추가합니다");
	}

	/*
	 * [자식만의 추가 메서드] - 인터페이스나 부모에 없는 새로운 메서드 - 다형성(Calc 타입) 사용 시 호출 불가
	 *  → Calc calc = new CompleteCalc2(); → calc.showInfo(); ❌ (Calc에 없음)
	 */
	public void showInfo() {
		System.out.println("Calc 인터페이스를 구현하였습니다");
	}

}
