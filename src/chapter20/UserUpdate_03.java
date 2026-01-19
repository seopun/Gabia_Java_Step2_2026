package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserUpdate_03 {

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
			String sql = "update usertbl set email=? where userid=?";

			// 4. PreparedStatement로 String -> sql
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "516smile@naver.com");
			pstmt.setString(2, "soldesk2");

			// 5. 실행
			int rows = pstmt.executeUpdate();
			System.out.println("수정된 회원 수: " + rows);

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
//파일: UserUpdate_03.java
//주제: PreparedStatement를 이용한 데이터 수정(UPDATE)
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - UPDATE 문과 WHERE 조건
//→ UPDATE 문은 기존 데이터의 특정 컬럼 값을 수정하며, WHERE 조건으로 수정 대상 행을 지정합니다.
//→ SET 절에는 변경할 컬럼=값을, WHERE 절에는 조건을 지정하며, 두 곳 모두 ?를 사용할 수 있습니다.
//
//1. "3. usertbl 입력"
//→ 판단: (틀림)
//→ 설명: UPDATE 문이므로 "입력"이 아니라 "수정" 또는 "갱신"이 정확합니다.
// 실무에서 주석과 실제 동작이 다르면 코드 유지보수 시 혼란을 일으킵니다.
// 올바른 주석: "3. usertbl 수정" 또는 "3. 이메일 정보 갱신"
//→ 관련 코드: String sql = "update usertbl set email=? where userid=?"
//
//2. "5. 실행"
//→ 판단: (맞음)
//→ 설명: executeUpdate()로 UPDATE 문을 실행하고, 수정된 행의 개수를 반환받습니다.
// rows가 0이면 userid가 "soldesk2"인 사용자가 없어서 수정되지 않은 것입니다.
// rows가 1이면 1명의 이메일이 수정된 것입니다.
//→ 관련 코드: int rows = pstmt.executeUpdate()
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• UPDATE 테이블명 SET 컬럼=값 WHERE 조건 - 조건에 맞는 행의 특정 컬럼을 수정
//└ WHERE 절이 없으면 테이블의 모든 행이 수정되므로 실무에서 매우 주의
//• setString(1, "516smile@naver.com") - 첫 번째 ? 위치(email)에 값 바인딩
//• setString(2, "soldesk2") - 두 번째 ? 위치(userid)에 값 바인딩
//└ SQL 문자열에서 ?의 순서와 setString() 호출 순서가 정확히 일치해야 함
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• UPDATE 문에서 ?의 순서가 중요합니다.
//SQL에서 set email=? where userid=? 순서대로 1번이 email, 2번이 userid입니다.
//만약 setString(1, "soldesk2"), setString(2, "516smile@naver.com")으로 바꾸면
//email 컬럼에 "soldesk2"가 들어가고 userid 조건에 이메일 주소가 들어가서 오류가 발생합니다.
//└ 검색어: "PreparedStatement 바인딩 순서", "SQL ? 플레이스홀더 순서"
//
//• executeUpdate() 반환값 검증이 중요합니다.
//rows가 0이면 "해당 userid를 가진 사용자가 존재하지 않음"을 의미합니다.
//실무에서는 if(rows > 0) { 수정 성공 메시지 } else { 해당 사용자 없음 경고 } 처리를 합니다.
//예외가 발생하지 않으므로 반환값을 체크하지 않으면 수정 실패를 인지하지 못합니다.
//└ 검색어: "executeUpdate 반환값 활용", "JDBC UPDATE 확인"
//
//• UPDATE도 DELETE와 마찬가지로 WHERE 절을 빠뜨리면 위험합니다.
//WHERE 없는 UPDATE는 테이블의 모든 행을 같은 값으로 변경합니다.
//예: update usertbl set email='516smile@naver.com' (WHERE 없음)
//→ 모든 회원의 이메일이 동일하게 바뀌는 재앙적 결과 발생
//└ 검색어: "SQL WHERE 절 없는 UPDATE 위험", "데이터베이스 실수 사례"
//
//• UPDATE는 부분 수정이 가능합니다.
//SET email=?, age=? 처럼 여러 컬럼을 한 번에 수정할 수 있습니다.
//수정하지 않을 컬럼은 SET 절에 포함하지 않으면 기존 값이 유지됩니다.
//└ 검색어: "SQL UPDATE 여러 컬럼", "부분 업데이트"
//============================================

