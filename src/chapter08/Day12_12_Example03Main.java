package chapter08;

import java.util.Scanner;

public class Day12_12_Example03Main {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.print("기본 공격력을 입력하세요: ");
		int atk = s.nextInt();

		// 메서드 활용
		int warrior = useSkill(new Day12_12_Warrior(), atk);
		System.out.println("Warrior: " + warrior);

		int mage = useSkill(new Day12_12_Mage(), atk);
		System.out.println("Mage: " + mage);
		System.out.println();

		System.out.println("Warrior: " + useSkill(new Day12_12_Warrior(), atk));
		System.out.println("Mage: " + useSkill(new Day12_12_Mage(), atk));
		

		s.close();
	}//main 끝

	// ---------------------------------------------------------
    // [핵심] 만능 리모컨 메서드
    // 1. static: 객체 생성(new Example03Main) 없이 main에서 바로 부르려고 붙임.
    // 2. Character c: 매개변수의 다형성.
    //    - Warrior, Mage, Archer... 자식 클래스가 10,000개여도 이거 하나로 다 받음.
    // 3. int dmg: 이름이 'atk'가 아니어도 됨.
    //    - main에서 준 값(atk)을 여기서 잠시 'dmg'라는 이름표로 붙여서 쓸 뿐임.
	public static int useSkill(Day12_12_Character c, int dmg) { // int는 반환값 형식
		
        // 동적 바인딩 (Dynamic Binding)
        // - c는 껍데기만 Character(부모)임.
        // - 실제로는 들어온 놈(Warrior/Mage)의 오버라이딩된 attack()이 실행됨.
        // - (전사는 *2, 마법사는 *3 했던 그 기능)
		return c.attack(dmg);
	}

}
