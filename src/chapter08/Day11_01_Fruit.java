package chapter08;
//===== 상속(Inheritance)이란? =====

//
//정의: 기존 클래스를 재사용하여 새로운 클래스를 정의하는 것
//키워드: extends
//
//용어:
//- 부모 클래스(Parent Class) = 슈퍼 클래스(Super Class) = 기반 클래스
//- 자식 클래스(Child Class) = 서브 클래스(Sub Class) = 파생 클래스
//
//장점:
//1) 코드 재사용성: 중복 코드 제거, 유지보수 용이
//2) 계층 구조: 클래스 간 관계를 논리적으로 표현 (과일 → 베리 → 딸기)
//3) 다형성 기반: 같은 메서드를 다르게 구현 가능 (오버라이딩)
//
//상속 관계:
//Fruit (부모)
//  ↑ extends
//Berry (자식, Fruit의 기능 물려받음)
//  ↑ extends
//StrawBerry (손자, Berry + Fruit의 기능 모두 물려받음)
//
//즉, StrawBerry는 3개 클래스의 기능을 모두 사용 가능

public class Day11_01_Fruit {

	// ===== 멤버변수 =====
	private String sort; // 분류
	private String season; // 계절과일

	// 초기화 메서드
	public void Set1(String a, String b) {
		sort = a;
		season = b;
	}

	// 출력
	public void Disp1() {
		System.out.println("분류: " + sort);
		System.out.println("계절: " + season);
	}

}
