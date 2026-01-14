//#구체클래스 #마법사 #원거리마법 #Day13
package chapter09;

public class Day13_06_Wizard extends Day13_06_GameCharacter {

// 마법사의 마법 공격
	@Override
	protected void attack() {
		System.out.println("마법사가 파이어볼을 발사합니다!");
	}

// 마법사의 궁극기 (마나 회복)
	@Override
	protected void useUltimate() {
		System.out.println("마법사가 mp포션을 사용합니다!");
	}

}
