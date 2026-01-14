package chapter07;

public class StaticValueMain {

	public static void main(String[] args) {

		// 객체생성
		StaticValue_02 obj1 = new StaticValue_02();
		StaticValue_02 obj2 = new StaticValue_02();

		obj1.a = 10;
		obj1.b = 20;
		System.out.println("obj1.a: " + obj1.a + " | obj1.b: " + obj1.b);

		obj2.a = 100;
		obj2.b = 200;
		System.out.println("obj2.a: " + obj2.a + " | obj2.b: " + obj2.b);
		System.out.println("====================================");
		System.out.println("obj1.a: " + obj1.a + " | obj1.b: " + obj1.b); // 10, 200이 나온다.
		// b가 static이기 때문. static은 메타스페이스 공간에 있기 때문에 공용으로 쓰게 됨.
		// 변수 a는 stack 메모리에 위치함. 사족으로.

		obj2.a = 100;
		obj2.b = 300;
		System.out.println("====================================");
		System.out.println("obj2.a: " + obj2.a + " | obj2.b: " + obj2.b);
		System.out.println("obj1.a: " + obj1.a + " | obj1.b: " + obj1.b);

	}

}
