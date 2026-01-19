// 오후수업 시작
//#BufferedWriter #FileWriter
package chapter17;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class Day18_01_WriteToFile {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.print("파일에 저장할 내용을 입력하세요: ");
		String content = scan.nextLine();

		try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {

			writer.write(content);
			System.out.println("내용이 파일에 저장되었습니다.");

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일을 쓰는 도중 오류가 발생했습니다." + e.getMessage());
		} finally {
			scan.close(); // 외부 것을 끌어올 때는 try-catch를 써주는 게 안전하고, close가 필수임.
		}

	}

}
// BufferedWriter는 뭐지
// 보조 입출력 장치. 쓰는 게 권장된다.
// FileWriter는 뭐지
// 메모장이 생겼다. 신기하네

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_01_WriteToFile.java
//주제: BufferedWriter와 FileWriter를 이용한 파일 쓰기
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 버퍼를 이용한 효율적인 파일 쓰기]
//→ FileWriter는 텍스트 파일을 생성하고 문자열을 직접 쓰는 클래스입니다.
//→ BufferedWriter는 버퍼(임시 저장 공간)를 사용해 FileWriter의 성능을 향상시키는 보조 스트림입니다.
//→ try-with-resources 구문으로 자동으로 close()를 호출해 자원을 안전하게 해제합니다.
//
//1. "BufferedWriter는 뭐지"
//→ 판단: (맞음)
//→ 설명: BufferedWriter는 문자 데이터를 버퍼(buffer, 임시 저장소)에 모아뒀다가 
// 한 번에 파일에 쓰는 보조 스트림 클래스입니다.
// FileWriter 단독으로도 파일 쓰기가 가능하지만, 매번 디스크에 접근하므로 느립니다.
// BufferedWriter를 함께 사용하면 여러 번의 쓰기 작업을 버퍼에 모았다가 
// 한 번에 디스크에 쓰므로 I/O 횟수가 줄어들어 속도가 크게 향상됩니다.
// 특히 파일 크기가 100KB 이상이거나 많은 양의 텍스트를 쓸 때 성능 차이가 명확합니다.
// 실무에서는 대용량 로그 파일, CSV 데이터 생성 등에 BufferedWriter를 필수로 사용합니다.
//→ 관련 코드: new BufferedWriter(new FileWriter("output.txt"))
//
//2. "보조 입출력 장치. 쓰는 게 권장된다."
//→ 판단: (맞음)
//→ 설명: 정확한 이해입니다.
// BufferedWriter는 "보조 스트림(Wrapper Stream)"으로, 
// 혼자서는 동작하지 못하고 반드시 FileWriter 같은 기본 스트림을 감싸서 사용해야 합니다.
// new BufferedWriter(new FileWriter(...)) 형태가 필수인 이유입니다.
// 보조 스트림은 기본 스트림의 기능을 확장하거나 성능을 개선하는 역할을 하며,
// BufferedReader, BufferedInputStream 등도 같은 원리입니다.
// 실무에서는 파일 I/O 작업 시 거의 항상 Buffer 계열을 함께 사용하는 것이 표준입니다.
//→ 관련 코드: BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))
//
//3. "FileWriter는 뭐지"
//→ 판단: (맞음)
//→ 설명: FileWriter는 텍스트 파일을 생성하고 문자열 데이터를 쓰는 기본 스트림 클래스입니다.
// new FileWriter("output.txt")는 현재 프로젝트 폴더에 output.txt 파일을 생성(또는 덮어쓰기)하고,
// 해당 파일에 문자열을 기록할 준비를 합니다.
// 두 번째 인자로 true를 주면 기존 내용에 이어 쓰기(append) 모드가 됩니다.
// 예: new FileWriter("output.txt", true)
// FileWriter는 문자(char) 단위로 동작하며, 바이트 단위로 쓰려면 FileOutputStream을 사용해야 합니다.
// 실무에서는 설정 파일, 로그, CSV 등 텍스트 파일 생성에 자주 사용됩니다.
//→ 관련 코드: new FileWriter("output.txt")
//
//4. "메모장이 생겼다. 신기하네"
//→ 판단: (맞음)
//→ 설명: 코드를 실행하면 프로젝트 루트 폴더에 output.txt 파일이 실제로 생성됩니다.
// 자바 프로그램이 운영체제의 파일 시스템에 직접 접근해 파일을 만드는 것입니다.
// 윈도우 탐색기나 Eclipse의 Package Explorer에서 새로고침하면 
// output.txt가 보이고, 더블 클릭하면 입력한 내용이 저장되어 있습니다.
// 이 파일은 자바 프로그램이 종료되어도 계속 남아있으며, 
// 다시 실행하면 기존 내용을 덮어쓰게 됩니다(append 모드가 아니라면).
// 실무에서는 이 원리로 Excel 리포트, 데이터 백업, 설정 파일 자동 생성 등을 구현합니다.
//→ 관련 코드: new FileWriter("output.txt")
//
//5. "외부 것을 끌어올 때는 try-catch를 써주는 게 안전하고, close가 필수임."
//→ 판단: (맞음)
//→ 설명: 정확한 주석입니다.
// FileWriter, BufferedWriter 같은 외부 자원은 Checked Exception을 던지므로 
// 반드시 try-catch 또는 throws로 예외 처리를 해야 합니다.
// close()는 파일 스트림을 닫고 버퍼에 남은 데이터를 디스크에 기록하는 메서드로,
// 호출하지 않으면 데이터 손실이나 파일 잠금 문제가 발생할 수 있습니다.
// try-with-resources 구문(try 괄호 안에 자원 선언)을 사용하면 
// 자동으로 close()가 호출되므로 finally 블록에 수동으로 쓰지 않아도 됩니다.
// scan.close()는 try-with-resources 밖에 있으므로 finally에서 수동으로 닫아준 것입니다.
//→ 관련 코드: try (BufferedWriter writer = ...) { ... } finally { scan.close(); }
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• FileWriter - 텍스트 파일을 생성하고 문자열을 쓰는 기본 스트림
//└ 어원: file(파일) + writer(쓰는 도구)
//• BufferedWriter - 버퍼를 이용해 파일 쓰기 성능을 향상시키는 보조 스트림
//└ 어원: buffered(버퍼링된) + writer(쓰는 도구)
//• write(String s) - 문자열을 파일에 기록
//• flush() - 버퍼에 남아있는 데이터를 강제로 출력
//• close() - 스트림을 닫고 자원을 해제 (버퍼 비우기 + 파일 닫기)
//• newLine() - 줄바꿈 문자 추가 (BufferedWriter만 제공)
//• try-with-resources - 자원을 자동으로 close()하는 Java 7+ 문법
//└ try (자원 선언) { ... } 형태
//• Scanner.nextLine() - 사용자 입력을 한 줄 단위로 읽기
//
//============================================
//보충 개념
//============================================
//
//• FileWriter vs BufferedWriter 성능 차이
//
//// FileWriter만 사용 (느림)
//FileWriter fw = new FileWriter("test.txt");
//for (int i = 0; i < 10000; i++) {
//  fw.write("Line " + i + "\n");  // 매번 디스크 접근
//}
//fw.close();
//
//// BufferedWriter + FileWriter 사용 (빠름)
//BufferedWriter bw = new BufferedWriter(new FileWriter("test.txt"));
//for (int i = 0; i < 10000; i++) {
//  bw.write("Line " + i);
//  bw.newLine();  // 버퍼에 모아뒀다가 한 번에 쓰기
//}
//bw.close();
//
//→ 100KB 이상 파일에서는 BufferedWriter가 10배 이상 빠릅니다.
//
//• try-with-resources 동작 원리
//
//try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
//  writer.write(content);
//}  // 자동으로 writer.close() 호출됨
//
//→ AutoCloseable 인터페이스를 구현한 객체만 사용 가능합니다.
//→ 예외 발생 여부와 상관없이 항상 close()가 호출됩니다.
//
//• append 모드 vs 덮어쓰기 모드
//
//new FileWriter("output.txt");        // 덮어쓰기 (기존 내용 삭제)
//new FileWriter("output.txt", true);  // 이어쓰기 (기존 내용 유지)
//
//============================================
//막혔던 부분
//============================================
//• "BufferedWriter는 뭐지"
//→ 검색어: "Java BufferedWriter 역할", "FileWriter BufferedWriter 차이", "버퍼 스트림"
//
//• "FileWriter는 뭐지"
//→ 검색어: "Java FileWriter 사용법", "자바 파일 생성", "텍스트 파일 쓰기"
//
//• "메모장이 생겼다. 신기하네"
//→ 자바 프로그램이 실제 파일 시스템에 파일을 생성한 것입니다.
// 프로젝트 폴더를 확인해 보세요!

