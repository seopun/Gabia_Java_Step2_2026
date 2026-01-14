package chapter08;

public class Day11_04_People {


    // ===== 멤버변수 (필드) =====
    // public이라 어디서든 접근 가능
	public String name;
	public String phone;
	
	
    // ===== 오버로딩 생성자 (매개변수 2개) =====
    // 
    // 중요: 기본 생성자 없음!
    // 자바에서 생성자를 명시적으로 하나라도 만들면, 
    // 컴파일러가 자동으로 만들어주는 기본 생성자(People())는 생성 안 됨
    //
    // 결과: People() 호출 불가 → 자식 클래스에서 영향 받음
	public Day11_04_People(String name, String phone) {
		this.name = name;
		this.phone = phone;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
