//#인터페이스실행 #객체생성 #메서드호출 #상수반환 #Day13
package chapter10.Interface;

public class Day13_02_InterMain {

	public static void main(String[] args) {

		/*
		 * [구현 클래스로 객체 생성] - InterTest02는 구체 클래스 (모든 추상 메서드 구현 완료) - 객체 생성 가능 - - 다형성
		 * 사용도 가능: Day13_02_InterTest01 it = new Day13_02_InterTest02(); → 이 경우
		 * InterTest01에 있는 메서드만 호출 가능
		 */
		Day13_02_InterTest02 it = new Day13_02_InterTest02();

		/*
		 * [메서드 호출] - getA() 호출 → return A; 실행 - A는 final 상수 100 - 출력: getA(): 100
		 */
		System.out.println("getA(): " + it.getA());

		/*
		 * [상수 직접 접근도 가능] System.out.println("A: " + Day13_02_InterTest01.A); // 100
		 * System.out.println("A: " + it.A); // 100 (비권장, 객체로 static 접근)
		 */
	}

}
