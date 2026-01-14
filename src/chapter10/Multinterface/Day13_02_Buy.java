//#Buy인터페이스 #default메서드 #order충돌 #Day13
package chapter10.Multinterface;

public interface Day13_02_Buy {

	void buy();

	// default 메서드 (Java 8+)
	// Sell 인터페이스에도 같은 이름 있음 → 충돌 발생!
	default void order() {
		System.out.println("구매 주문");
	}

}
