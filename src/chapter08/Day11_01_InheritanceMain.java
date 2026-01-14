package chapter08;

public class Day11_01_InheritanceMain {

	public static void main(String[] args) {
		
		Day11_01_StrawBerry obj = new Day11_01_StrawBerry();
		obj.Set1("Berry", "여름");
		obj.Set2("딸기", "중");
		obj.Set3("빨강", 12000);
		obj.Disp1();
		System.out.println("-----------------------------");
		obj.Disp2();
		System.out.println("-----------------------------");
		obj.Disp3();
		System.out.println("-----------------------------");
	}//main

}
