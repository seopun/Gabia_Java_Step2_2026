package chapter08;

//===== extends 키워드로 People 상속 =====
//Student는 People의 자식 클래스
//상속받는 것: name, phone 필드 (생성자는 상속 안 됨!)
//추가하는 것: studentNo 필드
public class Day11_04_Student extends Day11_04_People {
	
    // ===== 자식 클래스의 추가 멤버변수 =====
	public int studentNo;
	
	
    // ===== 주석 처리된 기본 생성자 (오류 발생 케이스) =====
    /*
    public Student() {
        // 여기 첫 줄에 컴파일러가 자동으로 super(); 삽입
        // 즉, 부모의 기본 생성자 People() 호출 시도
        // 하지만 People 클래스에는 People() 없음! (오직 People(String, String)만 있음)
        // 결과: 컴파일 에러!
        // "Implicit super constructor People() is undefined for default constructor. 
        //  Must define an explicit constructor"
    }
    */
    // 부모 클래스인 People에 기본 생성자가 없으면 이렇게 자식의 기본 생성자 만들기 불가능
    // 해결: super(name, phone) 명시적으로 호출해야 함
	
    // ===== 오버로딩 생성자 (올바른 방법) =====
    // 매개변수 3개: 부모 것 2개(name, phone) + 자식 것 1개(studentNo)
	public Day11_04_Student(String name, String phone, int studentNo) {
		

		super(name, phone); // ✅ People(String name, String phone) 호출
		// super();         // ❌ People() 없어서 에러
		
        // 부모 필드(name, phone)는 이미 super()로 초기화됨
        // 자식 필드만 추가로 초기화
		this.studentNo = studentNo;
	}//Student

	
}//class


//===== 핵심 개념 총정리 =====
//
//1. 상속과 생성자
// - 생성자는 상속되지 않음 (필드/메서드만 상속됨)
// - 자식 객체 생성 시 부모 생성자가 먼저 호출됨
// - 모든 생성자 첫 줄에는 super() 또는 this() 필요 (자동 삽입)
//
//2. super() 규칙
// - 부모의 생성자를 호출하는 메서드
// - 반드시 생성자의 첫 줄에 위치
// - super() vs super(매개변수): 호출할 부모 생성자 선택
// - 생략 시 컴파일러가 자동으로 super() 삽입
//
//3. 기본 생성자가 없는 부모 클래스
// - 부모에 매개변수 있는 생성자만 정의하면 기본 생성자 자동 생성 안 됨
// - 자식에서 반드시 super(매개변수) 명시 필요
// - 안 하면 컴파일 에러: "Implicit super constructor People() is undefined"
//
//4. this() vs super()
// - this(): 같은 클래스의 다른 생성자 호출
// - super(): 부모 클래스의 생성자 호출
// - 둘 다 생성자 첫 줄에만, 동시 사용 불가
// - 생략 시 자동으로 super() 삽입
//
//5. 객체 생성 순서
// - new Student() → Student 생성자 실행
// - → super() 만나면 People 생성자로 이동
// - → People 객체 생성 (부모 필드 초기화)
// - → Student 생성자로 복귀 (자식 필드 초기화)
// - → Student 객체 생성 완료 (부모+자식 필드 모두 포함)
