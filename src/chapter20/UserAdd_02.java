package chapter20;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserAdd_02 {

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
			String sql = "insert into usertbl(userid,name,password,age,email) ";
			sql += "values(?,?,?,?,?)";

			// 4. PreparedStatement로 String -> sql
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, "spring");
			pstmt.setString(2, "봄");
			pstmt.setString(3, "12345");
			pstmt.setInt(4, 27);
			pstmt.setString(5, "spring@spring.com");

			// 5. 실행
			int rows = pstmt.executeUpdate(); // insert into 문 실행
			System.out.println("입력된 회원 수: " + rows);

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
// 1,2는 손으로 치는 게 아님.

//============================================
//코드 리뷰 및 분석 리포트
//파일: UserAdd_02.java
//주제: PreparedStatement를 이용한 데이터 입력(INSERT)
//작성일: 2026년 1월 16일
//============================================
//
//코드 핵심 개념 - PreparedStatement와 파라미터 바인딩
//→ PreparedStatement는 SQL을 미리 컴파일하고 ? 플레이스홀더에 값을 바인딩하는 방식으로 동작합니다.
//→ Statement와 달리 SQL Injection 공격을 원천 차단하며, 같은 쿼리를 반복 실행할 때 성능이 우수합니다.
//
//1. "1.JDBC 드라이버 로드"
//→ 판단: (맞음)
//→ 설명: Class.forName()으로 Oracle JDBC 드라이버를 메모리에 로드합니다.
//→ 관련 코드: Class.forName("oracle.jdbc.OracleDriver")
//
//2. "2. Connection 읽기"
//→ 판단: (틀림)
//→ 설명: 이전 코드에서도 지적했듯이, Connection을 "생성" 또는 "획득"하는 것이 맞습니다.
// DriverManager.getConnection()은 DB 서버와 새로운 TCP/IP 연결을 맺고 Connection 객체를 반환합니다.
//→ 관련 코드: DriverManager.getConnection(url, user, password)
//
//3. "연결코드"
//→ 판단: (불완전)
//→ 설명: 정확한 용어는 "JDBC URL" 또는 "연결 문자열"입니다.
//→ 관련 코드: String url = "jdbc:oracle:thin:@localhost:1521:xe"
//
//4. "사용자=데이터베이스"
//→ 판단: (틀림)
//→ 설명: user는 "데이터베이스 계정명"이지 데이터베이스 자체가 아닙니다.
// 여기서는 member 계정으로 접속하며, 데이터베이스는 URL의 xe입니다.
//→ 관련 코드: String user = "member"
//
//5. "비번"
//→ 판단: (맞음)
//→ 설명: 데이터베이스 계정의 비밀번호입니다.
//→ 관련 코드: String password = "12345"
//
//6. "3. usertbl 입력"
//→ 판단: (맞음)
//→ 설명: usertbl 테이블에 데이터를 입력하는 단계입니다.
// +=로 문자열을 이어 붙이는 방식보다는 처음부터 한 줄로 작성하는 것이 가독성이 좋습니다.
//→ 관련 코드: String sql = "insert into usertbl...
//
//7. "4. PreparedStatement로 String -> sql"
//→ 판단: (틀림/오해)
//→ 설명: "String을 sql로 변환"하는 것이 아닙니다.
// 올바른 멘탈 모델: prepareStatement()는 SQL 문자열을 DB 서버로 보내서 미리 컴파일(파싱+최적화)하고,
// 컴파일된 쿼리를 캐시에 저장합니다. 이후 setString(), setInt() 등으로 ? 위치에 값을 바인딩하면
// DB는 바인딩된 값을 "데이터"로만 취급하고 "SQL 명령어"로 해석하지 않습니다.
// 이 구조 덕분에 SQL Injection 공격이 원천 차단됩니다.
// 실무 사례: Statement로 문자열 연결하면 사용자가 입력한 ' OR '1'='1 같은 값이 SQL로 해석되어
// 전체 데이터가 유출되거나 삭제될 수 있습니다. PreparedStatement는 이런 공격을 자동 방어합니다.
//→ 관련 코드: PreparedStatement pstmt = con.prepareStatement(sql)
//
//8. "5. 실행"
//→ 판단: (맞음)
//→ 설명: executeUpdate()는 INSERT, UPDATE, DELETE 같은 DML 쿼리를 실행하고,
// 영향받은 행(row) 개수를 int로 반환합니다. SELECT는 executeQuery()를 사용합니다.
//→ 관련 코드: int rows = pstmt.executeUpdate()
//
//9. "insert into 문 실행"
//→ 판단: (맞음)
//→ 설명: executeUpdate()가 INSERT 문을 DB에 전송하고 실행합니다.
//→ 관련 코드: pstmt.executeUpdate()
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• prepareStatement(String sql) - SQL을 미리 컴파일하고 PreparedStatement 객체 생성
//• setString(int index, String value) - index번째 ? 플레이스홀더에 문자열 바인딩
//└ 어원: "set"은 설정, index는 1부터 시작 (0 아님 주의)
//• setInt(int index, int value) - index번째 ? 플레이스홀더에 정수 바인딩
//• executeUpdate() - DML(INSERT/UPDATE/DELETE) 실행 후 영향받은 행 개수 반환
//└ 어원: "update"는 데이터 변경을 의미. SELECT는 executeQuery() 사용
//• ? (물음표, 플레이스홀더) - 바인딩 변수 위치 표시. 실행 시점에 실제 값으로 대체됨
//• SQL Injection - 악의적 SQL 코드를 주입해 DB를 조작하는 공격 기법
//└ PreparedStatement는 바인딩 값을 SQL이 아닌 순수 데이터로 처리해 공격 차단
//• 바인딩 변수 - SQL에서 ?로 표시되며 런타임에 값이 설정되는 변수
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• setString(1, "spring")에서 첫 번째 인자는 ?의 순서를 나타냅니다.
//SQL 문자열에서 ?가 왼쪽부터 1번, 2번, 3번... 순서로 매겨집니다 (0부터 아님).
//잘못된 순서로 바인딩하면 컬럼 타입 불일치 에러(SQLException)가 발생합니다.
//└ 검색어: "PreparedStatement 바인딩 변수", "setString index 1부터 시작"
//
//• executeUpdate() 반환값 rows는 성공적으로 삽입된 행의 개수입니다.
//INSERT 1건이면 1 반환, 실패하면 0 반환, 중복 키 에러 등은 SQLException 발생합니다.
//└ 검색어: "executeUpdate 반환값", "affected rows"
//
//• finally 블록에서 con.close()만 하고 pstmt.close()를 누락했습니다.
//PreparedStatement도 자원이므로 반드시 닫아야 메모리 누수가 없습니다.
//권장 패턴: try-with-resources 사용 또는 finally에서 pstmt, con 순서로 닫기
//└ 검색어: "JDBC 자원 해제 순서", "try-with-resources PreparedStatement"
//
//• Statement와 PreparedStatement 비교:
//Statement는 매번 SQL을 새로 파싱하고, 문자열 연결로 SQL을 만들어 SQL Injection 위험이 있습니다.
//PreparedStatement는 SQL을 한 번만 컴파일하고 재사용하며, 바인딩으로 보안과 성능이 우수합니다.
//실무에서는 거의 항상 PreparedStatement를 사용합니다.
//└ 검색어: "Statement vs PreparedStatement 차이", "SQL Injection 사례"
//============================================
