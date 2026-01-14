package chapter07;

public class Bank {

    // ===== 멤버변수(필드) =====
    
    // 인스턴스 변수 (객체마다 다른 값)
    // private으로 캡슐화 → 외부에서 직접 접근 불가
	private String point; //지점명
	private String tel; //전화번호
	
    // static 변수 (모든 객체가 공유하는 단 하나의 값)
    // 저장 위치: 메타스페이스(Metaspace) - 클래스 로드 시 생성, 프로그램 종료 시 해제
    // 은행이자는 모든 지점이 동일하므로 static으로 선언 (메모리 절약)
	static float interest; // 은행이자 (일산점, 종로점 모두 같은 값 공유)
	
	
    // ===== 생성자 =====
    
    // 매개변수 2개를 받는 생성자 (지점명, 전화번호)
    // this 키워드 = 현재 객체의 필드를 가리킴
    // 매개변수명(point, tel)과 필드명이 같을 때 구분하기 위해 this 사용
	public Bank(String point, String tel) {
		this.point = point;
		this.tel = tel;
	}
	

    // ===== 메서드 =====
    
    // 지점 정보를 출력하는 메서드
    // getter 대신 직접 출력하는 형태
		public void getBank() {
			System.out.println("지점: " + point + "\n" 
		                     + "전화번호: " + tel + "\n"
					         + "은행이자: " + interest);
		}//getBank
	
	
}
