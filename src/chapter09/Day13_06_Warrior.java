//#구체클래스 #전사 #근접전투 #Day13
package chapter09;

public class Day13_06_Warrior extends Day13_06_GameCharacter {

// 전사의 일반 공격
	@Override
	protected void attack() {
		System.out.println("전사가 검으로 베기 공격을 합니다!");
	}

// 전사의 궁극기 (체력 회복)
	@Override
	protected void useUltimate() {
		System.out.println("전사가 hp포션을 사용합니다!");
	}

// fight()는 부모에서 final이므로 오버라이딩 불가
// enterBattlefield, leaveBattlefield는 private이므로 접근 불가

}
