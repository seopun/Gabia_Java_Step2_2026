//#추상클래스 #공통멤버변수 #일반메서드혼합 #추상메서드void #Day13
package chapter09;

/*
[설계 의도]
- 모든 동물의 공통 속성(kind)과 공통 행동(breathe)은 부모에서 제공
- 동물마다 다른 소리(sound)는 자식이 구현하도록 강제
- 객체 생성 불가 (추상 클래스이므로)
*/
public abstract class Day13_02_Animal {

// [멤버변수]
// 모든 동물이 공유하는 속성
// 자식 클래스의 생성자에서 this.kind로 값 설정
	public String kind;

// [일반 메서드]
// 모든 동물이 똑같이 숨을 쉬므로 구현 완료
// 자식 클래스에서 그대로 물려받아 사용
	public void breathe() {
		System.out.println("숨을 쉽니다");
	}

// [추상 메서드]
// 동물마다 우는 소리가 다르므로 자식에서 구현 강제
// void 반환형 → 출력만 하고 값은 반환 안 함
// 이 타입을 바꾸면 모든 자식 클래스도 함께 바꿔야 함
	public abstract void sound();

}