package chapter08;

public class Day12_09_CompanyMain {

	
	public static void main(String[] args) {
		// Employee 객체 생성 후 메서드 사용
		Day12_09_Employee emp1 = new Day12_09_Employee("김직원", 4000);
		emp1.work();
		emp1.getInfo();
		
		System.out.println();
		// Manager 객체 생성 후 메서드 사용
		Day12_09_Manager manager1 = new Day12_09_Manager("서지훈", 5000, "개발1팀");
		manager1.work(); //자식꺼
		manager1.getInfo();
		manager1.approveLeave("김직원");
		
		System.out.println();
		// 상속개념이 보이게 객체 생성 후 메서드 사용 (Employee와 Manager 교집합 기능만 가능)
		Day12_09_Employee manager2 = new Day12_09_Manager("최백설", 6500, "간식");
		manager2.work(); //자식꺼(override가 우선권을 갖는다)
		manager2.getInfo();
		//manager2.approveLeave(); <- 컴파일 에러(객체의 주체 Employee 타입으로 간주)
		((Day12_09_Manager)manager2).approveLeave("서지훈");

		
	}//main

}
