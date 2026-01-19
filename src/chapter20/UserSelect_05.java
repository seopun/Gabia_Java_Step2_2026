package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserSelect_05 {

	public static void main(String[] args) {

		Connection con = null;

		try {
			// 1.JDBC 드라이버 로드
			Class.forName("oracle.jdbc.OracleDriver");

			// 2. Connection 읽기
			String url = "jdbc:oracle:thin:@localhost:1521:xe"; // 연결코드
			String user = "member"; // 사용자=데이터베이스
			String password = "12345"; // 비번

			con = DriverManager.getConnection(url, user, password);

			// 3. usertbl 입력
			String sql = "select userid, name, password, age, email from usertbl where userid=?";

			// 4. PreparedStatement로 String -> sql
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "soldesk");

			// 5. 실행
			ResultSet rs = pstmt.executeQuery(); // 데이터베이스에서 가져옴.

			if (rs.next()) {
				UserDTO userdto = new UserDTO();
				userdto.setUserid(rs.getString("userid"));
				userdto.setName(rs.getString("name"));
				userdto.setPassword(rs.getString("password"));
				userdto.setAge(rs.getInt("age"));
				userdto.setEmail(rs.getString("email"));

				System.out.println(userdto);

			} else {
				System.out.println("사용자 아이디가 존재하지 않습니다.");
			}

			rs.close();
			pstmt.close();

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
// userid, name, password, age, email는 *로 대체 가능. 그러나 풀어쓰는 쪽을 권장.
// 대소문자 구분 잘못하면 실행 안 되므로 복붙 권장.

//============================================
//코드 리뷰 및 분석 리포트
//파일: UserSelect_05.java
//주제: PreparedStatement와 ResultSet을 이용한 데이터 조회(SELECT)
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - SELECT와 ResultSet 커서
//→ SELECT 문은 executeQuery()로 실행하며, 결과를 ResultSet 객체로 받습니다.
//→ ResultSet은 커서 기반으로 동작하며, rs.next()로 다음 행으로 이동하면서 데이터를 읽습니다.
//
//1. "데이터베이스에서 가져옴."
//→ 판단: (맞음)
//→ 설명: executeQuery()는 DB에서 조회한 결과를 ResultSet 객체로 반환합니다.
//→ 관련 코드: ResultSet rs = pstmt.executeQuery()
//
//2. "userid, name, password, age, email는 *로 대체 가능. 그러나 풀어쓰는 쪽을 권장."
//→ 판단: (맞음)
//→ 설명: select * from usertbl로 모든 컬럼을 조회할 수 있지만, 실무에서는 필요한 컬럼만 명시합니다.
// 이유: 불필요한 데이터 전송 방지, 테이블 구조 변경 시 안정성, 코드 가독성.
//→ 관련 코드: select userid, name, password, age, email from usertbl
//
//3. "대소문자 구분 잘못하면 실행 안 되므로 복붙 권장."
//→ 판단: (불완전)
//→ 설명: Oracle SQL 자체는 대소문자를 구분하지 않지만, rs.getString("컬럼명")에서는
// 실제 컬럼명과 일치해야 합니다. 틀리면 SQLException: Invalid column name 발생.
// rs.getString(1), rs.getInt(4) 처럼 인덱스로도 가능하지만 컬럼명 방식이 안전합니다.
//→ 관련 코드: rs.getString("userid"), rs.getInt("age")
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• executeQuery() - SELECT 문 실행 후 ResultSet 반환 (executeUpdate는 int 반환)
//• ResultSet - SELECT 결과를 담는 테이블 형태 객체. 커서로 한 행씩 읽음
//• rs.next() - 커서를 다음 행으로 이동. 성공 시 true, 더 이상 행 없으면 false
//└ 최초 호출 시 첫 번째 행으로 이동. 호출 전에는 데이터 접근 불가
//• rs.getString("컬럼명") - 현재 행의 해당 컬럼을 String으로 반환
//• rs.getInt("컬럼명") - 현재 행의 해당 컬럼을 int로 반환
//• if(rs.next()) vs while(rs.next()) - if는 단건(0~1행), while은 다건(0~N행)
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• ResultSet 커서는 처음에 첫 번째 행 "이전"에 위치합니다.
//rs.next()를 호출해야 첫 번째 행으로 이동하며, 그전에는 데이터를 읽을 수 없습니다.
//└ 검색어: "ResultSet 커서 동작 원리"
//
//• if(rs.next())는 단건 조회 패턴입니다.
//WHERE userid=? 조건으로 최대 1건만 조회하므로 if 사용.
//전체 조회는 while(rs.next()) { ... } 사용.
//└ 검색어: "JDBC 단건 다건 조회 패턴"
//============================================

