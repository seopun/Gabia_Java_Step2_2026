//#
package chapter14.vector;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Day16_02_VectorBoardMain {

	public static void main(String[] args) {

		// List<Board> syncList=new Vector<Board>();
		List<Day16_02_Board> syncList = Collections.synchronizedList(new ArrayList<>());

		// Board 객체생성==내용
		Day16_02_Board b = new Day16_02_Board("제목1", "내용1", "글쓴이1");
		syncList.add(b);

		// 자바8서부터 아래의 형태도 가능해짐
		syncList.add(new Day16_02_Board("제목2", "내용2", "글쓴이2"));
		syncList.add(new Day16_02_Board("제목3", "내용3", "글쓴이3"));
		syncList.add(new Day16_02_Board("제목4", "내용4", "글쓴이4"));
		syncList.add(new Day16_02_Board("제목5", "내용5", "글쓴이5"));

		for (int i = 0; i < syncList.size(); i++) {
			Day16_02_Board board = syncList.get(i);
			System.out.println(board.subject + "\t" + board.content + "\t" + board.writer);
		} // for

		// 내용삭제
		syncList.remove(2); // 인덱스 2번을 지운다
		System.out.println();

		for (int i = 0; i < syncList.size(); i++) {
			Day16_02_Board board = syncList.get(i);
			System.out.println(board.subject + "\t" + board.content + "\t" + board.writer);
		} // for
		
		syncList.remove(2); // 인덱스 2번을 지운다
		System.out.println();
		
		for (int i = 0; i < syncList.size(); i++) {
			Day16_02_Board board = syncList.get(i);
			System.out.println(board.subject + "\t" + board.content + "\t" + board.writer);
		} // for
	}

}
//List<Board> syncList=new Vector<Board>();를 쓰면 용량이 기하급수적으로 늘어남. <- 왜지?
//Collection이랑 Collections는 뭐가 다른 거지? 왜 Collection인 상태에서는 sync...를 못 불러오지?
//syncList가 왜 컬렉션이지? 애당초 컬렉션의 기준이 뭐지?
//get(i)가 뭐더라. 컬렉션에서 끌고 오는 메서드던가.
//오, 인덱스 2에 적힌 내용 전체를 지울 수 있네. subject만 지운다든지 하는 건 안 되나?
//오후수업은 set부터 시작함

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_02_Board.java, Day16_02_VectorBoardMain.java
//주제: Collections.synchronizedList를 활용한 게시판 데이터 관리
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - 동기화된 리스트로 객체 관리]
//→ Collections.synchronizedList()를 사용하여 멀티스레드 환경에서 안전한 리스트를 생성합니다.
//→ 사용자 정의 클래스(Board)의 객체를 리스트에 저장하고 관리합니다.
//
//1. "List<Board> syncList=new Vector<Board>();를 쓰면 용량이 기하급수적으로 늘어남. <- 왜지?"
//→ 판단: (오해)
//→ 설명: "기하급수적"이라는 표현은 과장된 것이며, 실제로는 "2배씩" 증가합니다.
// 
// Vector의 용량 증가:
// • 초기 10 → 20 → 40 → 80 → 160 → 320...
// • 이것은 기하급수(지수 증가)가 맞지만, 문제가 되는 것은 아닙니다
// 
// ArrayList의 용량 증가:
// • 초기 10 → 15 → 22 → 33 → 49 → 73...
// • 1.5배씩 증가 (50% 증가)
// 
// 차이점:
// Vector는 2배씩 늘어나므로 메모리를 더 많이 사용합니다.
// 예를 들어 100개 데이터가 필요할 때:
// • Vector: 160칸 확보 (60칸 낭비)
// • ArrayList: 약 110칸 확보 (10칸 낭비)
// 
// 하지만 "기하급수적으로 늘어나서 문제"라기보다는 "ArrayList보다 메모리 효율이 낮다"가 정확한 표현입니다.
// 실무에서는 이 차이가 크게 문제되지 않으며, Vector를 사용하지 않는 진짜 이유는 "레거시 클래스"이기 때문입니다.
//→ 관련 코드: // List<Board> syncList=new Vector<Board>();
//
//2. "Collection이랑 Collections는 뭐가 다른 거지? 왜 Collection인 상태에서는 sync...를 못 불러오지?"
//→ 판단: (질문/학습 필요)
//→ 설명: 둘은 완전히 다른 것입니다.
// 
// Collection (단수, 인터페이스):
// • List, Set, Queue 등의 상위 인터페이스
// • "컬렉션이 가져야 할 기본 기능"을 정의한 설계도
// • add(), remove(), size() 등의 메서드 정의
// • 직접 객체를 만들 수 없음 (인터페이스이므로)
// 
// Collections (복수, 유틸리티 클래스):
// • 컬렉션을 다루는 유틸리티(도구) 메서드를 모아놓은 클래스
// • synchronizedList(), sort(), reverse() 등의 정적 메서드 제공
// • 모든 메서드가 static이므로 객체 생성 없이 바로 호출
// 
// 왜 Collection에서는 synchronizedList를 못 부르나?
// • Collection은 인터페이스라서 메서드 정의만 있고 구현이 없습니다
// • synchronizedList()는 Collections 클래스의 정적 메서드입니다
// • 사용법: Collections.synchronizedList() (클래스명.메서드명)
// 
// 비유:
// • Collection = "차량"이라는 개념 (인터페이스)
// • ArrayList = "승용차"라는 구체적인 차 (구현 클래스)
// • Collections = "정비소"의 도구들 (유틸리티 클래스)
//→ 관련 코드: Collections.synchronizedList(new ArrayList<>())
//
//3. "syncList가 왜 컬렉션이지? 애당초 컬렉션의 기준이 뭐지?"
//→ 판단: (질문/학습 필요)
//→ 설명: 컬렉션(Collection)은 "여러 객체를 모아서 관리하는 자료구조"를 통칭하는 용어입니다.
// 
// 컬렉션의 기준:
// 1) 여러 데이터를 담을 수 있음
// 2) Collection 인터페이스를 구현함
// 3) add, remove, size 같은 공통 메서드를 제공함
// 
// 컬렉션의 종류:
// • List: 순서가 있고 중복 허용 (ArrayList, LinkedList, Vector)
// • Set: 순서 없고 중복 불허 (HashSet, TreeSet)
// • Queue: 대기열 구조 (LinkedList, PriorityQueue)
// • Map: 키-값 쌍으로 저장 (HashMap, TreeMap) - 엄밀히는 Collection 인터페이스를 구현하지 않지만 컬렉션 프레임워크에 포함
// 
// syncList가 컬렉션인 이유:
// • List<Day16_02_Board> 타입이므로 List 인터페이스를 구현함
// • List는 Collection을 상속받음
// • 따라서 syncList는 컬렉션입니다
// 
// Collections.synchronizedList()의 동작:
// • 기존 ArrayList를 감싸서 동기화 기능만 추가한 래퍼(wrapper)를 반환
// • 내부적으로는 여전히 ArrayList이지만, 모든 메서드에 synchronized가 적용됨
//→ 관련 코드: List<Day16_02_Board> syncList
//
//4. "get(i)가 뭐더라. 컬렉션에서 끌고 오는 메서드던가."
//→ 판단: (거칠지만 맞음)
//→ 설명: get(int index)는 리스트에서 지정한 인덱스의 요소를 "가져오는(조회하는)" 메서드입니다.
// 
// 동작:
// • syncList.get(0) → 첫 번째 Board 객체 반환
// • syncList.get(1) → 두 번째 Board 객체 반환
// • 리스트의 내용은 변하지 않음 (조회만 함)
// 
// "끌고 온다"는 표현:
// 정확히는 "참조를 가져온다"입니다.
// 객체 자체가 이동하는 것이 아니라, 객체가 있는 위치를 알려주는 것입니다.
// 
// 코드 흐름:
// ```java
// Day16_02_Board board = syncList.get(i);
// // syncList의 i번째 위치에 있는 Board 객체의 참조를 board 변수에 저장
// System.out.println(board.subject);
// // board가 가리키는 객체의 subject 필드에 접근
// ```
// 
// pop()과의 차이:
// • get(i): 조회만 함, 리스트에 그대로 남음
// • pop(): 제거하고 반환, 리스트에서 사라짐
//→ 관련 코드: Day16_02_Board board = syncList.get(i);
//
//5. "오, 인덱스 2에 적힌 내용 전체를 지울 수 있네. subject만 지운다든지 하는 건 안 되나?"
//→ 판단: (질문/중요한 개념)
//→ 설명: remove()는 리스트에서 객체 전체를 제거하는 것이므로, 객체의 일부 필드만 지울 수는 없습니다.
// 
// remove()의 동작:
// • syncList.remove(2) → 인덱스 2의 Board 객체 전체를 리스트에서 제거
// • Board 객체 자체가 리스트에서 사라짐
// 
// 필드만 수정하고 싶다면:
// ```java
// // 방법 1: get()으로 가져와서 필드 수정
// Day16_02_Board board = syncList.get(2);
// board.subject = "";  // subject만 빈 문자열로 변경
// // 객체는 리스트에 그대로 남아있음
// 
// // 방법 2: setter 사용 (필드가 private인 경우)
// syncList.get(2).setSubject("");
// ```
// 
// 현재 코드의 문제점:
// Board 클래스의 필드가 public이므로 외부에서 직접 수정 가능합니다.
// 실무에서는 필드를 private으로 하고 getter/setter를 사용하는 것이 권장됩니다.
// 
// 개념 정리:
// • remove(): 리스트에서 객체를 완전히 제거
// • get() + 필드 수정: 객체는 유지하되 내용만 변경
//→ 관련 코드: syncList.remove(2);
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• List.get(int index) - 지정한 인덱스의 요소를 조회하여 반환 (리스트는 변경 없음)
//• List.remove(int index) - 지정한 인덱스의 요소를 제거하고 반환 (리스트에서 삭제됨)
//• Collections.synchronizedList(List) - List를 동기화된 버전으로 래핑
//└ Collections: 복수형, 유틸리티 클래스
//• Collection - 인터페이스, List/Set/Queue의 상위 인터페이스
//└ Collection: 단수형, 설계도
//• 컬렉션 프레임워크 - 자바에서 자료구조를 다루는 표준 라이브러리
//• 래퍼(Wrapper) - 기존 객체를 감싸서 기능을 추가하는 디자인 패턴
//• 필드(Field) - 클래스 내부의 변수 (subject, content, writer)
//
//============================================
//Collection vs Collections 완벽 비교
//============================================
//| 구분 | Collection | Collections |
//|------|------------|-------------|
//| 형태 | 인터페이스 | 유틸리티 클래스 |
//| 단/복수 | 단수 (하나의 개념) | 복수 (여러 도구 모음) |
//| 역할 | 자료구조의 설계도 | 자료구조를 다루는 도구 |
//| 객체 생성 | 불가 (추상) | 불가 (생성자 private) |
//| 주요 기능 | add(), remove() 등 | sort(), reverse(), synchronizedList() 등 |
//| 사용 예 | Collection<String> c | Collections.sort(list) |
//
//============================================
//코드 상세 분석
//============================================
//• List<Day16_02_Board> syncList
//→ Board 타입만 저장할 수 있는 동기화된 리스트
//→ 타입: List 인터페이스 (유연성 확보)
//→ 실제 구현: ArrayList를 synchronizedList로 래핑
//
//• syncList.add(new Day16_02_Board("제목2", "내용2", "글쓴이2"))
//→ new로 Board 객체 생성과 동시에 리스트에 추가
//→ 별도 변수에 저장하지 않고 바로 추가 (Java 8+에서 가능)
//→ 이전 코드의 b 변수 생성 방식보다 간결함
//
//• for (int i = 0; i < syncList.size(); i++)
//→ 전통적인 for 루프로 리스트 순회
//→ size()로 리스트 크기를 확인하며 반복
//
//• Day16_02_Board board = syncList.get(i)
//→ i번째 Board 객체의 참조를 가져옴
//→ 리스트에는 그대로 남아있음
//
//• board.subject, board.content, board.writer
//→ public 필드에 직접 접근
//→ 실무에서는 비권장 (캡슐화 위반)
//
//• syncList.remove(2)
//→ 인덱스 2의 Board 객체를 리스트에서 완전히 제거
//→ 이후 인덱스들이 자동으로 앞으로 당겨짐
//→ 첫 번째 remove(2) 후: "제목3"이 사라지고 "제목4"가 인덱스 2가 됨
//→ 두 번째 remove(2) 후: "제목4"가 사라지고 "제목5"가 인덱스 2가 됨
//
//============================================
//코드 개선 제안
//============================================
//1. Board 클래스 캡슐화
// 현재: public String subject;
// 개선: private String subject; + getter/setter
// 이유: 외부에서 무분별한 수정 방지
//
//2. toString() 메서드 추가
// ```java
// @Override
// public String toString() {
//     return subject + "\t" + content + "\t" + writer;
// }
// ```
// → System.out.println(board); 만으로 출력 가능
//
//3. 향상된 for 루프 사용
// 현재: for (int i = 0; i < syncList.size(); i++)
// 개선: for (Day16_02_Board board : syncList)
// 장점: 간결하고 인덱스 관리 불필요
//
//4. 반복되는 출력 로직을 메서드로 분리
// ```java
// public static void printBoards(List<Day16_02_Board> list) {
//     for (Day16_02_Board board : list) {
//         System.out.println(board.subject + "\t" + board.content + "\t" + board.writer);
//     }
//     System.out.println();
// }
// ```
//
//5. 멀티스레드가 불필요하면 ArrayList 사용
// 현재: Collections.synchronizedList(new ArrayList<>())
// 개선: new ArrayList<>() (단일 스레드 환경이라면)
// 이유: 불필요한 동기화 오버헤드 제거
//
//============================================
//remove() 후 인덱스 변화 이해
//============================================
//초기 상태:
//인덱스 0: 제목1, 내용1, 글쓴이1
//인덱스 1: 제목2, 내용2, 글쓴이2
//인덱스 2: 제목3, 내용3, 글쓴이3
//인덱스 3: 제목4, 내용4, 글쓴이4
//인덱스 4: 제목5, 내용5, 글쓴이5
//
//syncList.remove(2) 후:
//인덱스 0: 제목1, 내용1, 글쓴이1
//인덱스 1: 제목2, 내용2, 글쓴이2
//인덱스 2: 제목4, 내용4, 글쓴이4 ← 앞으로 당겨짐
//인덱스 3: 제목5, 내용5, 글쓴이5 ← 앞으로 당겨짐
//
//다시 syncList.remove(2) 후:
//인덱스 0: 제목1, 내용1, 글쓴이1
//인덱스 1: 제목2, 내용2, 글쓴이2
//인덱스 2: 제목5, 내용5, 글쓴이5 ← 앞으로 당겨짐
//
//주의: 반복문 안에서 remove()할 때는 인덱스를 역순으로 돌려야 합니다
//
//============================================
//필드 수정 vs 객체 제거
//============================================
//시나리오 1: 제목만 변경하고 싶을 때
//```java
//Day16_02_Board board = syncList.get(2);
//board.subject = "변경된 제목";
//// 리스트: [제목1, 제목2, 변경된 제목, 제목4, 제목5]
//```
//
//시나리오 2: 게시글 전체를 삭제하고 싶을 때
//```java
//syncList.remove(2);
//// 리스트: [제목1, 제목2, 제목4, 제목5]
//```
//
//시나리오 3: 내용을 비우고 싶을 때 (삭제 표시)
//```java
//Day16_02_Board board = syncList.get(2);
//board.subject = "[삭제된 게시글]";
//board.content = "";
//board.writer = "";
//// 리스트: [제목1, 제목2, [삭제된 게시글], 제목4, 제목5]
//```
//
//실무에서는 보통 삭제 플래그를 추가합니다:
//```java
//class Board {
//  private boolean deleted = false;
//  // ...
//}
//```
//
//============================================
//실무 권장사항
//============================================
//• 필드는 private으로 선언하고 getter/setter 사용
//• toString() 메서드 오버라이드하여 출력 간소화
//• 멀티스레드가 필요 없으면 ArrayList 사용
//• 멀티스레드가 필요하면 Collections.synchronizedList 사용
//• Vector는 사용하지 마세요 (레거시)
//• 반복되는 로직은 메서드로 분리
//• 향상된 for 루프 활용 (for-each)
//
//============================================
//막혔던 부분
//============================================
//• Collection과 Collections의 차이
//→ 검색어: "Java Collection vs Collections", "인터페이스 vs 유틸리티 클래스"
//
//• 컬렉션의 정의와 기준
//→ 검색어: "Java 컬렉션 프레임워크", "Collection interface hierarchy"
//
//• get() 메서드의 정확한 동작
//→ 검색어: "Java List get method", "참조 vs 복사"
//
//• 객체의 일부 필드만 수정하는 방법
//→ 검색어: "Java 객체 필드 수정", "getter setter 사용법"

