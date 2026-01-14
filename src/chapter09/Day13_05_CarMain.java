//#템플릿메서드실행 #다형성 #추상클래스타입선언 #참조변수 #Day13
package chapter09;

public class Day13_05_CarMain {

	public static void main(String[] args) {

		// [방법 1: 자식 타입으로 선언]
		Day13_05_ManualCar manualCar = new Day13_05_ManualCar();
		Day13_05_AICar aiCar = new Day13_05_AICar();

		System.out.println("===== ManualCar =====");
		manualCar.run(); // 템플릿 메서드 실행 (순서 고정)

		System.out.println("\n===== AICar =====");
		aiCar.run();

		// [방법 2: 매개변수 다형성 활용]
		System.out.println("\n===== ManualCar =====");
		run(manualCar); // 이미 생성된 객체 전달

		System.out.println("\n===== AICar =====");
		run(aiCar);
		// run(new Day13_05_AICar()); 이렇게 익명 객체로 전달도 가능

		/*
		 * [방법 3: 부모 타입으로 선언 - 다형성] - Car는 추상클래스이므로 new Car() 불가 - 하지만 Car 타입 변수 선언은 가능
		 * - 자식 객체를 부모 타입 변수에 담기 (업캐스팅) - 주의: Car 타입으로 선언하면 Car에 있는 메서드만 호출 가능
		 * (ManualCar만의 추가 메서드가 있어도 접근 불가)
		 */
		System.out.println("\n===== ManualCar =====");
		Day13_05_Car mycar = new Day13_05_ManualCar();
		mycar.run(); // 실제로는 ManualCar의 drive, stop 실행됨

		System.out.println("\n===== AICar =====");
		Day13_05_Car hiscar = new Day13_05_AICar();
		hiscar.run();

	}

	/*
	 * [static 메서드 - 매개변수 다형성] - Car 타입 하나로 모든 자식 객체 받기 가능 - c는 참조 변수: 전달받은 객체의 주소를
	 * 저장 - c.run() 호출 시 실제 객체(ManualCar or AICar)의 메서드 실행
	 */
	public static void run(Day13_05_Car c) {
		c.run(); // 템플릿 메서드 실행
	}

}// class
