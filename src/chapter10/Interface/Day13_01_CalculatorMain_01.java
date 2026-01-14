//#인터페이스다형성 #static메서드호출 #타입제한 #Day13
package chapter10.Interface;

public class Day13_01_CalculatorMain_01 {

	public static void main(String[] args) {

		int num1 = 10;
		int num2 = 5;

		/*
		 * [다형성: 부모 타입으로 선언] - Calc 타입 변수에 CompleteCalc2 객체 담기 - 장점: 나중에 다른
		 * 계산기(ScientificCalc)로 교체 쉬움 - 단점: Calc에 있는 메서드만 호출 가능
		 *  → showInfo()는 CompleteCalc2에만 있으므로 호출 불가
		 */
		Day13_01_Calc calc = new Day13_01_CompleteCalc2();

		System.out.println("----default Method----");
		calc.description(); // 오버라이딩된 버전 실행
		System.out.println();

		/*
		 * [static 메서드 호출] - 인터페이스명.메서드명() 형태 - 객체 생성 없이 호출 (static이므로) - 오버라이딩 불가 (상속 안 됨)
		 */
		System.out.println("----static Method----");
		int[] arr = { 1, 2, 3, 4, 5 };
		System.out.println("1~5까지의 합: " + Day13_01_Calc.total(arr));
		System.out.println();

		/*
		 * [인터페이스 메서드 호출] - add, subtract는 CompletCalc1에서 구현 - times, divide는
		 * CompleteCalc2에서 구현 - 하지만 calc 입장에서는 모두 Calc의 메서드
		 */
		System.out.println("----interface Method----");
		System.out.println("num1 + num2: " + calc.add(num1, num2));
		System.out.println("num1 - num2: " + calc.substaract(num1, num2));
		System.out.println("num1 X num2: " + calc.times(num1, num2));
		System.out.println("num1 / num2: " + calc.divide(num1, num2));
		System.out.println();

		/*
		 * [다형성의 한계] calc.showInfo(); // ❌ 오류! → calc는 Calc 타입이므로 Calc에 있는 메서드만 호출 가능 →
		 * showInfo()는 CompleteCalc2에만 있음
		 */

		/*
		 * [자식 타입으로 새로 선언] - CompleteCalc2 타입이므로 모든 메서드 접근 가능 - 다형성 포기, 유연성 감소
		 */
		System.out.println("----child Method----");
		Day13_01_CompleteCalc2 calc2 = new Day13_01_CompleteCalc2();
		calc2.showInfo(); // ✅ 가능

	}

}
