package chapter07;

import java.util.Scanner;

import javax.swing.JOptionPane;

public class BankMain_05 {

	public static void main(String[] args) {
		// 일산점 031-123-5678
		// 종로점 02-853-9856
		
		
        // ===== 첫 번째 지점 정보 입력 (JOptionPane 사용) =====
        
        // JOptionPane.showInputDialog() 
        // - GUI 다이얼로그 창을 띄워서 사용자 입력을 받음
        // - 반환값은 항상 String 타입 (숫자 입력받으려면 Integer.parseInt() 필요)
        // - 인자: 다이얼로그에 표시할 메시지
		String point = JOptionPane.showInputDialog("지점명");
		String tel = JOptionPane.showInputDialog("전화번호");
		
        // 첫 번째 Bank 객체 생성 (생성자에 point, tel 전달)
		Bank bank = new Bank(point, tel);
		
        // ===== 이자율 입력 (static 변수 설정) =====
        
		Scanner scan = new Scanner(System.in);
		System.out.print(point + " 지점의 퇴직연금의 이자를 입력하세요: ");
		
        // static 변수 접근 방법
        // ① Bank.interest (클래스명.변수명) - 권장
        // ② bank.interest (객체명.변수명) - 가능하지만 비권장 (헷갈림)
        // static 변수는 모든 Bank 객체가 공유하므로 한 번만 설정하면 됨
		Bank.interest = scan.nextFloat();
		
	    // 첫 번째 지점 정보 출력
		bank.getBank();
		System.out.println();
		
		
        // ===== 두 번째 지점 정보 입력 =====
		
		String point2 = JOptionPane.showInputDialog("지점명");
		String tel2 = JOptionPane.showInputDialog("전화번호");
		
		Bank bank2 = new Bank(point2, tel2);
		bank2.getBank();
		
		
		
		scan.close();
	}//main

}//class
