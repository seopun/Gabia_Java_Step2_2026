//#구체클래스 #파일다운로드서비스 #Day13
package chapter09;

/*
[파일 다운로드 서비스]
- 파일 전송을 담당하는 서비스
*/
public class Day13_03_FileDownloadService extends Day13_03_HttpServlet {

	@Override
	public void service() {
		System.out.println("파일을 다운로드 합니다.");
		// 실무에서는 여기서 파일 경로 확인, 권한 체크, 스트림 전송 등 수행
	}

}
