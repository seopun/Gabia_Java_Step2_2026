//#구현클래스 #다중상속받은인터페이스구현 #Day13
package chapter10.Interface;

public class Day13_04_Myclass implements Day13_04_MyInterface {

	// X 인터페이스의 메서드 구현
	@Override
	public void x() {
		System.out.println("x()");
	}

	// Y 인터페이스의 메서드 구현
	@Override
	public void y() {
		System.out.println("y()");
	}

	// MyInterface의 메서드 구현
	@Override
	public void myMethod() {
		System.out.println("myMethod()");
	}

}


/*
[MyInterface 구현]
- MyInterface만 implements하면
- X, Y, MyInterface의 모든 메서드를 구현해야 함
- 
- MyInterface가 X, Y를 extends 했으므로
- MyInterface = X + Y + MyInterface
- 총 3개 메서드 구현 필요: x(), y(), myMethod()
*/