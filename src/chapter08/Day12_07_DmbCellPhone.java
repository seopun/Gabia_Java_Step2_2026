package chapter08;

public class Day12_07_DmbCellPhone extends Day11_07_CellPhone {

	// [필드]
	int channel;

	
	// [생성자]
	public Day12_07_DmbCellPhone(int channel, String model, String color) {
		// super(); <- 에러 발생 원인: 부모(CellPhone)에 기본 생성자가 없어서 호출 불가능.
		
		// [해결 방법] 부모가 가진 생성자 형태(문자열 2개 받는 것)에 맞춰서 명시적으로 호출해야 함.
		super(model,color);
		// 매개변수 개수가 맞지 않으면 모호성에 빠질 수 있음. (강사님 말씀대로 명시적으로 지정 필요)
		// 부모 클래스에 기본 생성자를 만들어주면 이런 모호성에 빠지지 않음.
		this.channel = channel;
		this.model = model; // 부모 필드 상속받음
		this.color = color; // 부모 필드 상속받음

	}

	
	// [메서드]
	void turnOnDmb() {
		System.out.println("채널 " + channel + "번 DMB 방송 수신을 시작합니다.");
	};

	void changeChannelDmb(int channel) {
		this.channel = channel;
		System.out.println("채널 " + channel + "번으로 바꿉니다.");
	}

	void turnOffDmb() {
		System.out.println("DMB 방송 수신을 멈춥니다.");
	};

}
