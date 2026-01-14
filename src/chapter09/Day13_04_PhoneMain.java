//#실행클래스 #추상클래스생성불가 #생성자매개변수전달 #Day13
package chapter09;

public class Day13_04_PhoneMain {

	public static void main(String[] args) {

		/*
		 * [추상 클래스는 객체 생성 불가] Day13_04_Phone p = new Day13_04_Phone(); // ❌ 컴파일 에러
		 * Day13_04_Phone p = new Day13_04_Phone("홍길동"); // ❌ 여전히 에러 → abstract 키워드가 붙은
		 * 클래스는 생성자가 있어도 new로 생성 불가
		 */

		/*
		 * [자식 클래스를 통한 객체 생성] - new SmartPhone("김자바") 호출 - "김자바"가 SmartPhone 생성자로 전달 -
		 * SmartPhone 생성자가 super("김자바")로 부모에게 전달 - 부모 Phone의 owner 필드에 "김자바" 저장
		 */
		Day13_04_SmartPhone smartPhone = new Day13_04_SmartPhone("김자바");

		// owner는 부모(Phone)의 필드이지만 상속받아서 접근 가능
		System.out.println(smartPhone.owner + "님");

		// 부모에서 물려받은 메서드
		smartPhone.turnOn();

		// 자식이 추가한 메서드
		smartPhone.intersearch();

		// 부모에서 물려받은 메서드
		smartPhone.turnOff();

	}

}
