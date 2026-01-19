//#
package chapter17;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Day18_09_DataOutputStream {

	public static void main(String[] args) {

		String filePath = "datastream_output.dat";

		// DataOutputStream을 사용하여 기본형 데이터를 파일에 저장
		try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {

			dos.writeUTF("Hello, DataOutputStream!");
			dos.writeInt(123);
			dos.writeDouble(45.67);
			System.out.println("데이터가 파일에 성공적으로 저장되었습니다.");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// DataInputStream을 사용하여 기본형 데이터를 읽기
		try (DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {

			String message = dis.readUTF();
			int number = dis.readInt();
			double decimal = dis.readDouble();
			System.out.println("파일에서 읽은 데이터");
			System.out.println("Message: "+message);
			System.out.println("Number: "+number);
			System.out.println("Decimal: "+decimal);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}// main

}// class
// 여담. 파일 이름을 DataOutputStream로 해둔 채 쓰려고 하면 java.io.가 붙는다.
// String 대신 UTF?
//readUTF()에서 ()안에는 뭔가가 들어가면 오류남.
//FileOutputStream fos = new FileOutputStream(filePath)랑 DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))는 뭐가 다른 거지?

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_09_DataOutputStream.java
//주제: DataOutputStream / DataInputStream으로 기본형 데이터 저장 및 읽기
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 기본형 데이터를 바이너리로 저장/읽기]
//→ DataOutputStream은 int, double, String 같은 기본형 데이터를 타입별로 바이너리 형태로 저장합니다.
//→ DataInputStream은 저장된 순서대로 타입에 맞춰 읽어야 하며, writeInt()로 쓴 건 readInt()로 읽어야 합니다.
//→ UTF는 문자열 인코딩 방식으로, writeUTF() / readUTF()로 문자열을 처리합니다.
//
//1. "String 대신 UTF?"
//→ 설명: writeUTF() / readUTF()는 문자열을 UTF-8 인코딩으로 저장하고 읽는 메서드입니다.
// write(String)은 존재하지 않고, 반드시 writeUTF(String)을 사용해야 합니다.
// UTF는 유니코드 문자를 바이트로 변환하는 표준 인코딩 방식이며,
// 한글, 영어, 이모지 등 모든 문자를 표현할 수 있습니다.
// DataOutputStream은 기본형 타입별로 전용 메서드가 있습니다:
// writeInt(), writeDouble(), writeBoolean(), writeUTF() 등
//→ 관련 코드: dos.writeUTF("Hello, DataOutputStream!")
//
//2. "readUTF()에서 ()안에는 뭔가가 들어가면 오류남."
//→ 설명: readUTF()는 파일에서 읽기만 하므로 매개변수가 필요 없습니다.
// writeUTF("문자열")은 "저장할 문자열"을 매개변수로 받지만,
// readUTF()는 "이미 저장된 문자열을 읽어오기만" 하므로 매개변수 없이 호출합니다.
// 예: String message = dis.readUTF(); ← 괄호 안 비어있음
//→ 관련 코드: String message = dis.readUTF();
//
//3. "FileOutputStream fos = new FileOutputStream(filePath)랑 DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))는 뭐가 다른 거지?"
//→ 설명: FileOutputStream은 바이트만 쓸 수 있고, DataOutputStream은 기본형 타입별로 쓸 수 있습니다.
// FileOutputStream 단독:
// - write(byte[])만 가능
// - int를 쓰려면 직접 바이트 배열로 변환해야 함
// DataOutputStream + FileOutputStream 조합:
// - writeInt(123) 가능 ← 자동으로 4바이트로 변환
// - writeDouble(45.67) 가능 ← 자동으로 8바이트로 변환
// - writeUTF("문자열") 가능 ← 자동으로 UTF-8 바이트로 변환
// DataOutputStream은 FileOutputStream을 감싸서, 편리한 메서드를 추가로 제공합니다.
//→ 관련 코드: new DataOutputStream(new FileOutputStream(filePath))
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• DataOutputStream - 기본형 데이터를 바이너리로 저장하는 보조 스트림
//• DataInputStream - 기본형 데이터를 바이너리에서 읽는 보조 스트림
//• writeUTF(String s) - 문자열을 UTF-8 인코딩으로 저장
//• readUTF() - UTF-8로 저장된 문자열 읽기
//• writeInt(int v) - int를 4바이트로 저장
//• readInt() - 4바이트를 int로 읽기
//• writeDouble(double v) - double을 8바이트로 저장
//• readDouble() - 8바이트를 double로 읽기
//• UTF-8 - 유니코드 문자를 바이트로 변환하는 표준 인코딩
//
//============================================
//보충 개념
//============================================
//• 저장 순서와 읽기 순서가 반드시 일치해야 합니다.
//writeUTF() → writeInt() → writeDouble() 순으로 저장했다면,
//readUTF() → readInt() → readDouble() 순으로 읽어야 합니다.
//└ 검색어: "Java DataOutputStream read write order"

