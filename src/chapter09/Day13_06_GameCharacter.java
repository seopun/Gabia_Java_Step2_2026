//#템플릿메서드패턴 #추상클래스 #전투순서고정 #접근제어자활용 #Day13
package chapter09;

/*
[게임 캐릭터 템플릿 메서드 패턴]
- 모든 캐릭터의 전투 흐름은 동일: 입장→공격→궁극기→퇴장
- 캐릭터별로 공격/궁극기 방식만 다름
- RPG, AOS, FPS 게임에서 자주 쓰는 패턴
*/
public abstract class Day13_06_GameCharacter {

/*
[private 공통 메서드]
- 모든 캐릭터가 동일하게 사용하는 기능
- private: 외부와 자식 클래스 모두 접근 불가
- 입장/퇴장은 게임 시스템이 관리하는 부분이므로 숨김
- 템플릿 메서드(fight)에서만 내부적으로 호출됨
*/
private void enterBattlefield() {
	System.out.println("[입장] 캐릭터가 전장에 등장");
}

private void leaveBattlefield() {
	System.out.println("[퇴장] 캐릭터가 전장을 떠nam");
}

/*
[protected abstract 메서드]
- 자식 클래스에서 반드시 구현해야 하는 부분
- protected: 외부 노출 없이 상속 관계 내에서만 사용
- 캐릭터마다 공격 방식이 다름 (전사:검, 마법사:파이어볼)
- 캐릭터마다 궁극기가 다름 (전사:HP포션, 마법사:MP포션)
*/
protected abstract void attack();

protected abstract void useUltimate();


/*
[템플릿 메서드 - 전투 시스템의 핵심]
- public: 외부(Main)에서 "전투하세요" 명령으로 호출
- final: 자식 클래스가 전투 순서를 함부로 바꾸지 못하도록 방지
- 
- 전투 흐름 고정:
  1. enterBattlefield() - 입장 연출 (private 호출)
  2. atack() - 일반 공격 (자식마다 다름)
  3. useUItimate() - 궁극기 사용 (자식마다 다름)
  4. leaveBattlefield() - 퇴장 연출 (private 호출)
  
- 새 캐릭터(Archer, Assassin) 추가해도 이 순서는 동일
*/
public final void fight() {
	enterBattlefield();
	attack();
	useUltimate();
	leaveBattlefield();
}

}//class
