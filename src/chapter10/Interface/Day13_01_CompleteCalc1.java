//#추상클래스 #부분구현 #implements #중간단계 #Day13
package chapter10.Interface;

/*
[추상 클래스를 중간 단계로 활용]
- 인터페이스의 추상 메서드 4개 중 2개만 구현
- 나머지는 자식(CompleteCalc2)이 구현하도록 위임
- abstract 키워드로 "아직 미완성"임을 명시
- 
- 왜 이렇게?
  → 공통 메서드(add, subtract)는 여기서 구현
  → 고급 기능(times, divide)은 자식마다 다르게 구현
*/
public abstract class Day13_01_CompleteCalc1 implements Day13_01_Calc {

// implements: "Calc 인터페이스를 구현하겠다"는 키워드
// extends는 클래스 상속, implements는 인터페이스 구현

	@Override
	public int add(int num1, int num2) {
		return num1 + num2;
	}

	@Override
	public int substaract(int num1, int num2) {
		return num1 - num2;
	}

// times, divide는 구현 안 함 → 여전히 추상 메서드
// abstract 클래스이므로 객체 생성 불가

}
