package forMe;

import java.util.Scanner;

public class Day12_01_GameMain {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		Day12_01_Hunter hunter = new Day12_01_Hunter();
		
		Day12_01_Slime slime = new Day12_01_Slime();
        System.out.println("야생의 슬라임(HP:50)이 나타났다!");
		hunter.fire(slime);
		
		System.out.println("아무래도 슬라임은 물리공격에 면역인 듯하다.");
		
		
		while(slime.isAlive()) {
		    if (!hunter.canUseMagic()) {
		        System.out.println("\n[시스템] 마나가 부족하여 마법을 사용할 수 없습니다.");
		        System.out.println("헌터가 어쩔 수 없이 지팡이로 슬라임을 때립니다!");
		        hunter.fire(slime); // 물리 공격 강제 실행
		        continue; // 다음 턴으로 넘김 (마법 선택 건너뛰기)
		    }
		    
			System.out.print("사용할 마법을 선택하세요 (불/얼음): ");
        
			String magic = scan.next(); // 사용자 입력 받기
			hunter.fireMagic(slime, magic);
        
			if (!slime.isAlive()) {
				System.out.println("\n🎉 축하합니다! 슬라임을 쓰러뜨렸습니다!");
				break; // 반복 종료
			}//if
		}//while
		
		
		scan.close();
	}//main

}
