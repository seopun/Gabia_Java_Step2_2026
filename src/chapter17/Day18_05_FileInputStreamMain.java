//#read()
package chapter17;

import java.io.FileInputStream;

public class Day18_05_FileInputStreamMain {

	public static void main(String[] args) {

		// 파일 경로 설정
		String filePath = "outputstream.txt";

		
		try (FileInputStream fis = new FileInputStream(filePath)) {
			
			int byteData;
			System.out.println("파일 내용");
			
			while ((byteData=fis.read()) != -1) {
				System.out.print((char)(byteData));
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일 읽는 도중 오류 발생: " + e.getMessage());
		}
		
	}

}
// FileInputStream?
//(byteData=fis.read()) != -1 <- 어렵네
// 왜 -1임?
// (char)(byteData) - byteData 자체는 문자이므로 이를 char로 캐스팅해준다.
// 바이너리코드. <- 뭐더라. 인코딩의 작동 원리.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_05_FileInputStreamMain.java
//주제: FileInputStream을 이용한 바이트 단위 파일 읽기
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 바이트 스트림으로 파일 읽기와 EOF 처리]
//→ FileInputStream은 파일을 바이트 단위로 읽으며, read()는 한 바이트씩 읽어 int로 반환합니다.
//→ 파일 끝(EOF)에 도달하면 read()가 -1을 반환하여 반복문을 종료시킵니다.
//→ int로 받은 바이트 값을 char로 캐스팅하면 문자로 출력됩니다.
//
//1. "FileInputStream?"
//→ 설명: FileInputStream은 파일을 바이트 단위로 읽는 입력 스트림 클래스입니다.
// FileReader가 문자 단위라면, FileInputStream은 바이트 단위로 동작합니다.
// 텍스트뿐만 아니라 이미지, 동영상 등 모든 종류의 파일을 읽을 수 있습니다.
// read() 메서드는 한 바이트를 읽어 0~255 범위의 int 값으로 반환하며,
// 파일 끝에 도달하면 -1을 반환합니다.
//→ 관련 코드: new FileInputStream(filePath)
//
//2. "(byteData=fis.read()) != -1 <- 어렵네"
//→ 설명: 이 패턴은 "읽기 + 할당 + EOF 체크"를 한 줄에 처리합니다.
// 동작 순서:
// ① fis.read()가 파일에서 1바이트를 읽습니다 (0~255 또는 -1 반환)
// ② 읽은 값을 byteData에 대입합니다
// ③ byteData가 -1이 아니면 while 블록 실행, -1이면 반복 종료
// BufferedReader의 readLine()과 동일한 패턴이지만, 바이트 단위라는 점이 다릅니다.
//→ 관련 코드: while ((byteData=fis.read()) != -1)
//
//3. "왜 -1임?"
//→ 설명: read() 메서드는 0~255 범위의 바이트 값을 반환해야 하는데,
// 동시에 "더 이상 읽을 데이터가 없음"도 표현해야 합니다.
// 0~255는 모두 유효한 바이트 값이므로, EOF를 나타내기 위해 범위 밖의 -1을 사용합니다.
// 만약 byte 타입(-128~127)으로 반환하면 0~255 전체를 표현할 수 없고,
// -1이 실제 데이터인지 EOF인지 구분할 수 없어 int를 사용합니다.
//→ 관련 코드: fis.read() != -1
//
//4. "(char)(byteData) - byteData 자체는 문자이므로 이를 char로 캐스팅해준다."
//→ 판단: (거칠지만 맞음)
//→ 설명: 개념은 맞지만 정확히는 "byteData는 정수(int)이고, 이를 char로 캐스팅하면 문자로 변환됩니다."
// read()는 바이트를 int(0~255)로 반환하므로, byteData는 int 타입입니다.
// (char) 캐스팅으로 int 값을 유니코드 문자로 변환해 화면에 출력합니다.
// 예: 65 → 'A', 72 → 'H'
// 실무에서 텍스트 파일을 읽을 때는 이 방식보다 BufferedReader를 더 많이 사용합니다.
//→ 관련 코드: (char)(byteData)
//
//5. "바이너리코드. <- 뭐더라. 인코딩의 작동 원리."
//→ 설명: 모든 파일은 내부적으로 0과 1의 바이너리 데이터로 저장됩니다.
// 텍스트 파일에서 'A'는 실제로는 바이트 값 65(2진수: 01000001)로 저장됩니다.
// read()는 이 바이트 값(65)을 읽어 int로 반환하고,
// (char) 캐스팅으로 65 → 'A'로 해석하는 것입니다.
// 인코딩(UTF-8, EUC-KR 등)은 문자를 바이트로 변환하는 규칙이며,
// 한글처럼 1바이트로 표현 안 되는 문자는 여러 바이트로 나뉘어 저장됩니다.
// 그래서 한글이 포함된 파일을 바이트 단위로 읽으면 깨질 수 있습니다.
//→ 관련 코드: fis.read(), (char)(byteData)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• FileInputStream - 파일을 바이트 단위로 읽는 입력 스트림
//• read() - 1바이트를 읽어 int(0~255)로 반환, EOF면 -1 반환
//• EOF (End Of File) - 파일의 끝, -1로 표시
//• 캐스팅 (char) - int 값을 문자로 변환
//• 바이너리 데이터 - 0과 1로 구성된 원시 데이터
//• 인코딩 - 문자를 바이트로 변환하는 규칙 (UTF-8, EUC-KR 등)
//
//============================================
//보충 개념
//============================================
//• read()가 int를 반환하는 이유
//- 바이트는 0~255 범위 (256가지)
//- EOF 표시를 위해 -1이 추가로 필요 (257가지)
//- byte 타입(-128~127)으로는 0~255를 모두 표현 불가
//- 따라서 int를 사용해 0~255와 -1을 모두 표현
//└ 검색어: "Java FileInputStream read return int -1"
//
//• 한글 파일 읽기 문제
//- 한글은 UTF-8에서 3바이트로 저장됨
//- FileInputStream은 1바이트씩 읽으므로 한글이 깨짐
//- 텍스트 파일은 FileReader 또는 BufferedReader 사용 권장
//└ 검색어: "Java 한글 파일 읽기 깨짐"

