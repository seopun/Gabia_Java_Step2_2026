//#
package chapter14.arrayList;

public class Day15_04_Person {

	// 한 사람의 정보를 담당하는 클래스
	private String name;
	private int age;
	private String tel;

	// 생성자 생략

	// 메서드
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getTel() {
		return tel;
	}

	public void setTel(String tel) {
		this.tel = tel;
	}

}
//ArrayList<> 안에 클래스를 넣을 수도 있음. 사실 그 형태가 가장 많이 쓰임
//근데 클래스를 넣는 게 바로 되는 건 아니고, toString을 할 줄 알아야 함

//--- 보충 각주 (Day15_04_Person.java) ---
//
//1. "ArrayList<> 안에 클래스를 넣을 수도 있음. 사실 그 형태가 가장 많이 쓰임"
//→ 판단: 맞는 설명
//→ 현업에서는 String, Integer 같은 기본 타입보다
// 실제로는 User, Product, Order 같은 "직접 만든 클래스"를 ArrayList에 담는 경우가 훨씬 많습니다.
// 예: ArrayList<User> users = new ArrayList<>();
//     ArrayList<Order> orders = new ArrayList<>();
//→ 이것이 객체 지향 프로그래밍의 진짜 모습입니다.
//
//2. "근데 클래스를 넣는 게 바로 되는 건 아니고, toString을 할 줄 알아야 함"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ System.out.println(person) 처럼 객체를 직접 출력하려면 toString()을 오버라이딩해야 보기 좋게 나옵니다.
//→ 하지만 이 코드처럼 getter로 직접 꺼내서 출력하는 방식도 괜찮습니다.
// 예: System.out.println("이름: " + p.getName());
//→ toString()은 디버깅이나 로그 출력 시 편리하지만, 필수는 아닙니다.
