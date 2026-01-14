package chapter07;

import javax.swing.JOptionPane;

public class FinalTest_01 {

	// 멤버변수(main 밖에 있는 것)
	// final: 재선언이 안 됨. 즉 읽기 전용 //*상수값*: 정해져 있는 값. 변하면 안 됨.
	private static final int MAX = 3; //보통 꺼내 쓰기 편하도록 static이랑 쓰는 게 관례
	
	public static void main(String[] args) {
	
		//지역변수
		int num = 0;
		num = 1;
		
		// MAX=5; 같은 건 안 된다. final이어서.
		
		for(int i = 0; i< MAX; i++) {
			
			num = Integer.parseInt(JOptionPane.showInputDialog("값입력"));
			if(num>MAX) {
				System.out.println("3보다 큽니다.");
			} else {
				System.out.println("3보다 작습니다.");
			} //if끝
			
		}//for끝
		
		
		
		
		
		

	} //main끝

} //class
