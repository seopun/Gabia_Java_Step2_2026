//#추상클래스 #템플릿메서드 #final #실행순서고정 #Day13
package chapter09;

/*
[템플릿 메서드 패턴]
- 실행 순서는 부모가 정하고 (run 메서드)
- 세부 구현은 자식이 정하는 (drive, stop) 디자인 패턴
- "자동차는 시동-주행-정지-시동끄기 순서로 동작한다"는 틀을 강제
*/
public abstract class Day13_05_Car {

// [추상메서드]
// 자식 클래스마다 다르게 구현해야 하는 부분
	public abstract void drive(); // 주행 방식: 수동 vs 자율

	public abstract void stop(); // 정지 방식: 브레이크 vs 자동정지

// [일반메서드]
// 모든 자동차가 공통으로 사용하는 기능
	public void startCar() {
		System.out.println("시동을 켭니다.");
	}

	public void turnOff() {
		System.out.println("시동을 끕니다.");
	}

	/*
	 * [템플릿 메서드 - 핵심] - final 키워드: 자식 클래스에서 오버라이딩 불가 (재정의 금지) - 실행 순서 고정: startCar →
	 * drive → stop → turnOff - 자식이 run()을 함부로 바꿔서 순서를 무시하는 것을 방지 -
	 * "틀(template)은 변경 불가, 내용물만 바꿔라"는 철학
	 */
	public final void run() {
		startCar(); // 1. 시동 켜기 (공통)
		drive(); // 2. 주행하기 (자식마다 다름)
		stop(); // 3. 정지하기 (자식마다 다름)
		turnOff(); // 4. 시동 끄기 (공통)
	}

}
