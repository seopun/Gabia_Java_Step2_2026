package chapter08;

import java.util.Scanner;

public class Day12_12_Example02Main {

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		System.out.print("기본 공격력을 입력하세요: ");
		int atk = s.nextInt();
		
		Day12_12_Character[] character = {
				new Day12_12_Warrior(), 
				new Day12_12_Mage()
			};
		
		
		//for-each문
		for(Day12_12_Character c : character) {
			System.out.println(c.getClass().getSimpleName()+": "+c.attack(atk));
		}// getSimpleName()이 없으면 패키지명까지 따라옴
		System.out.println();
		
		
		//메서드
		int warrior = cha(new Day12_12_Warrior(), atk);
		System.out.println("Warrior: "+warrior);
		
		int mage = cha(new Day12_12_Mage(), atk);
		System.out.println("Mage: "+mage);
		System.out.println();
		
		
		System.out.println("Warrior: "+cha(new Day12_12_Warrior(),atk));
		System.out.println("Mage: "+cha(new Day12_12_Mage(),atk));
		
		
		
		
		s.close();
	}//main
	
	public static int cha(Day12_12_Character c, int atk) {
		return c.attack(atk);
	}

}
