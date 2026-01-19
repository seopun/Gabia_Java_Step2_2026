//#
package chapter17;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class Day18_03_BufferdReaderWriterMain {

	public static void main(String[] args) {

		String filePath = "buffered_output.txt";
		String[] data = { "Hello, world!", "This is a test.", "Java I/O is interesting!"};

		// BufferedWriter 내용 쓰기
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {

			for (String line : data) {
				bw.write(line);
				bw.newLine(); // \n
			}
			System.out.println("내용이 성공적으로 파일에 저장되었습니다.");

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일을 쓰는 도중 오류가 발생했습니다." + e.getMessage());
		} //
		
		//------------------------------------------------------------------
		// BufferedReader로 파일 읽기
		try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
			String line;
			
			System.out.println("파일 내용:");
			while((line=reader.readLine()) != null) {
				System.out.println(line);
			}//while

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.getMessage());
		} 
		
		
	}//main

}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_03_BufferdReaderWriterMain.java
//주제: BufferedWriter로 쓰기 + BufferedReader로 읽기 전체 흐름
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 파일 쓰기와 읽기의 완전한 사이클]
//→ 배열에 저장된 여러 줄의 텍스트를 파일에 쓰고, 다시 읽어서 콘솔에 출력하는 전체 흐름을 구현했습니다.
//→ BufferedWriter의 newLine()은 플랫폼 독립적인 줄바꿈을 제공합니다.
//→ 같은 파일 경로(filePath)를 쓰기와 읽기에 모두 사용해 데이터 흐름을 명확히 보여줍니다.
//
//(사용자 주석 없음)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• BufferedWriter - 버퍼를 이용해 파일 쓰기 성능을 향상시키는 클래스
//• BufferedReader - 버퍼를 이용해 파일 읽기 성능을 향상시키는 클래스
//• FileWriter - 텍스트 파일을 생성하고 문자를 쓰는 기본 스트림
//• FileReader - 텍스트 파일에서 문자를 읽는 기본 스트림
//• newLine() - 플랫폼에 맞는 줄바꿈 문자를 추가 (\n, \r\n 등 자동 처리)
//• readLine() - 한 줄을 읽어 문자열로 반환, EOF면 null 반환
//• write(String s) - 문자열을 파일에 기록
//• for-each 루프 - 배열의 모든 요소를 순회
//
//============================================
//보충 개념
//============================================
//
//• 코드 흐름 설명
//
//1단계: 파일 쓰기
//- String[] data 배열에 3개의 문장 저장
//- BufferedWriter로 buffered_output.txt 파일 생성
//- for-each로 배열을 순회하며 각 줄을 write()로 기록
//- newLine()으로 줄바꿈 추가
//- try-with-resources로 자동 close() (버퍼 flush 포함)
//
//2단계: 파일 읽기
//- 같은 파일(buffered_output.txt)을 BufferedReader로 열기
//- while((line=reader.readLine()) != null) 패턴으로 전체 읽기
//- 읽은 내용을 콘솔에 출력
//
//• newLine() vs \n
//
//// \n 사용 (플랫폼 의존적)
//bw.write("Hello\n");  
//// Windows: \r\n이 필요한데 \n만 있어 문제 가능
//
//// newLine() 사용 (권장)
//bw.write("Hello");
//bw.newLine();  
//// Windows: \r\n 자동 추가
//// Unix/Linux: \n 자동 추가
//// Mac: \r 또는 \n 자동 추가
//
//→ 실무에서는 newLine()을 사용해 플랫폼 호환성을 보장합니다.
//
//• 파일이 생성되는 위치
//
//String filePath = "buffered_output.txt";
//→ 상대 경로이므로 프로젝트 루트 폴더에 생성됩니다.
//→ Eclipse: 프로젝트 폴더
//→ IntelliJ: 프로젝트 루트
//
//절대 경로 예시:
//String filePath = "C:/Users/username/Desktop/output.txt";
//
//• BufferedWriter의 성능 이점
//
//배열에 3개 문장만 있을 때는 체감 차이가 없지만,
//수천~수만 줄을 쓸 때 BufferedWriter가 FileWriter보다 10배 이상 빠릅니다.
//
//이유: 
//- FileWriter: 매번 디스크에 직접 쓰기 → 느림
//- BufferedWriter: 버퍼에 모았다가 한 번에 쓰기 → 빠름
//
//• 이 코드의 실무 활용 사례
//
//1. 로그 파일 생성
// - 프로그램 실행 중 발생한 이벤트를 파일에 기록
// - 나중에 읽어서 분석
//
//2. CSV 데이터 저장 및 읽기
// - 사용자 목록, 주문 내역 등을 CSV 형식으로 저장
// - 엑셀에서 열거나 프로그램이 다시 읽기
//
//3. 설정 파일 관리
// - 프로그램 설정을 파일에 저장
// - 다음 실행 시 설정을 읽어 복원
//
//4. 데이터 백업
// - 중요한 데이터를 텍스트 파일로 백업
// - 필요시 복원
//
//• 예외 처리 개선 가능 지점
//
//현재 코드는 쓰기와 읽기 예외를 모두 catch (Exception e)로 처리하는데,
//실무에서는 더 구체적으로 분리할 수 있습니다:
//
//try {
//  // 쓰기 작업
//} catch (FileNotFoundException e) {
//  System.out.println("경로를 찾을 수 없습니다.");
//} catch (IOException e) {
//  System.out.println("파일 쓰기 실패: " + e.getMessage());
//}
//
//============================================
//실험 제안
//============================================
//
//1. data 배열에 더 많은 문장 추가
// → 파일 내용이 늘어나는지 확인
//
//2. newLine() 제거하고 실행
// → 모든 문장이 한 줄로 붙어서 출력됨
//
//3. 파일 경로를 절대 경로로 변경
// String filePath = "C:/temp/test.txt";
// → 지정한 위치에 파일 생성되는지 확인
//
//4. 두 번 실행
// → 파일이 덮어써지는지(기존 내용 삭제) 확인
//
//5. FileWriter의 두 번째 인자에 true 추가
// new FileWriter(filePath, true)
// → 두 번 실행하면 내용이 이어 붙여지는지 확인

