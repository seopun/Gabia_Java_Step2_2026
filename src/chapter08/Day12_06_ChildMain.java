//2026.01.06. 첫 번째 클래스. Child, Parent랑 같이 볼 것
package chapter08;

public class Day12_06_ChildMain {

	public static void main(String[] args) {

		Day12_06_Child child = new Day12_06_Child();

		child.method1(); // 부모꺼
		child.method2(); // 자식꺼
		child.method3(); // 자식꺼

		Day12_06_Parent parent1 = child; // 자식 클래스에 있는 메서드가 부모에게로 넘어갈 수도 있음
		// = Parent parent2=new Child(); 자식 클래스는 부모 클래스에 포함된 것으로 판정
		parent1.method1();// 부모꺼
		parent1.method2();// 자식꺼
		System.out.println();

		Day12_06_Parent parent2 = new Day12_06_Parent();
		parent2.method1();// 부모꺼
		parent2.method2();// 부모꺼

	}

}
