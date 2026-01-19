package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDelete_04 {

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
			String sql = "delete from usertbl where userid=?";

			// 4. PreparedStatement로 String -> sql
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "soldesk2");

			// 5. 실행
			int rows = pstmt.executeUpdate();
			System.out.println("삭제된 회원 수: " + rows);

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

//============================================
//코드 리뷰 및 분석 리포트
//파일: UserDelete_04.java
//주제: PreparedStatement를 이용한 데이터 삭제(DELETE)
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - DELETE 문과 executeUpdate 반환값
//→ DELETE 문은 WHERE 조건에 맞는 행을 삭제하며, executeUpdate()는 실제로 삭제된 행의 개수를 반환합니다.
//→ 반환값이 0이면 조건에 맞는 데이터가 없어서 삭제가 일어나지 않은 것이며, 예외가 발생하지는 않습니다.
//
//1. "1.JDBC 드라이버 로드"
//→ 판단: (맞음)
//→ 설명: Class.forName()으로 Oracle JDBC 드라이버를 로드합니다.
//→ 관련 코드: Class.forName("oracle.jdbc.OracleDriver")
//
//2. "2. Connection 읽기"
//→ 판단: (틀림)
//→ 설명: Connection을 "생성" 또는 "획득"하는 것이 정확합니다.
// DriverManager.getConnection()은 DB 서버와 새로운 연결을 맺고 Connection 객체를 반환합니다.
//→ 관련 코드: DriverManager.getConnection(url, user, password)
//
//3. "연결코드"
//→ 판단: (불완전)
//→ 설명: 정식 명칭은 "JDBC URL" 또는 "연결 문자열"입니다.
//→ 관련 코드: String url = "jdbc:oracle:thin:@localhost:1521:xe"
//
//4. "사용자=데이터베이스"
//→ 판단: (틀림)
//→ 설명: user는 "데이터베이스 계정명"이지 데이터베이스 자체가 아닙니다.
// member는 계정명이고, 데이터베이스는 URL의 xe입니다.
//→ 관련 코드: String user = "member"
//
//5. "비번"
//→ 판단: (맞음)
//→ 설명: 데이터베이스 계정의 비밀번호입니다.
//→ 관련 코드: String password = "12345"
//
//6. "3. usertbl 입력"
//→ 판단: (틀림)
//→ 설명: DELETE 문이므로 "입력"이 아니라 "삭제"가 맞습니다.
// 실무에서 이런 주석 오류는 코드 리뷰 시 혼란을 주고, 나중에 코드를 수정할 때 잘못된 부분을 건드릴 위험이 있습니다.
// 올바른 주석: "3. usertbl 삭제" 또는 "3. usertbl에서 사용자 삭제"
//→ 관련 코드: String sql = "delete from usertbl where userid=?"
//
//7. "4. PreparedStatement로 String -> sql"
//→ 판단: (틀림/오해)
//→ 설명: 이전 코드에서도 지적했듯이, 단순히 String을 sql로 변환하는 것이 아닙니다.
// prepareStatement()는 SQL을 DB 서버로 보내 미리 컴파일하고, setString()으로 바인딩한 값은
// SQL 명령어가 아닌 순수 데이터로 처리됩니다.
// DELETE 문에서도 WHERE 조건의 값을 바인딩 변수로 처리하면 안전합니다.
//→ 관련 코드: PreparedStatement pstmt = con.prepareStatement(sql)
//
//8. "5. 실행"
//→ 판단: (맞음)
//→ 설명: executeUpdate()로 DELETE 문을 실행하고, 삭제된 행의 개수를 반환받습니다.
// rows가 0이면 userid가 "soldesk2"인 사용자가 존재하지 않아 삭제되지 않은 것입니다.
// rows가 1이면 1명이 삭제된 것입니다.
//→ 관련 코드: int rows = pstmt.executeUpdate()
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• DELETE FROM 테이블명 WHERE 조건 - 조건에 맞는 행을 삭제하는 SQL 문
//└ WHERE 절이 없으면 테이블의 모든 데이터가 삭제되므로 실무에서 매우 주의 필요
//• executeUpdate() - INSERT/UPDATE/DELETE 실행 후 영향받은 행 개수 반환
//└ 반환값 0: 조건에 맞는 데이터가 없어 삭제 안 됨 (예외 발생 안 함)
//└ 반환값 1 이상: 실제로 삭제된 행의 개수
//• setString(1, "soldesk2") - 첫 번째 ? 위치에 userid 값 바인딩
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• executeUpdate() 반환값 검증이 중요합니다.
//rows가 0이면 삭제 실패가 아니라 "해당 데이터가 없음"을 의미합니다.
//실무에서는 if(rows > 0) { 삭제 성공 } else { 해당 사용자 없음 } 처리를 합니다.
//예외가 발생하지 않으므로 반환값을 체크하지 않으면 삭제 실패를 인지하지 못합니다.
//└ 검색어: "executeUpdate 반환값 0", "JDBC 삭제 확인"
//
//• DELETE와 UPDATE는 WHERE 조건이 매우 중요합니다.
//WHERE 절을 빠뜨리면 테이블의 모든 데이터가 삭제/수정됩니다.
//실무에서는 WHERE 절 없는 DELETE/UPDATE를 실수로 실행해서 전체 데이터를 날리는 사고가 발생합니다.
//프로덕션 DB에서는 이런 쿼리를 막기 위해 권한 제어나 쿼리 검증 도구를 사용합니다.
//└ 검색어: "SQL WHERE 절 없는 DELETE 위험", "프로덕션 DB 실수 방지"
//
//• finally 블록에서 pstmt.close()를 누락했습니다.
//PreparedStatement도 자원이므로 반드시 닫아야 합니다.
//자원 해제 순서: ResultSet → PreparedStatement → Connection
//└ 검색어: "JDBC 자원 해제 순서", "try-with-resources"
//
//• 실무 팁: 중요한 데이터 삭제 전에는 트랜잭션을 사용합니다.
//con.setAutoCommit(false)로 자동 커밋을 끄고, 삭제 후 확인한 뒤 con.commit() 또는 con.rollback()으로 제어합니다.
//이렇게 하면 잘못된 삭제를 되돌릴 수 있습니다.
//└ 검색어: "JDBC 트랜잭션 처리", "commit rollback 사용법"
//============================================

