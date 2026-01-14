//#추상클래스 #서블릿패턴 #단일추상메서드 #웹서비스기본틀 #Day13
package chapter09;

/*
[HttpServlet 추상 클래스]
- 실제 웹 개발의 Servlet 패턴을 단순화한 학습용 코드
- 모든 웹 서비스는 service() 메서드를 반드시 구현해야 한다는 규칙 적용
- 추상 메서드 1개만 있는 단순한 구조
- 실무: 로그인, 파일다운로드, 결제 등 각 서비스마다 service() 구현
*/
public abstract class Day13_03_HttpServlet {

/*
[추상 메서드 service()]
- 각 서비스가 제공할 핵심 기능
- LoginService: 로그인 처리
- FileDownloadService: 파일 다운로드 처리
- 자식 클래스에서 반드시 오버라이딩 필요
*/
public abstract void service();

}
