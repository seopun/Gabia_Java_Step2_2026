//2026.01.05. Guest Guide랑 같이 볼 것
package chapter07;

import java.util.Scanner;

import chapter08.Day11_03_A;

public class Tour_04 extends Day11_03_A{

	public static void main(String[] args) {
		Tour_04 a = new Tour_04();
		a.field = "value";
		a.method();
		
		// ===== Scanner 생성 + 관광객 수 입력 =====
		Scanner scan = new Scanner(System.in);
		System.out.print("관광객 수> ");
		int n = scan.nextInt(); // 숫자만 읽고 Enter(\n)는 버퍼에 남음
		
        // ===== Guide 객체 생성 (오버로딩 생성자 호출) =====
        // Guide(int n) 생성자 안에서:
        //   1) point = "발리" 초기화
        //   2) guest = new Guest[n] 배열 생성
        //   3) for문으로 guest[0]~guest[n-1]에 각각 new Guest() 넣기
        // → 이제 guide.guest[i].setName(...) 호출 가능
		Guide guide = new Guide(n);
		
		System.out.println();
		System.out.println("관광객 등록");
		
		
		// === 관광객 기본 정보 입력 구간 ===
        // for문으로 n명 각각에 대해 이름·성별을 입력받아 setter로 저장
		for(int i =0; i<n;i++) {
		System.out.print((i+1)+". 이름> ");
		String name = scan.next();  // 공백 전까지 읽음 (next는 \n 무시)
		guide.guest[i].setName(name);
        // guest 배열이 default(같은 패키지 내 접근 가능)라서 guide.guest[i] 접근 가능
        // guest[i]의 name 필드는 private이라 직접 접근 불가 → setName() 사용
		
		System.out.print((i+1)+". 성별> ");
		String gender = scan.next();
		guide.guest[i].setGender(gender);
		
		}//for
		
		System.out.println();
		
		
        // ===== 메뉴 반복 구간 (무한 루프) =====
        // outer: 라벨 = while 문에 이름을 붙임
        // break outer; 를 만나면 이 while을 즉시 탈출 (중첩 루프에서 유용)
		outer:while(true) {
			System.out.println("1. 관광객 정보");
			System.out.println("2. 목적지 변경");
			System.out.println("3. 종료");
			System.out.print("선택>> ");
			
			int select = scan.nextInt();
			
			switch (select) {
			
			case 1: {
				for(int j=0;j<n;j++) {
				System.out.println("이름: "+guide.guest[j].getName());
				System.out.println("성별: "+guide.guest[j].getGender());
				System.out.println("목적지: "+Guide.getPoint());
				}
				break;
			} case 2: {
				System.out.print("어디로 변경하시겠습니까?");
				Guide.point = scan.next();
				System.out.println("목적지가 "+Guide.point+"로 변경되었습니다.");
				System.out.println("-----------------------------------");
				break;
			} case 3: {
				System.out.println("종료");
				break outer;
				// outer 라벨이 붙은 while문을 즉시 탈출
                // (다른 방법) boolean run = true 선언 → run = false로 바꾼 뒤 while(run) 탈출
			} default:
				System.out.println("잘못 입력하셨습니다."); // 1~3 외 입력 시 안내
			}//switch
			
		}//while
			
		
		
		scan.close();
	}//main

}//class


// next()      : 공백 전까지 | 개행문자 무시(버퍼에 남김) | 단어 하나만
// nextLine()  : Enter 전까지 | 개행문자 포함(소비함) | 한 줄 전체



