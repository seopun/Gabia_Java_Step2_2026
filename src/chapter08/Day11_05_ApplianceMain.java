//2026.01.05. 수업한 마지막 class. Appliance, Washer, TV랑 같이 볼 것
package chapter08;

public class Day11_05_ApplianceMain {

	public static void main(String[] args) {
		// ==========================================
        // 1. 다형성(Polymorphism) - 업캐스팅
        // ==========================================
		// '다형성': 하나의 리모컨으로 여러 제품을 돌려 쓰는 것.
        // TV 객체를 만들지만, 변수는 부모인 Appliance 타입에 담음.
        // 이렇게 하면 'TV'가 아니라 '가전제품(Appliance)'으로서 다루게 됨.
		Day11_05_Appliance tv = new Day11_05_TV("Samsung");
		// TV tv = new TV("Samsung");도 됨. 그러나 업캐스팅이 더 권장됨.
        // '업캐스팅': 부모 그릇에 자식 담기. 나중에 코드를 유연하게 바꾸기 좋음.
		
		Day11_05_Appliance washer = new Day11_05_Washer("LG");
		
        // ==========================================
        // 2. 메서드 오버라이딩과 동적 바인딩
        // ==========================================
        // 겉보기 타입은 Appliance지만, 실제 메모리에 있는 건 TV 객체임.
        // 실행 시점에 실제 객체(TV)를 확인해서 TV의 turnOn()을 실행함.
		
		tv.turnOn();
		// (각주: 변수 타입(Appliance)보다 실제 들어있는 객체(TV)가 우선임.
		//이걸 '동적 바인딩-"껍데기는 부모지만, 알맹이는 자식이라서 자식 행동을 한다"'라 함.)
		System.out.println("-----------------------");
		washer.turnOn();
		
		
		System.out.println("-----------------------");
        // ==========================================
        // 3. 다형성의 진짜 장점: 이종 집합 관리
        // ==========================================
        // 서로 다른 자식들(TV, Washer)을 'Appliance'라는 이름으로 한 방에 묶음.
        Day11_05_Appliance[] list = new Day11_05_Appliance[3]; 
        // (각주: 다형성이 없으면 TV배열 따로, 세탁기배열 따로 만들어야 해서 관리하기 빡셈.)
		
		list[0] = new Day11_05_Washer("LG");
		list[1] = new Day11_05_TV("Samsung");
		list[2] = new Day11_05_Washer("Daewoo"); 
		
		// 향상된 for문으로 일괄 처리
		for(Day11_05_Appliance a:list) {
			a.turnOff();
		}//for

		
	}//main

}//class
