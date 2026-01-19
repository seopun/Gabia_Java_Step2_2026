//#
package chapter17;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Day18_06_FileIOStreamMain {

	public static void main(String[] args) {

		// FileIOStream: 1byte -> 인코딩("UTF-8")
		// FileInputStream(바이트 단위로 읽기), FileOutputStream(바이트 단위로 쓰기)
		// 이미지,오디오,영상등의 파일을 바이너리 코드로 변환하여 입력 또는 출력

		String data = "Hello, this is a test of" + " FileInputStream and FileOutputStream.";
		String filePath = "IOStream.txt";

		// FileOutputStream을 사용하여 파일에 데이터 저장
		try (FileOutputStream fos = new FileOutputStream(filePath)) {

			fos.write(data.getBytes()); // 1byte로 쓰므로 인코딩이 필요
			System.out.println("파일에 데이터가 성공적으로 저장되었습니다.");

		} catch (IOException e) {
			e.printStackTrace();
		}

		// -----------------------------------------------------------

		// FileInputStream을 사용하여 파일에서 데이터 읽기
		try (FileInputStream fis = new FileInputStream(filePath)) {

			int content;
			System.out.println("---파일 데이터---");
			while ((content = fis.read()) != -1) {
				System.out.print((char) content);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
// IOException는 뭐더라.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_06_FileIOStreamMain.java
//주제: FileInputStream / FileOutputStream + IOException
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 바이트 스트림과 IOException]
//→ FileInputStream / FileOutputStream은 바이트 단위로 모든 종류의 파일을 읽고 씁니다.
//→ IOException은 입출력 작업(I/O)에서 문제가 생겼을 때 발생하는 대표적인 체크 예외입니다.
//
//1. "IOException는 뭐더라."
//→ 설명: IOException은 파일, 네트워크, 콘솔 입출력처럼 외부 자원과 통신하는 과정에서
// 문제가 생겼을 때 던져지는 예외의 상위 타입입니다.
// 예를 들어:
// - 파일이 없음 (경로 오타, 권한 부족)
// - 디스크 가득 참
// - 네트워크 연결 끊김
// 이런 상황에서 하위 예외(FileNotFoundException 등)들이 IOException을 상속해 발생합니다.
// 체크 예외이기 때문에, 컴파일러가 try-catch 또는 throws를 강제합니다.
//→ 관련 코드: catch (IOException e)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• FileOutputStream - 바이트 단위 파일 쓰기 스트림
//• FileInputStream - 바이트 단위 파일 읽기 스트림
//• getBytes() - 문자열을 바이트 배열로 변환
//• read() - 1바이트 읽어 int로 반환, EOF면 -1
//• IOException - 입출력(I/O) 과정에서 발생하는 예외의 상위 클래스
//• FileNotFoundException - 지정한 파일이 존재하지 않을 때 발생 (IOException의 하위 클래스)
//
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• 이 코드는 "쓰기 → 다시 읽기"의 바이트 스트림 전체 흐름을 보여주는 예제입니다.
//• IOException은 파일 경로가 잘못되었을 때, 디스크/권한 문제로 읽기·쓰기가 실패했을 때 주로 발생합니다.
//└ 검색어: "Java IOException 의미", "FileNotFoundException vs IOException"
