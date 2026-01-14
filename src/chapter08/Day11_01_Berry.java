package chapter08;

//===== 상속 키워드: extends =====
//"Berry는 Fruit을 확장(extends)한다" = "Berry는 Fruit의 자식이다"
//Berry는 Fruit의 모든 필드와 메서드를 물려받음 (private 제외는 직접 접근 불가)
public class Day11_01_Berry extends Day11_01_Fruit {

	
	// ===== 멤버변수 =====
    // Fruit로부터 상속받은 것:
    //   - sort, season 필드 (private이라 직접 접근은 안 되지만 존재는 함)
    //   - Set1(), Disp1() 메서드
    // 
    // Berry가 추가로 정의한 것:
	private String name; // 이름
	private String size; // 크기
	
	

    // ===== 초기화 메서드 =====
	public void Set2(String a, String b) {
		name = a;
		size = b;
	}


    // ===== 출력 메서드 =====
    // public이므로 외부에서 호출 가능
	public void Disp2() {
		System.out.println("과일이름: " + name);
		System.out.println("크기: " + size);
	}
	
    // 참고: 
    // Berry 객체에서는 Disp1()과 Disp2()를 모두 호출 가능
    // 왜냐하면 Fruit로부터 Disp1()을 상속받았기 때문

}// class
