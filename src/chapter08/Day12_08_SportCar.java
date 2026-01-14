package chapter08;

public class Day12_08_SportCar extends Day12_08_Car {

	@Override
	public void speedUp() {
		speed += 10;
		System.out.println("speed: " + speed);
	}

	
	/*
	@Override
	public void stop() { 
		System.out.println("스포츠카가 멈춥니다.");
		speed=0;
	}
	*/ 
	// -> 에러 발생: 부모의 stop()에 'final' 딱지가 붙어있음.
	// -> "재정의(Override) 금지". 그냥 주는 대로 써야 함.

	
	// [메인 메서드]
	// 여기는 프로그램을 '실행'하는 곳. 위에서 만든 설계도를 가지고 노는 놀이터.
	public static void main(String[] args) {

		Day12_08_SportCar ac = new Day12_08_SportCar();
		ac.speedUp();
		
		// 부모한테 물려받은 final 메서드 실행 -> 수정 없이 그대로 실행됨
		ac.stop();

	}// main

}

// [질문 답변] "왜 메서드는 main 밖에서만 성립하지?"
// -> 메서드를 만드는 건 '설계도(Class)'를 그리는 작업이고, main은 그 설계도를 바탕으로 '로봇(객체)'을 작동시키는 곳임.
// -> 자바 문법상 메서드 안에 또 다른 메서드를 정의할 수 없음. (설계는 설계도 영역에서만!)
