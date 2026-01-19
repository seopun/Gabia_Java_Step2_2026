//#
package chapter17;

import java.io.FileOutputStream;

public class Day18_04_FileOutputStreamMain {

	public static void main(String[] args) {

		// 파일 경로 설정
		String filePath = "outputstream.txt";
		String data = "Hello, this is a test of FileOutputStream.";

		
		try (FileOutputStream fos = new FileOutputStream(filePath)) {
			//문자열 데이터를 바이트 배열로 변환하여 파일에 저장
			fos.write(data.getBytes());
			System.out.println("파일에 데이터가 성공적으로 저장되었습니다.");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("파일 쓰는 도중 오류 발생: " + e.getMessage());
		}
		
	}

}
// FileOutputStream?
// 이미지도 가능함. 대부분 input output을 쓴다

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_04_FileOutputStramMain.java
//주제: FileOutputStream을 이용한 바이트 단위 파일 쓰기
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 바이트 스트림과 문자 스트림의 차이]
//→ FileOutputStream은 바이트(byte) 단위로 데이터를 파일에 쓰는 클래스입니다.
//→ FileWriter는 문자(character) 단위, FileOutputStream은 바이트 단위로 동작합니다.
//→ getBytes()로 문자열을 바이트 배열로 변환해야 FileOutputStream에 쓸 수 있습니다.
//
//1. "FileOutputStream?"
//→ 판단: (맞음)
//→ 설명: FileOutputStream은 바이트(byte) 단위로 데이터를 파일에 쓰는 출력 스트림 클래스입니다.
// FileWriter가 텍스트(문자) 전용이라면, FileOutputStream은 모든 종류의 데이터를 쓸 수 있습니다.
// 텍스트뿐만 아니라 이미지, 음악, 동영상, 압축 파일 등 바이너리 데이터도 처리할 수 있습니다.
// 실무에서는 파일 복사, 이미지 저장, 파일 다운로드 구현 등에 사용됩니다.
// write(byte[] b) 메서드로 바이트 배열을 파일에 기록합니다.
//→ 관련 코드: new FileOutputStream(filePath)
//
//2. "이미지도 가능함. 대부분 input output을 쓴다"
//→ 판단: (맞음)
//→ 설명: 정확한 이해입니다.
// FileOutputStream은 바이트 스트림이므로 이미지, 동영상, PDF 등 
// 모든 종류의 파일을 쓸 수 있습니다.
// JPG, PNG 이미지 파일을 저장하거나, 네트워크에서 받은 파일을 디스크에 저장할 때 사용합니다.
// "대부분 input output을 쓴다"는 말은 FileInputStream(읽기)와 FileOutputStream(쓰기)을 
// 함께 사용하는 경우가 많다는 뜻으로, 파일 복사가 대표적인 예입니다.
// 실무에서는 사용자가 업로드한 프로필 사진을 서버에 저장하거나,
// Excel 리포트를 생성해 다운로드하는 기능에 FileOutputStream이 사용됩니다.
//→ 관련 코드: FileOutputStream
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• FileOutputStream - 바이트 단위로 파일에 데이터를 쓰는 출력 스트림
//└ 어원: file(파일) + output(출력) + stream(스트림)
//• write(byte[] b) - 바이트 배열을 파일에 기록
//• getBytes() - 문자열을 바이트 배열로 변환
//└ String의 메서드, 기본 UTF-8 인코딩 사용
//• flush() - 버퍼에 남은 데이터를 강제로 출력
//• close() - 스트림을 닫고 자원 해제
//• OutputStream - 바이트 출력 스트림의 최상위 추상 클래스
//• InputStream - 바이트 입력 스트림의 최상위 추상 클래스
//
//============================================
//보충 개념
//============================================
//
//• FileWriter vs FileOutputStream 비교
//
//┌─────────────────┬──────────────┬──────────────────┐
//│ 클래스          │   단위       │   용도           │
//├─────────────────┼──────────────┼──────────────────┤
//│ FileWriter      │ 문자(char)   │ 텍스트 파일 전용 │
//│ FileOutputStream│ 바이트(byte) │ 모든 종류 파일   │
//└─────────────────┴──────────────┴──────────────────┘
//
//FileWriter 예시:
//FileWriter fw = new FileWriter("text.txt");
//fw.write("Hello");  // 문자열 그대로 쓰기
//fw.close();
//
//FileOutputStream 예시:
//FileOutputStream fos = new FileOutputStream("text.txt");
//fos.write("Hello".getBytes());  // 바이트 배열로 변환 필수
//fos.close();
//
//→ 텍스트 파일만 다룬다면 FileWriter가 더 간편합니다.
//→ 이미지, 동영상 등 바이너리 파일은 FileOutputStream만 가능합니다.
//
//• getBytes() 메서드
//
//String data = "Hello";
//byte[] bytes = data.getBytes();
//
//→ 문자열을 바이트 배열로 변환합니다.
//→ 기본적으로 시스템의 기본 문자셋(보통 UTF-8)을 사용합니다.
//→ 특정 인코딩 지정 가능: data.getBytes("UTF-8")
//
//• 이미지 파일 저장 예시
//
//// 이미지를 바이트 배열로 읽어온 후 저장
//byte[] imageBytes = getImageFromWeb();  // 어딘가에서 이미지 받아옴
//FileOutputStream fos = new FileOutputStream("profile.jpg");
//fos.write(imageBytes);
//fos.close();
//
//→ JPG, PNG 등 이미지는 바이너리 데이터이므로 FileOutputStream을 사용해야 합니다.
//
//• 파일 복사 예시 (Input + Output 함께 사용)
//
//FileInputStream input = new FileInputStream("source.jpg");
//FileOutputStream output = new FileOutputStream("copy.jpg");
//
//byte[] buffer = new byte[1024];
//int length;
//while ((length = input.read(buffer)) > 0) {
//  output.write(buffer, 0, length);
//}
//
//input.close();
//output.close();
//
//→ FileInputStream으로 읽고, FileOutputStream으로 쓰면 파일 복사가 됩니다.
//
//• 바이트 스트림 vs 문자 스트림
//
//바이트 스트림 (InputStream/OutputStream):
//- 1바이트 단위로 읽고 쓰기
//- 모든 종류의 파일 처리 가능
//- 예: FileInputStream, FileOutputStream, BufferedInputStream
//
//문자 스트림 (Reader/Writer):
//- 2바이트(char) 단위로 읽고 쓰기
//- 텍스트 파일만 처리
//- 문자 인코딩 자동 처리
//- 예: FileReader, FileWriter, BufferedReader, BufferedWriter
//
//• BufferedOutputStream과 함께 사용
//
//// 성능 향상을 위해 BufferedOutputStream 추가
//BufferedOutputStream bos = new BufferedOutputStream(
//  new FileOutputStream("output.txt")
//);
//bos.write(data.getBytes());
//bos.close();
//
//→ BufferedWriter처럼 BufferedOutputStream도 버퍼를 사용해 성능을 높입니다.
//
//============================================
//막혔던 부분
//============================================
//• "FileOutputStream?"
//→ 검색어: "Java FileOutputStream 사용법", "바이트 스트림 파일 쓰기", "FileWriter FileOutputStream 차이"
