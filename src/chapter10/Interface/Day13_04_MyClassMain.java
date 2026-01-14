//#타입별업캐스팅 #인터페이스타입 #다형성 #Day13
package chapter10.Interface;

public class Day13_04_MyClassMain {

	public static void main(String[] args) {

		// 실제 객체 생성 (Myclass 타입)
		Day13_04_Myclass mClass = new Day13_04_Myclass();


		/*
		 * [1. X 타입으로 업캐스팅] - xClass는 "X 인터페이스 타입" 변수 (클래스 타입 아님!) - X에 정의된 메서드만 호출 가능 -
		 * x() ✅, y() ❌, myMethod() ❌
		 */
		Day13_04_X xClass = mClass; // 업캐스팅 (자동)
		xClass.x();
		// xClass.y(); // ❌ 컴파일 에러 (X에 없음)
		

		/*
		 * [2. Y 타입으로 업캐스팅] - yClass는 "Y 인터페이스 타입" 변수 - Y에 정의된 메서드만 호출 가능 - y() ✅, x()
		 * ❌, myMethod() ❌
		 */
		Day13_04_Y yClass = mClass; // 업캐스팅
		yClass.y();
		// yClass.x(); // ❌ 에러

		
		/*
		 * [3. MyInterface 타입으로 업캐스팅] - iClass는 "MyInterface 인터페이스 타입" 변수 - MyInterface
		 * = X + Y + MyInterface이므로 - myMethod(), x(), y() 모두 호출 가능 ✅
		 */
		Day13_04_MyInterface iClass = mClass; // 업캐스팅
		iClass.myMethod(); // ✅
		iClass.x(); // ✅ (X에서 상속받음)
		iClass.y(); // ✅ (Y에서 상속받음)

		
		/*
		 * [왜 =mClass 과정이 필요한가?] - 타입 변환(업캐스팅)을 하기 위해서 - mClass 객체를 여러 인터페이스 타입으로 바라보는
		 * 실습 - - 실무 활용: public void useX(X x) { x.x(); } // X 기능만 필요 useX(mClass); //
		 * Myclass를 X 타입으로 전달
		 */

		


	}

}
