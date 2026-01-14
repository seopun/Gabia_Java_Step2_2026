//#리모컨인터페이스 #볼륨상수 #기본TV기능 #Day13
package chapter10.Interface;

/*
[리모컨 인터페이스]
- TV의 기본 기능 정의: 켜기, 끄기, 볼륨 조절
- 상수로 최대/최소 볼륨 제한 설정
*/
public interface Day13_03_Remote {

	/*
	 * [상수 정의] - 자동으로 public static final 붙음 - 대문자 + 언더스코어(_) 명명 규칙 - 볼륨 범위 제한: 0~10
	 * - 모든 리모컨 구현체가 이 값 공유
	 */
	int MAX_VOLUME = 10; // public static final int MAX_VOLUME = 10;
	int MIN_VOLUME = 0; // public static final int MIN_VOLUME = 0;

	/*
	 * [추상 메서드] - TV 기본 기능들 - 자동으로 public abstract 붙음
	 */
	void turnOn(); // 전원 켜기

	void turnOff(); // 전원 끄기

	void setVolume(int volume); // 볼륨 설정

}
