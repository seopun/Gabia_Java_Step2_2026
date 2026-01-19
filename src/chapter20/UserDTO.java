package chapter20;

public class UserDTO {
	
	private String userid;
	private String name;
	private String password;
	private int age;
	private String email;
	public String getUserid() {
		return userid;
	}
	public void setUserid(String userid) {
		this.userid = userid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	@Override
	public String toString() {
		return "UserDTO [userid=" + userid + ", name=" + name + ", password=" + password + ", age=" + age + ", email="
				+ email + "]";
	}
	
	
	
}
//============================================
//코드 리뷰 및 분석 리포트
//파일: UserDTO.java
//주제: DTO(Data Transfer Object) 패턴 구현
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - DTO(Data Transfer Object)
//→ DTO는 계층 간 데이터를 전송하기 위한 객체로, 비즈니스 로직 없이 순수하게 데이터만 담습니다.
//→ private 필드 + getter/setter로 구성되며, DB 테이블 구조를 자바 객체로 표현합니다.
//
//DTO가 뭐지?
//→ DTO(Data Transfer Object)는 "데이터 전송용 포장 상자"입니다.
// 데이터베이스에서 조회한 데이터를 자바 객체에 담아서 계층 간(DAO ↔ Service ↔ Controller) 전달할 때 사용합니다.
// UserDTO는 usertbl 테이블의 컬럼(userid, name, password, age, email)을 자바 필드로 매핑한 것입니다.
// 이전 코드에서 rs.getString("userid")로 읽은 데이터를 userdto.setUserid()로 담았던 것을 기억하면 됩니다.
// 실무에서 DTO는 "데이터만 담는 그릇"이므로 복잡한 계산이나 비즈니스 로직을 넣지 않습니다.
//
//============================================
//주요 개념 정리
//============================================
//• DTO(Data Transfer Object) - 계층 간 데이터 전송 전용 객체
//└ 특징: 비즈니스 로직 없음, getter/setter만 존재, 데이터 저장/검색만 담당
//• JavaBeans 규약 - private 필드 + public getter/setter 패턴
//• toString() - 객체를 출력했을 때 보기 좋은 문자열로 변환
//└ @Override로 Object 클래스의 toString() 재정의
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• DTO의 실무 역할
//DAO에서 ResultSet → UserDTO 변환 후 Service 계층으로 전달.
//Service는 DTO를 받아서 비즈니스 로직 처리 후 Controller로 전달.
//Controller는 DTO를 JSON으로 변환해서 클라이언트(웹/앱)에 응답.
//이렇게 계층 간 데이터 이동 시 일관된 형식을 유지합니다.
//└ 검색어: "DTO 계층간 전달", "DTO vs Entity vs VO"
//
//• toString() 오버라이드의 장점
//System.out.println(userdto) 실행 시 "UserDTO [userid=soldesk, name=홍길동...]" 형태로 출력.
//toString()이 없으면 "UserDTO@15db9742" 같은 메모리 주소만 출력되어 디버깅이 어렵습니다.
//Eclipse나 IntelliJ에서 자동 생성 기능(Source → Generate toString())을 제공합니다.
//└ 검색어: "toString 자동 생성", "Object toString 오버라이드"
//============================================
