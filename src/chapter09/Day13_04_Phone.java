//#추상클래스 #필드있는추상클래스 #생성자강제 #Day13
package chapter09;

/*
[필드가 있는 추상 클래스]
- 추상 클래스도 일반 클래스처럼 필드, 생성자, 일반 메서드 가질 수 있음
- 단, 객체 생성만 불가 (new Phone() 불가)
- 자식 클래스를 통해서만 사용 가능
*/
public abstract class Day13_04_Phone {

// [필드]
// 모든 폰은 소유자(owner)를 가짐
	public String owner;

	/*
	 * [생성자 - 중요!] - 매개변수가 있는 생성자를 만들면 디폴트 생성자(매개변수 없는)는 자동 생성 안 됨 - Phone(String
	 * owner)만 존재 → Phone() 없음 - 자식 클래스는 반드시 super(owner)로 부모 생성자 호출해야 함 
	 * → 소유자 없는 폰은 존재할 수 없다는 설계 의도 → 자식 클래스가 생성될 때 반드시 소유자를 지정하도록 강제
	 */
	public Day13_04_Phone(String owner) {
		this.owner = owner;
	}

// [일반 메서드]
// 모든 폰의 공통 기능
	public void turnOn() {
		System.out.println("폰 전원을 켭니다");
	}

	public void turnOff() {
		System.out.println("폰 전원을 끕니다");
	}

// 추상 메서드는 없지만 객체 생성 불가 (abstract 키워드 때문)
}
