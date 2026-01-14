//#compareTo
package chapter14.treeset;

public class Day17_03_Student implements Comparable<Day17_03_Student> {

	// 멤버변수
	private String name;
	private int score;

	// 생성자
	public Day17_03_Student(String name, int score) {
		super();
		this.name = name;
		this.score = score;
	}

	// 메서드
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", score=" + score + "]";
	}

	@Override
	public int compareTo(Day17_03_Student other) {
		// return Integer.compare(this.score, other.score); //오름차순
		return Integer.compare(this.score, other.score) * -1; // 내림차순
		
		// 이름으로 비교하려면
	    // return this.name.compareTo(other.name);

	}

}
// int compareTo라서 score 비교인가? 뭔가 점점 수업이 빨라지는 느낌인데.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_03_Student.java
//주제: Comparable 인터페이스 구현을 통한 정렬 기준 정의
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - Comparable 구현과 compareTo()]
//→ Student 클래스가 Comparable을 구현하여 점수 기준 정렬이 가능하도록 설계했습니다.
//→ compareTo() 메서드에서 Integer.compare()를 활용해 안전한 비교를 수행했습니다.
//
//1. "int compareTo라서 score 비교인가? 뭔가 점점 수업이 빨라지는 느낌인데."
//→ 판단: (거칠지만 맞음)
//→ 설명: compareTo의 반환 타입이 int라서 score를 비교하는 것이 아닙니다.
//       
//       [정확한 이해]
//       - compareTo()의 반환 타입은 항상 int입니다. (규칙)
//       - 무엇을 비교할지는 개발자가 메서드 내부에서 결정합니다.
//       - 현재 코드는 score를 비교하도록 구현했지만, name을 비교하도록 바꿀 수도 있습니다.
//       
//       [compareTo 반환값 규칙]
//       - 음수: 현재 객체(this)가 작다 → 앞에 위치
//       - 0: 같다 → 순서 유지
//       - 양수: 현재 객체(this)가 크다 → 뒤에 위치
//       
//       실무에서는 점수, 이름, 날짜 등 어떤 필드든 비교 기준으로 사용할 수 있습니다.
//→ 관련 코드: public int compareTo(Day17_03_Student other)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• implements Comparable<T> - 클래스에 자연 순서를 부여
//└ compareTo() 구현 필수
//• Integer.compare(int x, int y) - 안전한 정수 비교 메서드
//└ x < y: 음수, x == y: 0, x > y: 양수 반환
//• getter/setter - private 필드에 접근하는 메서드 (캡슐화)
//• super() - 부모 클래스 생성자 호출 (Object 클래스)
//└ 생략 가능, 컴파일러가 자동 추가
//============================================
//보충 개념
//============================================
//• Integer.compare() vs 직접 빼기
//- this.score - other.score: 오버플로우 위험 (비추천)
//- Integer.compare(this.score, other.score): 안전 (추천)
//
//• compareTo에서 여러 필드 비교
//점수 같으면 이름순:
//int result = Integer.compare(this.score, other.score);
//if (result == 0) return this.name.compareTo(other.name);
//return result;

