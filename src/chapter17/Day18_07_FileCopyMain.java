//#
package chapter17;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Day18_07_FileCopyMain {

	public static void main(String[] args) {

		// 원본 및 복사 파일 경로 설정
		String sourceFile = "IOStream.txt";
		String destFile = "copy.txt";

		// BufferedInputStream으로 읽어들여서 BufferedOutputStream으로 복사해서 저장
		try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream(sourceFile)); // 읽어오기
				BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(destFile))) {

			byte[] buffer = new byte[1024];
			int byteRead;

			while ((byteRead = bis.read(buffer)) != -1) {
				// 1024KB씩 0부터 시작해서 내용 복사하여 파일에 저장
				bos.write(buffer, 0, byteRead);
			} // while

			System.out.println("파일이 성공적으로 저장 되었습니다.");
		} catch (Exception e) {
			System.out.println("파일 복사 도중 오류 발생: " + e.getMessage());
		}
	}

}
// array랑 람다를 배울 거다
// 근데 똑같은 String일 뿐인데, 왜 File을 만들고 읽어올 수 있는 거지?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_07_FileCopyMain.java
//주제: BufferedInputStream / BufferedOutputStream을 이용한 파일 복사
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 버퍼를 이용한 효율적인 파일 복사]
//→ BufferedInputStream / BufferedOutputStream은 버퍼(1024바이트 배열)를 사용해 한 번에 여러 바이트를 읽고 써서 성능을 향상시킵니다.
//→ byte[] buffer = new byte[1024]로 임시 저장 공간을 만들어 1KB씩 묶어서 처리합니다.
//→ write(buffer, 0, byteRead)는 버퍼의 0번 인덱스부터 실제로 읽은 바이트 수만큼만 씁니다.
//
//1. "근데 똑같은 String일 뿐인데, 왜 File을 만들고 읽어올 수 있는 거지?"
//→ 설명: String은 단순한 텍스트 데이터이지만, FileInputStream / FileOutputStream은
// 그 문자열을 "파일 경로"로 해석해서 실제 파일 시스템에 접근합니다.
// 예: "IOStream.txt"라는 문자열 → 운영체제에 "이 이름의 파일 찾아줘" 요청
// → 디스크에서 해당 파일을 찾아 열기 → 바이트 단위로 읽기/쓰기
// 즉, String 자체가 파일이 되는 게 아니라, String을 파일 경로로 사용하는 것입니다.
//→ 관련 코드: new FileInputStream(sourceFile)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• BufferedInputStream - 버퍼를 사용해 파일 읽기 성능 향상
//• BufferedOutputStream - 버퍼를 사용해 파일 쓰기 성능 향상
//• byte[] buffer - 임시 저장 공간, 보통 1024바이트 또는 8192바이트 사용
//• read(byte[] b) - 버퍼 배열 크기만큼 읽어서 배열에 저장, 실제 읽은 바이트 수 반환
//• write(byte[] b, int off, int len) - 배열의 off 위치부터 len 개수만큼만 쓰기
//• FileInputStream(String path) - 문자열 경로를 받아 파일을 엽니다
//
//============================================
//보충 개념
//============================================
//• 파일 복사는 "읽기 → 쓰기"를 반복하며, 버퍼를 사용하면 1024바이트씩 묶어서 처리해 훨씬 빠릅니다.
//• write(buffer, 0, byteRead)에서 byteRead를 쓰는 이유는, 마지막 읽기에서 1024바이트보다 적게 읽힐 수 있기 때문입니다.
//└ 검색어: "Java BufferedInputStream file copy", "byte buffer file copy performance"
