package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection_01 {

	public static void main(String[] args) {

		Connection con = null;

		try {
			// 1.JDBC 드라이버 로드
			Class.forName("oracle.jdbc.OracleDriver");

			// 2. Connection 읽기
			String url = "jdbc:oracle:thin:@localhost:1521:xe"; // 연결코드
			String user = "system"; // 사용자=데이터베이스
			String password = "12345"; // 비번

			con = DriverManager.getConnection(url, user, password);
			System.out.println("데이터베이스 연동 성공");

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} finally {
			if (con != null) {
				try {
					con.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			} // if
		} // finally
	}

}
// 이건 손으로 치는 게 아님.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Connection_01.java
//주제: JDBC를 이용한 Oracle 데이터베이스 연결
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - JDBC 연결 3단계
//→ JDBC는 자바 애플리케이션에서 데이터베이스와 통신하기 위한 표준 API입니다.
//→ 연결 과정은 1) 드라이버 로드 → 2) Connection 객체 획득 → 3) 작업 후 자원 해제 순서로 진행됩니다.
//
//1. "1.JDBC 드라이버 로드"
//→ 판단: (맞음)
//→ 설명: Class.forName()은 런타임 시점에 oracle.jdbc.OracleDriver 클래스를 동적으로 로드하고 초기화합니다. 
// 드라이버 클래스가 로드되면 static 블록이 실행되면서 자동으로 DriverManager에 자신을 등록합니다.
// 객체를 생성하지 않아도 클래스 로딩만으로 등록이 완료되는 구조입니다.
//→ 관련 코드: Class.forName("oracle.jdbc.OracleDriver")
//
//2. "2. Connection 읽기"
//→ 판단: (틀림)
//→ 설명: Connection을 "읽는" 것이 아니라 "생성"하거나 "획득"하는 것이 정확한 표현입니다.
// DriverManager.getConnection()은 등록된 드라이버 목록을 순회하며 전달받은 URL에 맞는 드라이버를 찾아
// 새로운 Connection 구현체 객체를 생성해서 반환합니다. 
// 실무에서 "Connection을 읽는다"고 표현하면 기존에 존재하는 연결 정보를 조회한다는 오해를 줄 수 있습니다.
// 올바른 멘탈 모델: DriverManager가 데이터베이스 서버와 TCP/IP 소켓 연결을 맺고, 
// 그 연결을 추상화한 Connection 객체를 새로 만들어 반환하는 것입니다.
//→ 관련 코드: DriverManager.getConnection(url, user, password)
//
//3. "연결코드"
//→ 판단: (불완전)
//→ 설명: 용어가 비공식적입니다. 공식 명칭은 "JDBC URL" 또는 "연결 문자열(Connection String)"입니다.
// jdbc:oracle:thin:@localhost:1521:xe 형식은 프로토콜(jdbc), DBMS종류(oracle), 드라이버타입(thin),
// 호스트(localhost), 포트(1521), SID(xe)로 구성됩니다.
// 실무에서는 "JDBC URL"이라 부르며, 이 문자열 형식이 틀리면 SQLException이 발생합니다.
//→ 관련 코드: String url = "jdbc:oracle:thin:@localhost:1521:xe"
//
//4. "사용자=데이터베이스"
//→ 판단: (틀림)
//→ 설명: user 변수는 "데이터베이스 사용자 계정명"이지 데이터베이스 자체가 아닙니다.
// Oracle에서 system은 관리자 계정 이름이고, 데이터베이스는 xe(Express Edition)입니다.
// 실무 오류 사례: 계정명과 스키마명을 혼동해서 다른 사용자의 테이블에 접근하려다 권한 오류가 발생하는 경우가 많습니다.
// 올바른 이해: user는 "누가" 접속하는지, url의 SID/서비스명은 "어떤 데이터베이스에" 접속하는지를 나타냅니다.
//→ 관련 코드: String user = "system"
//
//5. "비번"
//→ 판단: (맞음)
//→ 설명: password 변수는 사용자 계정의 비밀번호입니다.
// 실무에서는 코드에 직접 하드코딩하지 않고 환경변수나 설정파일(.properties)에서 불러옵니다.
// 보안상 Git에 업로드되면 안 되는 정보입니다.
//→ 관련 코드: String password = "12345"
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Class.forName(String className) - 문자열로 지정된 클래스를 런타임에 동적 로드
//└ 어원: "forName"은 "이름으로 찾다"라는 의미. Reflection API의 일부
//• DriverManager.getConnection() - 등록된 드라이버를 통해 DB 연결 객체 생성
//• Connection.close() - 데이터베이스 연결 종료 및 자원 반환
//• ClassNotFoundException - Class.forName()에서 지정한 클래스를 찾지 못할 때 발생
//└ 원인: JDBC 드라이버 jar 파일이 classpath에 없을 때 발생
//• SQLException - 데이터베이스 연결 및 작업 중 발생하는 모든 예외의 상위 클래스
//• JDBC URL - 데이터베이스 연결 정보를 담은 문자열 (프로토콜:DBMS:드라이버:@호스트:포트:SID)
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• finally 블록에서 con != null 체크 후 close()하는 패턴은 자원 누수 방지를 위한 필수 코드입니다.
//Connection을 닫지 않으면 DB 커넥션이 계속 점유되어 다른 클라이언트가 접속하지 못하는 문제가 발생합니다.
//Java 7 이상에서는 try-with-resources 구문으로 자동 해제가 가능합니다.
//└ 검색어: "JDBC try-with-resources", "Connection 자원 해제", "커넥션 풀 connection pool"
//
//• 현재 코드는 연결 테스트만 하고 실제 SQL 실행은 없는 상태입니다.
//실무에서는 Connection → Statement/PreparedStatement → ResultSet 순서로 진행됩니다.
//└ 검색어: "JDBC Statement PreparedStatement 차이", "SQL Injection 방어"
//
//• DriverManager 방식은 매번 새로운 연결을 생성하므로 성능이 떨어집니다.
//실무에서는 HikariCP, Apache DBCP 같은 커넥션 풀을 사용해 연결을 재사용합니다.
//└ 검색어: "HikariCP 설정", "커넥션 풀 동작 원리", "DataSource vs DriverManager"
//============================================
