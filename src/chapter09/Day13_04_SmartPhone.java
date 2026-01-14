//#구체클래스 #super호출필수 #생성자체인 #Day13
package chapter09;

/*
[생성자 상속 규칙]
- 부모에 Phone(String owner)만 있고 Phone()이 없음
- 자식이 생성될 때 부모 생성자를 먼저 호출해야 함
- super()를 안 쓰면 컴파일러가 자동으로 super() 호출 시도
- 하지만 Phone()이 없으므로 오류 발생!
- 해결: super(owner)로 매개변수 있는 생성자 명시 호출
*/
public class Day13_04_SmartPhone extends Day13_04_Phone {

	/*
	 * [생성자 - 매개변수 개수 맞추기] - SmartPhone 객체 생성 시 owner를 받아서 - super(owner)로 부모에게 전달 -
	 * - 실행 순서: 1. new SmartPhone("김자바") 호출 2. SmartPhone 생성자 실행 3. super(owner) →
	 * Phone 생성자 실행 (this.owner = owner) 4. Phone 생성자 종료 5. SmartPhone 생성자 나머지 실행
	 * (현재는 없음) 6. 객체 생성 완료
	 */
	public Day13_04_SmartPhone(String owner) {
		super(owner); // 부모 생성자 명시 호출 (필수!)
		// super()는 생성자 첫 줄에 와야 함
	}

	/*
	 * [SmartPhone만의 추가 기능] - Phone에 없는 인터넷 검색 기능 추가 - 오버라이딩 아님 (부모에 없는 새로운 메서드)
	 */
	public void intersearch() {
		System.out.println("인터넷 검색을 합니다.");
	}

// turnOn, turnOff는 부모에서 물려받아 그대로 사용

}
