package chapter08;

public class Day12_06_Child extends Day12_06_Parent{
	//보이지 않을 뿐, 부모 클래스의 기본 생성자 new Parent()가 포함되어 있음
	
	@Override // 어노테이션(Annotation).
	public void method2() {
		//super.method2();를 지움으로 부모의 메서드를 지우고, 자식의 메서드를 덮어씌움.
		System.out.println("Child-method2()");
	}

	public void method3() {
		System.out.println("Child-method3()");
	}

	
	// 오버로딩과 오버라이드의 차이점.
	//?


	
	
	
	
	
	
	
	
	
	
	
}//class
