//#Sell인터페이스 #default메서드 #order충돌 #Day13
package chapter10.Multinterface;

public interface Day13_02_Sell {

	void sell();

	// Buy에도 order()가 있음 → 구현 클래스에서 반드시 오버라이딩!
	default void order() {
		System.out.println("판매 주문");
	}

	default void sellorder() {
		System.out.println("판매 주문");
	}

}
