package chapter08;

public class Day12_08_Car {

	//멤버변수
	public int speed;

	
	// 생성자
	// 기본 생성자 생략됨 (컴파일러가 자동 생성)
	
	
	//메서드
	public void speedUp() { 
		// void: 리턴값이 없음(공허함). 실행만 하고 결과를 뱉지 않음.
		// 매개변수 없음: 괄호 안에 재료를 넣을 필요가 없음.
		speed += 1;
	}//speedUp()
	
	public final void stop() { 
		// [final 메서드]
		// "이건 내가 딱 정했으니까 토 달지 마."
		// final이 붙으면 '최종' 버전이라는 뜻. 자식이 상속은 받을 수 있지만, 오버라이딩(수정/리모델링)은 절대 불가능.
		System.out.println("자동차가 멈춥니다.");
		speed=0;
	}//stop()
	
	
}//class
