package chapter08;

// ===== 다단계 상속 =====

// StrawBerry extends Berry extends Fruit
// → StrawBerry는 Berry와 Fruit의 모든 기능을 물려받음
// 
//   ① Fruit (조부모)
//   ② Berry (부모)
//   ③ StrawBerry (자신)
//   → StrawBerry 객체는 이 3개 클래스의 필드/메서드를 모두 가지고 있음
//   
// 상속 관계 전체:
//   Fruit
//	   ↓
//   Berry
//	   ↓
//   StrawBerry
//
// StrawBerry가 사용할 수 있는 것:
//   - Fruit: sort, season, Set1(), Disp1()
//   - Berry: name, size, Set2(), Disp2()
//   - StrawBerry: color, price, Set3(), Disp3()
//   → 총 6개 필드 + 6개 메서드 사용 가능!

public class Day11_01_StrawBerry extends Day11_01_Berry {

    // ===== 멤버변수 =====
    // 상속받은 것:
    //   - Fruit: sort, season
    //   - Berry: name, size
    // 
    // StrawBerry가 추가로 정의한 것:
	private String color; // 색깔
	private int price; // 가격

	
    // ===== 초기화 메서드 (setter 역할) =====
    // StrawBerry 자신의 필드를 초기화하는 메서드
	public void Set3(String a, int b) {
		color = a;
		price = b;
	}

	
    // ===== 출력 메서드 =====
    // StrawBerry 자신의 필드를 출력하는 메서드
	public void Disp3() {
		System.out.println("색깔: " + color);
		System.out.println("가격: " + price);
	}

}// class
