//#게임실행 #매개변수다형성 #템플릿메서드호출 #Day13
package chapter09;

public class Day13_06_GameMain {

	public static void main(String[] args) {

		// [방법 1: 자식 타입으로 객체 생성]
		Day13_06_Warrior warrior = new Day13_06_Warrior();
		Day13_06_Wizard wizard = new Day13_06_Wizard();

		System.out.println("====전사 전투====");
		warrior.fight(); // 템플릿 메서드 실행: 입장→공격→궁극기→퇴장

		System.out.println("\n====마법사 전투====");
		wizard.fight();

		// [방법 2: 매개변수 다형성 활용]
		// 이미 생성된 객체를 메서드에 전달
		System.out.println("\n====전사 전투====");
		method(new Day13_06_Warrior()); // 익명 객체로 전달

		System.out.println("\n====마법사 전투====");
		method(new Day13_06_Wizard());

	}

	/*
	 * [매개변수 다형성 메서드] - GameCharacter 타입 하나로 모든 캐릭터 처리 - g = 참조 변수: 전달받은 캐릭터 객체의 주소
	 * 저장 - static: main에서 객체 생성 없이 바로 호출 - - 확장성: Archer, Assassin 추가해도 이 메서드는 수정
	 * 불필요 - g.fight() 호출 시 실제 객체(Warrior or Wizard)의 attack, useUltimate 실행
	 */
	public static void method(Day13_06_GameCharacter g) {
		g.fight();
	}

}
