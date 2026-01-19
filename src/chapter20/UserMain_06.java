package chapter20;

import java.util.Scanner;

public class UserMain_06 {

	// 사용자 입력
	private Scanner sc = new Scanner(System.in);
	// 데이터 사용 메서드 사용을 위한 인스턴스 생성
	private UserDAO dao = new UserDAO();

	public static void main(String[] args) {
		UserMain_06 main = new UserMain_06();
		main.start();
		
	}// main

	// --------------------------------------------
	private void start() {

		while (true) {
			System.out.println();
			System.out.println("[메인메뉴] User");
			System.out.println("------------------------------------------------------");
			System.out.println("1. Create | 2. Read | 3. Remove | 4. Update | 5. Exit");
			System.out.println("------------------------------------------------------");
			System.out.print("메뉴 선택 >> ");
			int menu = Integer.parseInt(sc.nextLine());

			switch (menu) {
			case 1 -> userCreate();
			case 2 -> userRead();
			case 3 -> userRemove();
			case 4 -> userUpdate();
			case 5 -> System.exit(0);
			}
		} // while
	}// start

	private void userRead() {
		System.out.println("검색할 아이디 입력 >> ");
		String userid = sc.nextLine(); // soldesk2

		UserDTO user = dao.select(userid);

		if (user != null) {
			System.out.println();
			System.out.println("조회 결과");
			System.out.println("==============");
			System.out.println("▶ 아이디 : " + user.getUserid());
			System.out.println("▶ 비밀번호 : " + user.getPassword());
			System.out.println("▶ 이메일 : " + user.getEmail());
			System.out.println("▶ 이름 : " + user.getName());
			System.out.println("▶ 나이 : " + user.getAge());
		} else {
			System.out.println("해당 아이디의 사용자가 존재하지 않습니다.");
		}

	}// userRead

	private void userCreate() {

		System.out.println();
		System.out.println("[user 추가]");
		System.out.println("=============");

		// 새 user를 추가하기 위한 정보 입력받기
		UserDTO insertDto = new UserDTO();
		System.out.print("▶ 아이디 : ");
		insertDto.setUserid(sc.nextLine());
		System.out.print("▶ 비밀번호 : ");
		insertDto.setPassword(sc.nextLine());
		System.out.print("▶ 이메일 : ");
		insertDto.setEmail(sc.nextLine());
		System.out.print("▶ 이름 : ");
		insertDto.setName(sc.nextLine());
		System.out.print("▶ 나이 : ");
		insertDto.setAge(Integer.parseInt(sc.nextLine()));
		System.out.println();

		// 오라클에 전달
		int row = dao.insert(insertDto); // 유저의 객체를 오라클에 전달.

		System.out.println("====================");

		if (row > 0) {
			System.out.printf("%s 님 등록완료\n", insertDto.getName());
		} else {
			System.out.printf("%s 님 등록실패\n", insertDto.getName());
		} // row가 0보다 크면 등록이 완료된 거임.

	}// userCreate

	public void userUpdate() {
		System.out.println();
		System.out.println("[user 수정]");
		System.out.println("==============");

		// user 정보를 수정하기 위한 정보 입력받기
		UserDTO updateDto = new UserDTO();
		System.out.print("▶ 아이디 : ");
		updateDto.setUserid(sc.nextLine());
		System.out.print("▶ 변경 이메일 : ");
		updateDto.setEmail(sc.nextLine());
		System.out.println();

		int row = dao.update(updateDto);
		System.out.println("================================");

		if (row > 0) {
			System.out.printf("%s 로 이메일이 변경되었습니다.\n", updateDto.getEmail());
		} else {
			System.out.printf("%s 로 이메일이 변경되었습니다.\n", updateDto.getEmail());
		}
	}//

	public void userRemove() {
		System.out.println();
		System.out.println("[user 삭제]");
		System.out.println("==============");

		// user 정보를 삭제하기 위한 정보 입력받기
		System.out.print("▶ 아이디 : ");
		String userid = sc.nextLine();
		System.out.print("▶ 비밀번호 : ");
		String password = sc.nextLine();
		System.out.println();

		int row = dao.delete(userid, password);
		System.out.println("================================");

		if (row > 0) {
			System.out.printf("%s 삭제 완료\n", userid);
		} else {
			System.out.printf("%s 삭제 완료\n", userid);
		}
	}//

}// class
// 차세대 switch문
// 외부에서 get을 땡겨온 걸 또 get으로 땡겨서 쓴다.

//============================================
//코드 리뷰 및 분석 리포트
//파일: UserMain_06.java
//주제: DAO 패턴을 활용한 콘솔 기반 CRUD 애플리케이션
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - MVC 패턴의 시작: View와 DAO 분리
//→ Main 클래스는 사용자 인터페이스(콘솔 입출력)를 담당하고, DAO는 DB 작업만 처리합니다.
//→ 이전 코드들은 main에서 JDBC를 직접 다뤘지만, 이제는 dao.select(), dao.insert() 같은 메서드만 호출합니다.
//
//1. "사용자 입력"
//→ 판단: (맞음)
//→ 설명: Scanner를 멤버 변수로 선언하여 모든 메서드에서 재사용합니다.
//→ 관련 코드: private Scanner sc = new Scanner(System.in)
//
//2. "데이터 사용 메서드 사용을 위한 인스턴스 생성"
//→ 판단: (불완전)
//→ 설명: 정확한 표현은 "DAO 객체 생성" 또는 "데이터베이스 작업을 위한 DAO 인스턴스"입니다.
// UserDAO 객체를 멤버 변수로 선언하여 CRUD 메서드에서 재사용합니다.
//→ 관련 코드: private UserDAO dao = new UserDAO()
//
//3. "유저의 객체를 오라클에 전달."
//→ 판단: (맞음)
//→ 설명: insertDto 객체를 dao.insert()에 전달하면, DAO 내부에서 DTO의 getter로 값을 꺼내서 SQL에 바인딩합니다.
//→ 관련 코드: int row = dao.insert(insertDto)
//
//4. "row가 0보다 크면 등록이 완료된 거임."
//→ 판단: (맞음)
//→ 설명: executeUpdate() 반환값이 0보다 크면 DB에 데이터가 성공적으로 삽입된 것입니다.
//→ 관련 코드: if (row > 0)
//
//5. "차세대 switch문"
//→ 판단: (맞음)
//→ 설명: Java 14부터 도입된 Switch Expression(화살표 구문)입니다.
// 기존: case 1: userCreate(); break;
// 신규: case 1 -> userCreate();
// break 없이도 자동으로 case가 종료되며, 코드가 간결해집니다.
//→ 관련 코드: switch (menu) { case 1 -> userCreate(); ... }
//
//6. "외부에서 get을 땡겨온 걸 또 get으로 땡겨서 쓴다."
//→ 판단: (맞음)
//→ 설명: DAO에서 반환한 UserDTO 객체에서 getter로 데이터를 추출합니다.
// 흐름: DB → ResultSet → DTO(setter) → Main(getter) → 화면 출력
// 예: user.getUserid()는 DTO에 저장된 userid 값을 꺼내는 것입니다.
//→ 관련 코드: user.getUserid(), user.getName() 등
//
//============================================
//주요 개념 정리
//============================================
//• Switch Expression (Java 14+) - 화살표(->) 구문으로 간결하게 작성하는 switch문
//└ break 불필요, 표현식으로 값 반환 가능
//• 멤버 변수 Scanner, DAO - 클래스 전체에서 공유되는 인스턴스 변수
//• main에서 인스턴스 생성 패턴 - static main에서 non-static 메서드 호출을 위한 방법
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• main에서 UserMain_06 인스턴스를 생성하는 이유
//start(), userCreate() 등은 non-static 메서드이므로 static main에서 직접 호출 불가.
//인스턴스를 생성해야 멤버 변수(sc, dao)와 메서드에 접근할 수 있습니다.
//└ 검색어: "Java static main non-static 메서드 호출"
//
//• Switch Expression의 장점
//기존 switch는 break 누락 시 fall-through 버그가 발생했지만, 화살표 구문은 자동 종료.
//또한 return 값을 바로 받을 수 있어 코드가 간결해집니다.
//예: String result = switch(menu) { case 1 -> "추가"; case 2 -> "조회"; };
//└ 검색어: "Java switch expression", "화살표 switch 문법"
//============================================
