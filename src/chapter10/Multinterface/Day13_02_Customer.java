//#다중인터페이스구현 #default메서드충돌해결 #Day13
package chapter10.Multinterface;

public class Day13_02_Customer implements Day13_02_Buy, Day13_02_Sell {

	@Override
	public void sell() {
		System.out.println("판매하기");
	}

	@Override
	public void buy() {
		System.out.println("구매하기");
	}

	/*
	[default 메서드 충돌 해결 - 핵심!]
	- Buy.order()와 Sell.order()가 충돌
	- 컴파일러: "어느 order()를 쓸지 모르겠어!" (모호성)
	- 해결: 반드시 오버라이딩으로 명확하게 정의
	- 추상 메서드 아니어도 충돌하면 오버라이딩 필수!
	*/
	@Override
	public void order() {
		System.out.println("고객 판매 주문");
		// 원하면 부모 호출도 가능:
		// Day13_02_Buy.super.order();
		// Day13_02_Sell.super.order();
	}

}//class
