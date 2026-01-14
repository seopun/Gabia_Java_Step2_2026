//#다중인터페이스테스트 #타입별접근제한 #업캐스팅 #Day13
package chapter10.Interface;

public class Day13_03_SmartTelevisionMain {

	public static void main(String[] args) {

		/*
		 * [1. 자식 타입으로 선언] - SmartTelevision의 모든 메서드 접근 가능 - turnOn, turnOff, setVolume,
		 * search 모두 사용 가능
		 */
		Day13_03_SmartTelevision tv = new Day13_03_SmartTelevision();
		tv.turnOn();
		tv.setVolume(10);
		tv.turnOff();
		tv.search("www.naver.com");
		System.out.println();

		/*
		 * [2. Remote 타입으로 업캐스팅] - rc = Remote 타입 변수 - Remote에 정의된 메서드만 호출 가능 - turnOn,
		 * turnOff, setVolume ✅ - search ❌ (Remote에 없음) - - 실제 객체는 SmartTelevision이지만 -
		 * Remote 타입으로 보면 Remote 기능만 보임 - "이 TV를 리모컨으로만 조작하겠다"는 의미
		 */
		Day13_03_Remote rc = tv; // rc = remote control (리모컨)
		rc.turnOn();
		rc.setVolume(0);
		rc.turnOff();
		// rc.search("www.naver.com"); // ❌ 컴파일 에러! Remote에 없음
		System.out.println();

		/*
		 * [3. Searchable 타입으로 업캐스팅] - sc = Searchable 타입 변수 (sc = searchable의 약어) -
		 * Searchable에 정의된 메서드만 호출 가능 - search ✅ - turnOn, turnOff, setVolume ❌
		 * (Searchable에 없음) - - "이 TV를 검색 기능만 쓰겠다"는 의미 - 실제로는 복습을 위한 예제 (실무에서는 드물게 사용)
		 */
		Day13_03_Searchable sc = tv; // sc = searchable
		// sc.turnOn(); // ❌ 에러
		// sc.setVolume(5); // ❌ 에러
		// sc.turnOff(); // ❌ 에러
		sc.search("www.google.com"); // ✅ 가능

	}// main

}
