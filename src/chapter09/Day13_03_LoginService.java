//#구체클래스 #로그인서비스 #Day13
package chapter09;

/*
[로그인 서비스]
- 사용자 인증 처리를 담당하는 서비스
*/
public class Day13_03_LoginService extends Day13_03_HttpServlet {

	@Override
	public void service() {
		System.out.println("로그인 서비스를 처리합니다.");
		// 실무에서는 여기서 DB 조회, 세션 생성 등 수행
	}

}
