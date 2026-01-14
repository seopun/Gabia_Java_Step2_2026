//2026.01.07. 마지막 class
//#다운캐스팅 #instanceof #업캐스팅 #Day13

package chapter10.Multinterface;

public class Day13_02_CustomerMain {

public static void main(String[] args) {

	// 실제 객체: Customer (모든 메서드 가짐)
	Day13_02_Customer customer = new Day13_02_Customer();
	
	/*
	[업캐스팅: Buy 타입으로]
	- Buy에 정의된 메서드만 호출 가능
	- buy(), order() ✅
	- sell(), sellorder() ❌
	*/
	System.out.println("-------Buy-------");
	Day13_02_Buy buyer = customer;  // 업캐스팅 (자동)
	buyer.buy();
	buyer.order();

	/*
	[업캐스팅: Sell 타입으로]
	- Sell에 정의된 메서드만 호출 가능
	- sell(), order(), sellorder() ✅
	- buy() ❌
	*/
	System.out.println("\n-------Sell-------");
	Day13_02_Sell seller = customer;  // 업캐스팅 (자동)
	seller.sell();
	seller.sellorder();
	seller.order();

	/*
	[다운캐스팅: 부모 → 자식]
	- seller는 Sell 타입 (부모)
	- Customer 타입(자식)으로 변환
	- 명시적 캐스팅 필요: (Customer)seller
	- instanceof로 안전성 확인 필수!
	*/
	if (seller instanceof Day13_02_Customer) {
		// 다운캐스팅: 명시적으로 타입 지정
		Day13_02_Customer customer2 = (Day13_02_Customer) seller;
		System.out.println("\n-------Down Casting-------");
		customer2.buy();        // ✅ Customer는 모든 메서드 가짐!
		customer2.sell();       // ✅
		customer2.sellorder();  // ✅
		customer2.order();      // ✅

	}

}

}

/*
================ 추가 설명 ================

[1. default 메서드 충돌]
- 두 인터페이스에 같은 이름 메서드 있으면
- 구현 클래스에서 반드시 오버라이딩
- 안 하면 컴파일 에러: "모호성"

원하는 부모 메서드 호출:
@Override
public void order() {
    Day13_02_Buy.super.order();     // "구매 주문"
    Day13_02_Sell.super.order();    // "판매 주문"
    System.out.println("둘 다 실행!");
}


[2. 업캐스팅 vs 다운캐스팅]

업캐스팅 (안전):
Customer → Sell (자동)
- 접근 제한: Sell 메서드만

다운캐스팅 (위험):
Sell → Customer (명시적)
- 접근 확대: 모든 메서드
- instanceof로 확인 필수!


[3. 왜 다운캐스팅이 위험한가?]

// 위험한 예
Day13_02_Sell seller = new SomeOtherClass();  // Customer 아님!
Day13_02_Customer customer2 = (Day13_02_Customer) seller;  
// 💥 런타임 에러! ClassCastException

// 안전한 예
if (seller instanceof Day13_02_Customer) {  // 확인
    Day13_02_Customer customer2 = (Day13_02_Customer) seller;
    // ✅ 안전
}


[4. 실무에서는?]
- 업캐스팅: 자주 씀 (다형성)
- 다운캐스팅: 거의 안 씀 (위험, 설계 문제)
- instanceof 체크: 필수!


[5. instanceof]
- 연산자: instanceof 
- 결과: true 또는 false (참고로 boolean은 타입의 한 종류)
- 용도: 타입 확인

형식:
객체 instanceof 타입
*/
