//#매개변수다형성 #서비스라우팅 #익명객체 #서블릿 #참조변수 #Day13
package chapter09;

/*
[서블릿 패턴 실습]
- 웹 서버가 요청을 처리하는 방식을 시뮬레이션
- 실무: 사용자가 URL 요청 → 서버가 적절한 서비스 실행
*/
public class Day13_03_HttpServletMain {

	public static void main(String[] args) {

		/*
		 * [익명 객체로 서비스 실행] - new Day13_03_LoginService(): 로그인 요청 시뮬레이션 - new
		 * Day13_03_FileDownloadService(): 파일 다운로드 요청 시뮬레이션 - method()는 어떤 서비스든
		 * HttpServlet 타입으로 통일해서 처리
		 */
		method(new Day13_03_LoginService());
		method(new Day13_03_FileDownloadService());

		/*
		 * [변수에 담는 방식도 가능] Day13_03_HttpServlet loginService = new
		 * Day13_03_LoginService(); method(loginService);
		 */
	}

	/*
	 * [매개변수 다형성 활용] - HttpServlet 타입 하나로 모든 서비스 처리 - h = 참조 변수: 전달받은 서비스 객체의 주소 저장
	 * - static: main에서 객체 생성 없이 바로 호출하기 위함 - - 확장성: 새로운 서비스(PaymentService,
	 * LogoutService) 추가해도 이 메서드는 수정 불필요 (Open-Closed Principle)
	 */
	public static void method(Day13_03_HttpServlet h) {
		h.service(); // 실제로는 전달된 객체의 service() 실행
						// LoginService면 "로그인 서비스..." 출력
						// FileDownloadService면 "파일을 다운로드..." 출력
	}

}

/*
[서블릿(Servlet)이란?]
- 자바로 웹 서버의 동적인 페이지를 만드는 기술
- 클라이언트(브라우저)의 요청을 받아서 처리하고 결과를 반환하는 자바 프로그램
- 예시: 사용자가 로그인 버튼 클릭 → 서블릿이 아이디/비밀번호 확인 → 결과 페이지 반환

[실제 동작 흐름]
1. 사용자가 URL 클릭 (예: /login)
2. 서버가 HttpServletRequest (요청 정보), HttpServletResponse (응답 정보) 객체 생성
3. 해당 URL에 매핑된 서블릿의 service() 메서드 실행
4. GET/POST 요청 구분하여 doGet() 또는 doPost() 메서드 호출
5. 처리 결과를 HTML/JSON 형태로 클라이언트에게 응답


[서블릿 vs 정적 페이지]
- 정적 페이지(HTML): 미리 만들어진 파일 그대로 전송 (모든 사용자에게 동일)
- 서블릿(동적 페이지): 요청마다 다른 결과 생성 (로그인 사용자별로 다른 페이지)

[참고: 서블릿 컨테이너]
- 서블릿을 실행하고 관리하는 환경 (예: Tomcat, Jetty)
- 서블릿은 "명세서", 서블릿 컨테이너는 "실행 환경"이라고 이해
*/
