package chapter08;

public class Day12_09_Employee {

	//멤버변수(필드)
	String name;
	int salary;
	
	
	/*
	 * [오버로딩 생성자 (명시적 생성자)]
	 * - 이렇게 매개변수 있는 생성자를 직접 만들면, 컴파일러가 '기본 생성자()'를 안 만들어줌.
	 * - 즉, 자식 클래스에서 무작정 super()를 호출하면 에러가 남.
	 */
	public Day12_09_Employee(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}
	
	
	//메서드
	public void work() {
		System.out.println(name+" 직원이 일하고 있습니다.");
	}//work()
	
	public void getInfo() {
		System.out.println("이름: "+name+", 연봉: "+salary+"만원");
	}//getInfo()
	
	
}
