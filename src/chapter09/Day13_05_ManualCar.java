//#구체클래스 #수동주행 #오버라이딩완료 #Day13
package chapter09;

/*
[수동 주행 자동차]
- 사람이 직접 운전하는 방식 구현
*/
public class Day13_05_ManualCar extends Day13_05_Car {

// 사람이 운전하는 방식
	@Override
	public void drive() {
		System.out.println("사람이 운전을 합니다.");
		System.out.println("사람이 핸들을 조작합니다.");
	}

// 사람이 브레이크로 정지
	@Override
	public void stop() {
		System.out.println("브레이크로 정지 합니다.");
	}

// run()은 오버라이딩 불가 (final이므로)
// startCar, turnOff는 부모 것 그대로 사용

}
