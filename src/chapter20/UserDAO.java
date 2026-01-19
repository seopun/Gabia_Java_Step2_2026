package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

	private Connection con;
	private PreparedStatement pstmt;
	private ResultSet rs;

	// 드라이버 등록
	static {
		try {
			Class.forName("oracle.jdbc.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

	}// static

	// 데이터 베이스 연결 메서드
	public Connection getConnection() {

		try {
			String url = "jdbc:oracle:thin:@localhost:1521:xe"; // 연결코드
			String user = "member"; // 사용자=데이터베이스
			String password = "12345"; // 비번

			con = DriverManager.getConnection(url, user, password);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}// getConnection

	// PreparedStatement 자원 반납
	public void close(Connection con, PreparedStatement pstmt) {

		try {
			if (pstmt != null)
				pstmt.close();
			if (con != null)
				con.close();
		} catch (Exception e) {
			e.printStackTrace();
		} // try
	}//

	// Connection 자원 반납
	public void close(Connection con, PreparedStatement pstmt, ResultSet rs) {

		try {
			if (pstmt != null)
				pstmt.close();
			if (con != null)
				con.close();
		} catch (Exception e) {
			e.printStackTrace();
		} // try
	}//

	// select
	public UserDTO select(String userid) {
		UserDTO userDto = null;
		try {

			con = getConnection();

			String sql = "SELECT userid, name, password, age, email FROM  usertbl WHERE userid=?";

			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, userid);

			rs = pstmt.executeQuery();
			if (rs.next()) {
				userDto = new UserDTO();
				userDto.setUserid(rs.getString("userid"));
				userDto.setName(rs.getString("name"));
				userDto.setPassword(rs.getString("password"));
				userDto.setAge(rs.getInt("age"));
				userDto.setEmail(rs.getString("email"));
			}
		} catch (SQLException e) {
			System.err.println("데이터베이스 연결 또는 SQL 실행 중 오류 발생");
			e.printStackTrace();
		} finally {
			close(con, pstmt, rs);
		}
		return userDto;
	}//

	// 아이디와 비번이 일치하는 경우 삭제
	public int delete(String userid, String password) {

		int rows = 0;
		try {

			con = getConnection();

			String sql = "DELETE FROM userTBL WHERE userid = ? and password = ?";

			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, userid);
			pstmt.setString(2, password);

			rows = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(con, pstmt, rs);
		}
		return rows;
	}//

	// 사용자 이메일 수정
	public int update(UserDTO updateDto) {

		int rows = 0;
		try {

			con = getConnection();

			String sql = "UPDATE usertbl SET email = ? WHERE userid = ?";

			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, updateDto.getEmail());
			pstmt.setString(2, updateDto.getUserid());

			rows = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(con, pstmt, rs);
		}
		return rows;
	}//

	// 입력
	public int insert(UserDTO updateDto) {

		int rows = 0;
		try {

			con = getConnection();

			String sql = "INSERT INTO usertbl(userid, name, password, age, email) ";
			sql += "VALUES (?,?,?,?,?)";

			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, updateDto.getUserid());
			pstmt.setString(2, updateDto.getName());
			pstmt.setString(3, updateDto.getPassword());
			pstmt.setInt(4, updateDto.getAge());
			pstmt.setString(5, updateDto.getEmail());

			rows = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			close(con, pstmt, rs);
		}
		return rows;
	}//

}
//============================================
//코드 리뷰 및 분석 리포트
//파일: UserDAO.java
//주제: DAO 패턴을 이용한 데이터베이스 CRUD 작업 캡슐화
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - DAO(Data Access Object) 패턴
//→ DAO는 데이터베이스 접근 로직을 별도 클래스로 분리하여 비즈니스 로직과 DB 작업을 분리하는 디자인 패턴입니다.
//→ 반복되는 JDBC 코드(연결, SQL 실행, 자원 해제)를 재사용 가능한 메서드로 만들어 코드 중복을 제거합니다.
//
//DAO가 뭐야?
//→ DAO(Data Access Object)는 데이터베이스 작업만 담당하는 전용 클래스입니다.
// 실무에서 매번 Connection, PreparedStatement, ResultSet을 반복 작성하는 대신,
// UserDAO.select(), UserDAO.insert() 같은 메서드를 호출하면 내부에서 모든 JDBC 작업을 처리합니다.
// 이렇게 하면 main 메서드나 서비스 계층에서는 "사용자 조회", "사용자 삭제" 같은 비즈니스 로직에만 집중할 수 있습니다.
//
//1. "드라이버 등록"
//→ 판단: (맞음)
//→ 설명: static 블록은 클래스가 메모리에 로드될 때 단 한 번만 실행됩니다.
// JDBC 드라이버는 프로그램 시작 시 한 번만 로드하면 되므로, static 블록에 넣는 것이 효율적입니다.
// 이전 코드들은 매번 Class.forName()을 호출했지만, DAO 패턴에서는 static 블록으로 한 번만 처리합니다.
//→ 관련 코드: static { Class.forName("oracle.jdbc.OracleDriver"); }
//
//2. "데이터 베이스 연결 메서드"
//→ 판단: (맞음)
//→ 설명: getConnection() 메서드를 별도로 분리하여 모든 CRUD 메서드에서 재사용합니다.
// 이전 코드들은 매번 DriverManager.getConnection()을 반복했지만, DAO에서는 메서드로 추출했습니다.
//→ 관련 코드: public Connection getConnection()
//
//3. "PreparedStatement 자원 반납"
//→ 판단: (맞음)
//→ 설명: INSERT/UPDATE/DELETE 작업은 ResultSet이 없으므로 pstmt, con만 닫으면 됩니다.
// 메서드 오버로딩으로 매개변수 개수에 따라 다른 close() 메서드를 호출합니다.
//→ 관련 코드: public void close(Connection con, PreparedStatement pstmt)
//
//============================================
//주요 개념 정리
//============================================
//• DAO(Data Access Object) - DB 접근 로직을 별도 클래스로 분리하는 디자인 패턴
//└ 장점: 코드 재사용, 유지보수 용이, 비즈니스 로직과 DB 로직 분리
//• static 블록 - 클래스 로드 시 단 한 번만 실행되는 초기화 블록
//• 메서드 오버로딩 - 같은 이름의 메서드를 매개변수 개수/타입을 다르게 하여 여러 개 정의
//• 멤버 변수 con, pstmt, rs - DAO 클래스 전체에서 공유되는 인스턴스 변수
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• DAO 패턴의 실무 활용
//이전에는 main 메서드에서 Connection, PreparedStatement를 직접 다뤘지만,
//DAO를 사용하면 UserDAO dao = new UserDAO(); dao.select("soldesk"); 처럼 간단히 호출합니다.
//실무에서는 UserDAO, ProductDAO, OrderDAO처럼 테이블마다 DAO를 만듭니다.
//└ 검색어: "DAO 패턴 실무 활용", "DAO vs Service Layer"
//
//• 멤버 변수로 선언된 con, pstmt, rs의 문제점
//현재 코드는 con, pstmt, rs를 멤버 변수로 선언했지만, 실무에서는 메서드 지역 변수로 선언합니다.
//이유: 멤버 변수는 여러 메서드가 공유하므로 동시에 여러 메서드를 호출하면 값이 섞일 수 있습니다.
//(멀티스레드 환경에서 위험)
//└ 검색어: "DAO thread safety", "JDBC connection 멤버변수 문제"
//============================================
