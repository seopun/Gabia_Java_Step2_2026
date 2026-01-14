package chapter07;
//===== 싱글톤(Singleton) 패턴이란? =====
//
//정의: 프로그램 전체에서 단 하나의 인스턴스만 생성되도록 보장하는 디자인 패턴
//
//목적:
//1) 메모리 절약: 같은 객체를 여러 번 생성하지 않고 하나만 만들어서 재사용
//2) 데이터 일관성: 여러 곳에서 같은 객체를 공유하므로 상태가 통일됨
//3) 전역 접근: 프로그램 어디서든 getInstance()로 같은 객체에 접근 가능
//
//사용 예:
//- 데이터베이스 연결 풀(Connection Pool)
//- 설정 정보 관리
//- 로그 기록 관리
//- 캐시 관리
//
//핵심 구조:
//1) private static 인스턴스 변수 (단 하나만 존재)
//2) private 생성자 (외부에서 new 금지)
//3) public static getInstance() 메서드 (유일한 접근 통로)

public class Company {

    // ① 클래스가 로딩될 때 딱 한 번 만들어지는 static 인스턴스
    // - static → 메타스페이스(Metaspace)에 저장, 프로그램 시작~종료까지 단 1개만 존재
    // - private → 외부에서 Company.instance로 직접 접근 불가 (캡슐화)
    // - new Company() → 클래스 로딩 시점에 즉시 생성 (Eager Initialization)
	private static Company instance = new Company();
	
	
    // ② 생성자
	public Company() {
		// TODO Auto-generated constructor stub
	}
	

    // ③ 유일한 객체를 돌려주는 메서드 (정적 팩토리 메서드)
    // - static 메서드 → 객체 생성 없이 Company.getInstance() 호출 가능
    // - 반환 타입이 Company → void가 아니므로 return 필수
    // - 어디서 호출하든 항상 같은 instance 객체를 반환
	public static Company getInstance() {
		
        // 예외처리 → 생성된 객체가 없으면 객체 생성 (Lazy Initialization 방식)
        // 지금은 이미 instance = new Company()로 생성했으므로 이 if문은 실행 안 됨
        // 하지만 "혹시라도" instance가 null이면 새로 만들어주는 안전장치
		if(instance == null) {
			instance = new Company();
		}
		
		return instance;
	}//getInstance
	
}//class

//===== 싱글톤의 핵심 정리 =====
//
//"static을 통한 객체 생성이면 싱글톤인가?" 
//→ 정확히는: private static 인스턴스 + private 생성자 + getInstance() 조합이 싱글톤!
// 단순히 static 변수만 쓴다고 싱글톤은 아님
//
//싱글톤 vs 일반 객체 생성:
//일반: new Company() 호출할 때마다 새 객체 생성 (메모리에 여러 개 존재)
//싱글톤: Company.getInstance() 호출해도 항상 같은 객체 반환 (메모리에 1개만)
