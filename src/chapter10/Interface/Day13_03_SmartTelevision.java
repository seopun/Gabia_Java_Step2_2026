//#다중인터페이스구현 #상수활용 #범위체크 #Day13
package chapter10.Interface;

/*
[다중 인터페이스 구현 - 핵심!]
- 쉼표(,)로 여러 인터페이스 동시 구현 가능
- Remote: 기본 TV 기능
- Searchable: 스마트 TV 추가 기능
- 
- 주의: 클래스 상속(extends)은 하나만 가능
  class SmartTV extends TV implements Remote, Searchable { }
  ↑ extends는 하나, implements는 여러 개 가능
*/
public class Day13_03_SmartTelevision implements Day13_03_Remote, Day13_03_Searchable {

	/*
	 * [멤버변수] - private으로 캡슐화 - 인터페이스 상수가 아닌 객체 고유의 현재 볼륨 저장
	 */
	private int volume;

	/*
	 * [Searchable 인터페이스 구현] - 스마트 TV만의 기능
	 */
	@Override
	public void search(String url) {
		System.out.println(url + "을 검색합니다.");
	}

	/*
	 * [Remote 인터페이스 구현] - 기본 TV 기능들
	 */
	@Override
	public void turnOn() {
		System.out.println("TV를 켭니다.");
	}

	@Override
	public void turnOff() {
		System.out.println("TV를 끕니다.");
	}

	/*
	 * [볼륨 설정 with 상수 활용] - 인터페이스 상수 사용: Day13_03_Remote.MAX_VOLUME - static이므로 객체
	 * 생성 없이 인터페이스명.상수명으로 접근 - - 범위 체크: - 10 초과 → 10으로 제한 - 0 미만 → 0으로 제한 - 정상 범위 →
	 * 그대로 설정
	 */
	@Override
	public void setVolume(int volume) {

		if (volume > Day13_03_Remote.MAX_VOLUME) {
			this.volume = Day13_03_Remote.MAX_VOLUME;
		} else if (volume < Day13_03_Remote.MIN_VOLUME) {
			this.volume = Day13_03_Remote.MIN_VOLUME;
		} else {
			this.volume = volume;
		}

		System.out.println("현재 TV 볼륨: " + this.volume);
	}

}
