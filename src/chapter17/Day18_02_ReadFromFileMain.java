//#
package chapter17;

import java.io.BufferedReader;
import java.io.FileReader;

public class Day18_02_ReadFromFileMain {

	public static void main(String[] args) {
		
		try (BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {
			String line;
			System.out.println("파일 내용:");
			
			while((line=reader.readLine()) != null) {
				System.out.println(line);
			}//while

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		} 
		

	}

}
//(line=reader.readLine()) != null

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_02_ReadFromFileMain.java
//주제: BufferedReader로 파일 읽기 및 EOF 처리
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - readLine()과 EOF(End Of File) 처리]
//→ BufferedReader는 텍스트 파일을 한 줄씩 읽는 효율적인 방법을 제공합니다.
//→ readLine()은 파일의 끝에 도달하면 null을 반환하며, 이를 이용해 반복문을 제어합니다.
//→ while((line=reader.readLine()) != null) 패턴은 파일 전체를 읽을 때 가장 표준적인 방법입니다.
//
//1. "(line=reader.readLine()) != null"
//→ 판단: (맞음 - 핵심 패턴)
//→ 설명: 이 코드는 "읽기 + 할당 + 조건 검사"를 한 줄에 처리하는 관용구입니다.
// 동작 순서:
// ① reader.readLine()이 파일에서 한 줄을 읽습니다.
// ② 읽은 내용을 line 변수에 대입(=)합니다.
// ③ line이 null인지 아닌지를 검사합니다.
// ④ null이 아니면 while 블록 실행, null이면 반복 종료.
// 
// readLine()은 다음 줄이 있으면 문자열을 반환하고, 
// 파일의 끝(EOF, End Of File)에 도달하면 null을 반환합니다.
// 빈 줄("")도 문자열이므로 null이 아니며, 오직 파일이 끝났을 때만 null입니다.
// 
// 실무에서는 로그 파일 분석, CSV 파싱, 설정 파일 읽기 등에서 
// 이 패턴을 거의 모든 파일 읽기 코드에 사용합니다.
// 
// 왜 while 조건문 안에 대입을 넣는가?
// - 매 반복마다 새로운 줄을 읽고 즉시 null 체크를 해야 하기 때문입니다.
// - 만약 분리하면 코드가 길어지고 중복이 발생합니다.
//→ 관련 코드: while((line=reader.readLine()) != null)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• BufferedReader - 텍스트를 버퍼를 통해 효율적으로 읽는 스트림 클래스
//• FileReader - 파일에서 문자 데이터를 읽는 기본 스트림
//• readLine() - 한 줄을 읽어 문자열로 반환, EOF면 null 반환
//└ 줄바꿈 문자(\n, \r\n)는 제거되고 순수 텍스트만 반환
//• EOF (End Of File) - 파일의 끝, 더 이상 읽을 데이터가 없음을 의미
//• null - 객체가 존재하지 않음을 나타내는 특수 값
//└ readLine()은 더 이상 읽을 줄이 없을 때 null을 반환
//• try-with-resources - 자원을 자동으로 닫는 구문
//
//============================================
//보충 개념
//============================================
//
//• while((line=reader.readLine()) != null) 패턴 분해
//
//// 패턴 사용 (권장)
//while ((line = reader.readLine()) != null) {
//  System.out.println(line);
//}
//
//// 위 코드를 풀어 쓰면 (비권장 - 중복 코드)
//String line = reader.readLine();
//while (line != null) {
//  System.out.println(line);
//  line = reader.readLine();  // 중복!
//}
//
//→ 한 줄로 작성하면 코드 중복을 피하고 간결해집니다.
//
//• readLine()이 반환하는 값
//
//파일 내용:
//Hello
//World
//
//Java
//[EOF]
//
//순차 호출 결과:
//1번째 readLine() → "Hello"
//2번째 readLine() → "World"
//3번째 readLine() → ""  (빈 줄도 문자열)
//4번째 readLine() → "Java"
//5번째 readLine() → null (EOF)
//
//• 빈 줄 vs null
//
//String line = reader.readLine();
//if (line == null) {
//  // 파일 끝에 도달
//} else if (line.isEmpty()) {
//  // 빈 줄 (텍스트는 있지만 내용이 없음)
//} else {
//  // 정상 텍스트
//}
//
//→ ""(빈 문자열)과 null은 다릅니다.
//→ null은 "읽을 것이 없음", ""는 "빈 줄이 있음"을 의미합니다.
//
//• 파일이 비어있을 때
//
//빈 파일(0바이트):
//첫 readLine() → 즉시 null 반환
//while 블록은 한 번도 실행 안 됨
//
//• BufferedReader vs Scanner
//
//BufferedReader:
//- 줄 단위 읽기에 최적화
//- 대용량 파일에 빠름
//- readLine()은 null 반환으로 EOF 표시
//
//Scanner:
//- 다양한 타입 파싱 가능 (nextInt, nextDouble 등)
//- hasNextLine()으로 EOF 체크
//- 상대적으로 느림
//
//============================================
//실험 제안
//============================================
//
//1. output.txt에 여러 줄 작성 후 실행
// → 각 줄이 순서대로 출력되는지 확인
//
//2. output.txt를 빈 파일로 만들고 실행
// → "파일 내용:" 만 출력되고 while 블록은 실행 안 됨
//
//3. 줄바꿈 확인 실험
// 파일 내용: "Line1\n\nLine3"
// → "Line1", "", "Line3" 순서로 출력
//
//4. readLine() 반환값 직접 출력
// while ((line = reader.readLine()) != null) {
//     System.out.println("읽은 줄: [" + line + "]");
// }
// System.out.println("EOF: " + reader.readLine());  // null 출력
