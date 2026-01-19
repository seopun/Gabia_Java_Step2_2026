//이 클래스는 뭐지. 뭐 이리 어려움?
//#startTime #endTime
package chapter17;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Day18_08_FileCopyMain {

	public static void main(String[] args) {

		// 복사할 원본 파일
		String sourceFilePath = "source01.txt";
		// 버퍼 없이 복사할 파일
		String destFilePathWithoutBuffer = "dest_without_buffer.txt";
		// 버퍼를 사용하여 복사할 파일
		String destFilePathWithBuffer = "dest_with_buffer.txt";

		// 원본 파일 생성 코드(10MB의 데이터 생성)
		createTestFile(sourceFilePath, 1024 * 1024 * 10); // 10MB

///==============================================================================================================

		// 버퍼를 사용하지 않고 파일 복사
		long startTime = System.nanoTime(); // 복사 시작
		copyWithoutBuffer(sourceFilePath, destFilePathWithoutBuffer);

		long endTime = System.nanoTime(); // 복사 끝
		long durationWithOutBuffer = endTime - startTime;
		System.out.println("버퍼 사용하지 않고 복사시 소요 시간: " + durationWithOutBuffer / 1_000_000 + "ms");

		// 버퍼를 사용하여 파일 복사
		startTime = System.nanoTime(); // 복사 시작
		copyWithBuffer(sourceFilePath, destFilePathWithBuffer);

		endTime = System.nanoTime(); // 복사 끝
		long durationWithBuffer = endTime - startTime;
		System.out.println("버퍼 사용하여 복사시 소요 시간: " + durationWithBuffer / 1_000_000 + "ms");

	}// main

///==============================================================================================================

	// 원본 파일 생성
	public static void createTestFile(String filePath, int sizeInBytes) {
		try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(filePath))) {

			byte[] data = new byte[sizeInBytes];
			bos.write(data);

		} catch (Exception e) {
			System.err.println("파일 생성 중 오류 발생: " + e.getMessage());
		}
	}// createTestFile

///==============================================================================================================

	// 버퍼 사용하지 않고 복사
	public static void copyWithoutBuffer(String source, String dest) {
		try (FileInputStream fis = new FileInputStream(source); FileOutputStream fos = new FileOutputStream(dest)) {

			// FileInputStream 사용시 용량지정 가능
			byte[] buffer = new byte[1024]; // 1KB 버퍼
			int bytesData;
			// 원본 파일에서 데이터를 읽어 복사 파일에 쓰기
			while ((bytesData = fis.read(buffer)) != -1) {
				fos.write(buffer, 0, bytesData);
			}
			System.out.println("파일이 성공적으로 복사되었습니다.");
		} catch (Exception e) {
			System.err.println("파일 복사 중 오류 발생: " + e.getMessage());
		}
	} // copyWithoutBuffer

	// 버퍼 사용하여 복사
	public static void copyWithBuffer(String source, String dest) {
		try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(source));
				BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(dest))) {

			// BufferedInputStream 사용시 용량지정 가능
			byte[] buffer = new byte[1024]; // 1KB 버퍼
			int bytesData;
			// 원본 파일에서 데이터를 읽어 복사 파일에 쓰기
			while ((bytesData = bis.read(buffer)) != -1) {
				bos.write(buffer, 0, bytesData);
			}
			System.out.println("파일이 성공적으로 복사되었습니다.");
		} catch (Exception e) {
			System.err.println("파일 복사 중 오류 발생: " + e.getMessage());
		}
	} // copyWithBuffer

}
//e.getLocalizedMessage()랑 e.getMessage()는 뭐가 다른 거임?
// 2048보다 1024가 안전하다. <- 무슨 차이인데?
// try는 조건에 ;를 넣어도 되는 건가?
// startTime이랑 endTime 따위는 또 뭐야?
// source01.txt에는 공백만 잔뜩 있다. 뭐야 이거. 무서워.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_08_FileCopyMain.java
//주제: 버퍼 유무에 따른 파일 복사 성능 비교 실험
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 성능 측정과 버퍼의 효과]
//→ 이 코드는 10MB 파일을 생성한 뒤, 버퍼 없이/버퍼 사용하여 복사하는 시간을 비교하는 실험 코드입니다.
//→ System.nanoTime()으로 시작/종료 시간을 측정해 성능 차이를 확인합니다.
//→ BufferedInputStream/BufferedOutputStream이 훨씬 빠른 이유를 직접 체감하도록 만든 학습용 코드입니다.
//
//1. "이 클래스는 뭐지. 뭐 이리 어려움?"
//→ 설명: 이 코드는 개념이 많이 섞여 있어 복잡해 보입니다.
// 핵심은 "버퍼를 쓰면 얼마나 빠른지 직접 측정해보자"입니다.
// ① createTestFile()로 10MB 빈 파일 생성
// ② copyWithoutBuffer()로 복사 + 시간 측정
// ③ copyWithBuffer()로 복사 + 시간 측정
// ④ 두 시간 비교 출력
// 실무에서는 이런 성능 측정 코드를 벤치마크(benchmark)라고 부릅니다.
//→ 관련 코드: 전체 구조
//
//2. "startTime이랑 endTime 따위는 또 뭐야?"
//→ 설명: System.nanoTime()은 현재 시각을 나노초 단위로 반환하는 메서드입니다.
// startTime = System.nanoTime(); // 작업 시작 전 시간
// // ... 복사 작업 ...
// endTime = System.nanoTime(); // 작업 끝난 후 시간
// duration = endTime - startTime; // 걸린 시간 = 끝 - 시작
// 1_000_000으로 나누면 밀리초(ms)로 변환됩니다.
// 실무에서 성능 측정 시 필수로 사용하는 패턴입니다.
//→ 관련 코드: System.nanoTime()
//
//3. "try는 조건에 ;를 넣어도 되는 건가?"
//→ 설명: try-with-resources에서 여러 자원을 선언할 때 세미콜론(;)으로 구분합니다.
// try (자원1; 자원2; 자원3) { ... }
// 예: try (FileInputStream fis = ...; FileOutputStream fos = ...) { ... }
// 각 자원은 try 블록 끝에서 자동으로 close()됩니다.
//→ 관련 코드: try (BufferedInputStream bis = ...; BufferedOutputStream bos = ...)
//
//4. "source01.txt에는 공백만 잔뜩 있다. 뭐야 이거. 무서워."
//→ 설명: createTestFile()은 10MB 크기의 빈 파일(0으로 채워진 바이트 배열)을 만듭니다.
// byte[] data = new byte[sizeInBytes]; // 모든 값이 0인 배열
// 텍스트 에디터로 열면 NULL 문자나 공백처럼 보이지만, 실제로는 0x00 바이트입니다.
// 파일 크기만 크게 만들어서 복사 시간 차이를 체감하려는 목적입니다.
// 실무에서도 성능 테스트용 더미(dummy) 파일을 이런 식으로 만듭니다.
//→ 관련 코드: createTestFile()
//
//5. "e.getLocalizedMessage()랑 e.getMessage()는 뭐가 다른 거임?"
//→ 설명: getMessage()는 기본 영어 에러 메시지를 반환하고,
// getLocalizedMessage()는 시스템 언어에 맞춰 번역된 메시지를 반환합니다.
// 하지만 대부분의 자바 예외는 번역을 제공하지 않아서 둘이 동일한 경우가 많습니다.
// 실무에서는 거의 getMessage()만 사용합니다.
//→ 관련 코드: e.getMessage()
//
//6. "2048보다 1024가 안전하다. <- 무슨 차이인데?"
//→ 설명: 버퍼 크기는 1024(1KB), 2048(2KB), 8192(8KB) 등 2의 거듭제곱을 많이 사용합니다.
// 1024가 "안전하다"는 것은 메모리 사용과 성능의 균형이 좋다는 의미입니다.
// - 너무 작으면(512): 읽기 횟수 증가 → 느림
// - 너무 크면(65536): 메모리 낭비, 캐시 미스 증가 가능
// 실무에서는 보통 8192(8KB)를 많이 씁니다.
//→ 관련 코드: byte[] buffer = new byte[1024]
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• System.nanoTime() - 나노초 단위 현재 시각, 성능 측정용
//• System.currentTimeMillis() - 밀리초 단위 현재 시각
//• try-with-resources 다중 자원 - 세미콜론(;)으로 구분
//• createTestFile() - 지정 크기의 테스트 파일 생성
//• byte[] buffer - 읽기/쓰기용 임시 저장 공간
//• 1_000_000 - 숫자 구분 표기(언더스코어), 가독성 향상용
//
//============================================
//보충 개념
//============================================
//• 이 코드는 BufferedStream의 성능 이점을 직접 측정하는 실험 코드입니다.
//• 10MB 파일 복사 시 버퍼 사용 여부에 따라 수십 배 차이가 날 수 있습니다.
//└ 검색어: "Java BufferedInputStream performance test"

