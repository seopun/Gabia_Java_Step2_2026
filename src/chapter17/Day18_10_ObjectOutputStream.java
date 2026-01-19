//#Serializable #implements
package chapter17;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

//Serializable:직렬화(네트웍을 통해 바이너리로 형변환)
class Person implements Serializable { //그러네 Serializable에는 Override를 안 했네

	private String name;
	private int age;

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	@Override
	public String toString() {
		return "이름: " + name + ", 나이: " + age;
	}
}

public class Day18_10_ObjectOutputStream {

	public static void main(String[] args) throws ClassNotFoundException {

		String filePath = "person.dat";

		// ObjectOutputStream을 사용하여 객체 저장
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {

			Person person = new Person("솔데스크", 15);
			oos.writeObject(person); // 직렬화
			System.out.println("객체가 성공적으로 저장되었습니다.");

		} catch (Exception e) {
			e.printStackTrace();
		}

		// ObjectInputStream을 사용하여 객체 읽기
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))) {

			Person person2 = (Person) ois.readObject();
			System.out.println("Person 객체 읽기-> " + person2);

		} catch (IOException e) {
			e.printStackTrace();
		} // try
	}

}
// Serializable를 만들어야 하는 줄 알았는데, 이미 있었네.
//IOException는 뭐지?
// throws ClassNotFoundException가 없으면 readObject()에서 오류가 남. 왜?
// The serializable class Person does not declare a static final serialVersionUID field of type long는 뭐야.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_10_ObjectOutputStream.java
//주제: ObjectOutputStream / ObjectInputStream을 이용한 객체 직렬화 및 역직렬화
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 객체 직렬화(Serialization)]
//→ ObjectOutputStream은 객체를 바이트 스트림으로 변환(직렬화)해서 파일에 저장합니다.
//→ ObjectInputStream은 파일에서 바이트 스트림을 읽어 객체로 복원(역직렬화)합니다.
//→ Serializable 인터페이스를 구현해야 해당 클래스의 객체를 직렬화할 수 있습니다.
//
//1. "Serializable를 만들어야 하는 줄 알았는데, 이미 있었네."
//→ 설명: Serializable은 자바에서 기본 제공하는 인터페이스입니다(java.io.Serializable).
// 직접 만드는 게 아니라 implements로 가져다 쓰는 것입니다.
// 이 인터페이스는 메서드가 하나도 없는 "마커 인터페이스"로,
// "이 클래스는 직렬화 가능합니다"라는 표시만 해주는 역할입니다.
// implements Serializable만 붙이면 ObjectOutputStream이 해당 객체를 저장할 수 있습니다.
//→ 관련 코드: class Person implements Serializable
//
//2. "IOException는 뭐지?"
//→ 설명: IOException은 입출력(I/O) 작업 중 발생할 수 있는 모든 예외의 상위 타입입니다.
// 파일이 없거나, 디스크 공간이 부족하거나, 권한이 없는 등의 문제가 생기면 발생합니다.
// ObjectInputStream / ObjectOutputStream도 파일을 다루므로 IOException을 던질 수 있습니다.
//→ 관련 코드: catch (IOException e)
//
//3. "throws ClassNotFoundException가 없으면 readObject()에서 오류가 남. 왜?"
//→ 설명: readObject()는 파일에서 객체를 읽을 때, 해당 클래스 파일(.class)이 필요합니다.
// 만약 Person.class가 없거나, 클래스 이름이 바뀌었다면 ClassNotFoundException이 발생합니다.
// 이는 Checked Exception이므로 반드시 try-catch 또는 throws로 처리해야 합니다.
// main에 throws ClassNotFoundException을 붙이면,
// try-catch 없이도 컴파일이 가능하며, 예외가 발생하면 프로그램이 종료됩니다.
//→ 관련 코드: public static void main(String[] args) throws ClassNotFoundException
//
//4. "The serializable class Person does not declare a static final serialVersionUID field of type long는 뭐야."
//→ 설명: 이건 경고(warning)이며, 실행에는 문제없습니다.
// serialVersionUID는 직렬화된 객체의 버전을 관리하는 고유 ID입니다.
// 클래스를 수정(필드 추가 등)하면, 저장된 객체를 읽을 때 "버전이 다르다"며 오류가 날 수 있습니다.
// 명시적으로 선언하면 이 문제를 방지할 수 있습니다:
// private static final long serialVersionUID = 1L;
// 학습 단계에서는 무시해도 되지만, 실무에서는 명시하는 것이 권장됩니다.
//→ 관련 코드: class Person implements Serializable
//
//5. "바이너리가 뭐더라?"
//→ 설명: 바이너리(binary)는 0과 1로 이루어진 데이터입니다.
// 컴퓨터는 모든 데이터를 바이너리로 저장하지만,
// "바이너리 파일"이라 하면 사람이 읽을 수 없는 형태로 저장된 파일을 의미합니다.
// 텍스트 파일(.txt): 메모장으로 열면 읽을 수 있음
// 바이너리 파일(.dat, .obj): 메모장으로 열면 이상한 문자만 보임
// 직렬화된 객체는 바이너리 형태로 저장되므로, person.dat를 메모장으로 열면 읽을 수 없습니다.
//→ 관련 코드: oos.writeObject(person)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• ObjectOutputStream - 객체를 바이트 스트림으로 변환(직렬화)하는 클래스
//• ObjectInputStream - 바이트 스트림을 객체로 변환(역직렬화)하는 클래스
//• writeObject(Object obj) - 객체를 파일에 저장 (직렬화)
//• readObject() - 파일에서 객체를 읽기 (역직렬화), Object 타입 반환
//• Serializable - 직렬화 가능함을 표시하는 마커 인터페이스
//• 직렬화(Serialization) - 객체 → 바이트 스트림
//• 역직렬화(Deserialization) - 바이트 스트림 → 객체
//• ClassNotFoundException - 클래스 파일을 찾을 수 없을 때 발생
//• serialVersionUID - 직렬화된 객체의 버전 관리용 고유 ID
//
//============================================
//보충 개념
//============================================
//• Serializable 없이 직렬화하면 NotSerializableException 발생합니다.
//• readObject()는 Object 타입을 반환하므로 (Person)으로 캐스팅이 필요합니다.
//└ 검색어: "Java ObjectOutputStream serialization example"

// 바이너리가 뭐더라?