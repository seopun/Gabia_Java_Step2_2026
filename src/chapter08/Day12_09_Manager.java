package chapter08;

public class Day12_09_Manager extends Day12_09_Employee {

	// 자식만의 고유 필드 추가
	String department;

	
	/*
	 * [자식 생성자]
	 * - 부모(Employee)한테 기본 생성자가 없어서, 반드시 super(name, salary)를 명시해야 함.
	 * - "부모님 밥상(초기화) 먼저 차려드리고, 내 밥상(department) 차려야 한다"
	 * - 자식 객체가 만들어지려면, 그 기반이 되는 부모 객체가 먼저 완성되어야 하기 때문에 super를 아래로 옮기는 것도 안 됨.
	 */
	public Day12_09_Manager(String name, int salary, String department) {
		// 부모 생성자 호출 (필수! 안 쓰면 에러)
		super(name, salary);
		
		// 자식 필드 초기화
		this.department = department;
	}

	
	// [메서드 오버라이딩]
	// 부모의 work()는 "일하고 있습니다"인데, 팀장은 "관리하고 있습니다"로 내용을 덮어씀(재정의).
	@Override
	public void work() {
		System.out.println(name + " 팀장이 " + department + " 부서를 관리하고 있습니다.");
	}

	public void approveLeave(String employeeName) { //<- 일반 메개변수
		System.out.println(name + " 팀장이 " + employeeName + " 직원의 휴가를 승인했습니다.");
		
	}//approveLeave
	
	
	
}
