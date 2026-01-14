//#LinkedList #List_Interface
package chapter14.arrayList;

import java.util.ArrayList;
import java.util.List;

public class Day15_01_List {
	
	public static void main(String[] args) {
	
		// ArrayList<String> student = new ArrayList<String>();
		List<String> students = new ArrayList<String>(); // List가 부모 객체이므로 이런 식의 표현도 가능
		
		students.add("Alice"); // <- 메인 안에서만 실행이 된다. 왜?
		students.add("Bob");
		students.add("Charlie");
		students.add("Diana");
		
		//학생출력
		System.out.println("===== student List =====");
		for (String student:students) { //이거 항상 int i의 형태로 썼는데, String도 되는구나.
			//students가 배열인가? []도 없는데, 향상된 for문이 되네.
			System.out.println(student);
		}
			
		//컬렉션에서 취급하는 건 반드시 객체여야 한다.
		//특정 학생을 제거
		students.remove("Bob"); // <- remove라는 메서드가 이미 포함되어 있음
				
		//제거 후 학생출력
		System.out.println("\n===== After student List =====");
		for (String student:students) { //이거 항상 int만 써서 몰랐는데, String도 되는구나.
			System.out.println(student);
		}
		
		
		
	}
	
}
//근데 students가 컬렉션인 거면, for(Integer student:students)의 형태로만 int가 출력 가능한가?

//--- 보충 각주 ---
//
//[코드 핵심 개념 - List 인터페이스와 ArrayList 구현체]
//→ List<String> students = new ArrayList<String>();
// 이 코드는 인터페이스(List)로 선언하고 구현체(ArrayList)로 생성하는 다형성 패턴입니다.
//→ List는 인터페이스이므로 직접 객체를 만들 수 없고, ArrayList가 List를 구현한 실제 클래스입니다.
//→ 이렇게 인터페이스 타입으로 선언하면 나중에 다른 구현체(LinkedList 등)로 쉽게 교체 가능합니다.
//→ 현업에서는 항상 인터페이스 타입으로 선언하는 것을 권장합니다(유연성 확보).
//
//[코드 핵심 개념 - ArrayList vs 배열]
//→ ArrayList는 동적 크기 조절이 가능한 "확장 가능한 배열"입니다.
//→ 배열 vs ArrayList 차이:
// - 배열: 고정 크기, 생성 후 크기 변경 불가, int[] arr = new int[5];
// - ArrayList: 동적 크기, add/remove로 자유롭게 추가/삭제 가능
//→ ArrayList는 내부적으로 배열을 사용하지만, 크기가 부족하면 자동으로 새 배열을 만들어 복사합니다.
//→ 현업에서는 배열보다 ArrayList를 압도적으로 많이 사용합니다.
//
//[코드 핵심 개념 - 향상된 for문 (for-each)]
//→ for (String student : students) 형태를 "향상된 for문" 또는 "for-each문"이라 합니다.
//→ 배열과 Iterable 인터페이스를 구현한 컬렉션(List, Set 등)에 모두 사용 가능합니다.
//→ 장점: 인덱스 관리 불필요, 코드가 간결하고 가독성 좋음
//→ 단점: 인덱스 접근 불가, 요소 수정/삭제 불가
//→ 현업에서는 단순 순회 시 향상된 for문을 선호합니다.
//
//1. "List가 부모 객체이므로 이런 식의 표현도 가능"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ 정확히는 "List는 인터페이스이고 ArrayList는 그것을 구현한 클래스"입니다.
// 부모-자식이 아니라 인터페이스-구현체 관계입니다.
//→ 인터페이스 타입으로 선언하면:
// - 구현체 교체 용이: List<String> students = new LinkedList<>();로 쉽게 변경
// - 의존성 감소: List의 메서드만 사용하므로 ArrayList 특화 기능에 의존 안 함
//→ 현업 원칙: "인터페이스로 선언, 구현체로 생성"
//
//2. "메인 안에서만 실행이 된다. 왜?"
//→ 판단: 학습 질문
//→ main 메서드는 프로그램의 진입점(entry point)입니다.
// 자바 프로그램은 main 메서드부터 실행을 시작하기 때문입니다.
//→ students.add()는 "메서드 호출"이므로, 어떤 메서드 안에든 있어야 합니다.
// 클래스 레벨(멤버변수 선언부)에는 실행문을 직접 쓸 수 없습니다.
//→ 다른 메서드를 만들어도 실행 가능:
// public void addStudents() {
//     students.add("Alice");
// }
// 하지만 이 메서드도 main에서 호출해야 실행됩니다.
//
//3. "이거 항상 int i의 형태로 썼는데, String도 되는구나."
//→ 판단: 맞는 설명
//→ 향상된 for문의 변수 타입은 컬렉션/배열의 요소 타입과 일치해야 합니다.
// - List<String>이면 for (String s : list)
// - List<Integer>이면 for (Integer i : list)
// - int[] 배열이면 for (int i : array)
//→ 타입이 맞지 않으면 컴파일 에러가 발생합니다.
//
//4. "students가 배열인가? []도 없는데, 향상된 for문이 되네."
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ students는 배열이 아니라 ArrayList(List 컬렉션)입니다.
//→ 향상된 for문은 배열뿐 아니라 Iterable 인터페이스를 구현한 모든 컬렉션에 사용 가능합니다.
// List, Set, Queue 등 모든 컬렉션이 Iterable을 구현하므로 for-each 사용 가능합니다.
//→ 차이점:
// - 배열: String[] arr = {"A", "B"}; for (String s : arr)
// - 컬렉션: List<String> list = ...; for (String s : list)
// 둘 다 같은 문법으로 순회 가능합니다.
//
//5. "컬렉션에서 취급하는 건 반드시 객체여야 한다."
//→ 판단: 맞는 설명
//→ 컬렉션은 제네릭을 사용하며, 제네릭은 참조형(객체)만 허용합니다.
//→ 기본형(int, double 등)은 직접 사용 불가:
// List<int> list; // 컴파일 에러
// List<Integer> list; // OK - wrapper 클래스 사용
//→ 오토박싱으로 인해 기본형 값을 넣어도 자동으로 wrapper 객체로 변환됩니다:
// List<Integer> numbers = new ArrayList<>();
// numbers.add(10); // int 10이 자동으로 Integer.valueOf(10)으로 박싱됨
//→ 현업에서는 이 때문에 대량의 숫자 데이터는 컬렉션보다 기본형 배열(int[])을 선호합니다.
//
//6. "remove라는 메서드가 이미 포함되어 있음"
//→ 판단: 맞는 설명
//→ List 인터페이스는 add, remove, get, size 등 다양한 메서드를 제공합니다.
//→ remove()는 두 가지 형태가 있습니다:
// - remove(Object o): 특정 객체 제거 (예: students.remove("Bob"))
// - remove(int index): 특정 인덱스의 요소 제거 (예: students.remove(0))
//→ 현업에서는 이런 컬렉션 메서드를 활용해 데이터를 유연하게 관리합니다.
//
//7. "근데 students가 컬렉션인 거면, for(Integer student:students)의 형태로만 int가 출력 가능한가?"
//→ 판단: 틀렸거나 오해의 소지가 있음
//→ 타입은 컬렉션의 제네릭 타입과 일치해야 합니다.
// - List<Integer> numbers면 for (Integer num : numbers)
// - List<String> students면 for (String student : students)
//→ students는 List<String>이므로 for (String student : students)만 가능합니다.
// for (Integer student : students)는 타입 불일치로 컴파일 에러입니다.
//→ 정수를 출력하려면:
// List<Integer> numbers = new ArrayList<>();
// numbers.add(10);
// numbers.add(20);
// for (Integer num : numbers) {
//     System.out.println(num); // 10, 20 출력
// }
//→ 현업에서는 타입 안전성을 위해 제네릭 타입을 항상 명시하고, 그에 맞게 사용합니다.

//키워드 추천 목록
//
//학습하신 내용을 바탕으로 다음 키워드들을 추가로 학습하시면 도움이 됩니다:
//#List_Interface - List 인터페이스의 메서드와 특징
//#ArrayList_vs_Array - 동적 배열 vs 고정 배열의 차이
//#Polymorphism - 인터페이스 타입 선언의 다형성 활용
//#Enhanced_For_Loop - 향상된 for문(for-each)의 동작 원리
//#Iterable_Interface - 컬렉션이 순회 가능한 이유
//#ArrayList_Internal_Structure - ArrayList의 내부 배열 확장 메커니즘
//#LinkedList - ArrayList의 대안, 연결 리스트 구조
//#Collection_Framework - List, Set, Map 등 자바 컬렉션 체계