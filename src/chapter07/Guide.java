package chapter07;

import java.util.Scanner;

public class Guide {

    // ===== 멤버변수 =====
    
    // static 변수 = 모든 Guide 객체가 공유하는 단 하나의 변수
	// 저장 위치: 메타스페이스(Metaspace) - Java 8 이후 / Java 7 이전에는 PermGen
    // Guide 객체를 100개 만들어도 point는 메모리에 딱 1개만 존재
    // 한 곳에서 값을 바꾸면 모든 곳에서 바뀐 값으로 보임
	static String point; // static 변수는 메타스페이스에 있다
	
    // Guest 타입 객체를 담는 배열 (참조 변수)
	// guest 변수 자체는 스택(Stack)에, 배열 객체는 힙(Heap)에 저장됨
	Guest[] guest; // String[] str=new String[n];
	
    // Scanner 참조 변수 (현재는 선언만, 나중에 필요하면 new Scanner(...) 할 수도 있음)
	Scanner scan;

	
	//===== 생성자 =====
	
    // 기본 생성자 (매개변수 0개)
    // - 필드를 초기화하지 않고 기본값만 사용
    // - 쓸 일이 없어도 명시적으로 적어두는 게 좋은 습관
	public Guide() {
		// TODO Auto-generated constructor stub
	}
	
    // 오버로딩 생성자 (매개변수 int n)
    // - 관광객 n명 분의 배열을 만들고, 각 칸마다 Guest 객체까지 생성해 둠
	public Guide(int n) {
		//목적지
		point = "발리";
		//관광객 수만큼 메모리 참조 공간 확보
		guest  = new Guest[n]; //null <- String의 기본값. 공백과는 엄연히 다름.
		//초기화(null 대신 객체 선언)
		for(int i=0;i<n;i++) { 
			guest[i]=new Guest();
		}//for
	}//Guide
	


    // ===== 메서드 =====
    
    // static 메서드 = 객체 생성 없이 클래스명으로 직접 호출 가능
    // Guide.getPoint() 형태로 사용
    // static 변수 point를 읽어오는 getter
	public static String getPoint() {
		return point; // void가 아니므로 return 필수
	}//getPoint

}//class

//===== Java 메모리 영역 =====
//
//1. 스택(Stack) 영역
// - 지역 변수, 매개변수 저장
// - 메서드 호출 정보(스택 프레임)
// - 예: main의 scan, n, select 같은 변수들
//
//2. 힙(Heap) 영역  
// - new로 생성한 모든 객체와 배열
// - 예: new Guide(n), new Guest(), new Scanner(...)
//
//3. 메타스페이스(Metaspace) - Java 8 이후
// - 클래스 메타데이터 (클래스 구조 정보)
// - static 변수 저장 영역
// - 예: Guide.point (static String)
// - (참고) Java 7 이전에는 PermGen(영구 세대)이라고 불렸음
//
//4. 메서드(Method) 영역
// - 메서드 코드, 상수
