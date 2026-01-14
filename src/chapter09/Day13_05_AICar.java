//#구체클래스 #자율주행 #오버라이딩완료 #Day13
package chapter09;

/*
[자율 주행 자동차]
- AI가 자동으로 운전하는 방식 구현
*/
public class Day13_05_AICar extends Day13_05_Car {

// AI가 자율 주행하는 방식
	@Override
	public void drive() {
		System.out.println("자율 주행합니다");
		System.out.println("자동차가 스스로 방향을 전환합니다");
	}

// AI가 자동으로 정지
	@Override
	public void stop() {
		System.out.println("스스로 정지 합니다");
	}

}
