//2026.01.12. 첫 class
//#ArrayList #LinkedList #nanoTime
package chapter14.linkedList;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Day16_01_LinkedList {

	public static void main(String[] args) {

		ArrayList<String> list1 = new ArrayList<String>();
		List<String> list2 = new LinkedList<String>();
		
		long startTime1;
		long endTime1;
		
		//ArrayList의 작업
		startTime1 = System.nanoTime();
		
		for(int i = 0; i<10000; i++) {
			list1.add(0, String.valueOf(i)); //ArrayList
			//System.out.println(i);
		}
		
		endTime1 = System.nanoTime();
		
		System.out.println("ArrayList 작업시간: " + (endTime1-startTime1)+"ns");
		
		long startTime2;
		long endTime2;
		
		//ArrayList의 작업
		startTime2 = System.nanoTime();
		
		for(int i = 0; i<10000; i++) {
			list2.add(0, String.valueOf(i)); //ArrayList
			//System.out.println(i);
		}
		
		endTime2 = System.nanoTime();
		
		System.out.println("LinkedList 작업시간: " + (endTime2-startTime2)+"ns");
		
	}

}
//nanoTime은 뭐지

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day16_01_LinkedList.java
//주제: ArrayList vs LinkedList 성능 비교 (첫 번째 인덱스 삽입)
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - 컬렉션 성능 측정 및 시간복잡도]
//→ ArrayList와 LinkedList의 add(0, element) 연산 성능을 나노초 단위로 측정하여 비교합니다.
//→ ArrayList는 첫 번째 위치 삽입 시 O(n), LinkedList는 O(1) 시간복잡도를 가집니다.
//
//1. "nanoTime은 뭐지"
//→ 판단: (질문/학습 필요)
//→ 설명: System.nanoTime()은 JVM이 임의로 정한 고정 기준점으로부터 경과한 시간을 나노초(10억분의 1초) 단위로 반환하는 메서드입니다.
// 현재 시스템 시간(벽시계 시간)과는 무관하며, 오직 코드 실행 시간 측정 용도로만 사용합니다.
// 두 시점의 nanoTime() 값 차이를 구하면 그 사이에 실행된 코드의 정확한 소요 시간을 측정할 수 있습니다.
// 밀리초 단위인 System.currentTimeMillis()보다 1000배 더 정밀합니다.
//→ 주의사항: 
// - 다른 JVM(서버) 간 시간 비교에는 사용하면 안 됩니다. 각 JVM마다 기준점이 다르기 때문입니다.
// - 날짜나 현재 시각을 알아내는 용도로는 사용하면 안 됩니다.
//→ 실무 활용: 성능 튜닝 시 병목 구간을 찾거나, 알고리즘 최적화 전후 비교, API 응답 시간 측정 등에 사용됩니다.
//→ 관련 코드: startTime1 = System.nanoTime(); / endTime1 = System.nanoTime();
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• System.nanoTime() - JVM 기준점으로부터 경과 시간을 나노초로 반환
//└ nano: 그리스어 '난쟁이(nanos)'에서 유래, 10억분의 1을 의미하는 SI 접두사
//• String.valueOf(int) - 기본 타입을 String으로 변환
//• List.add(int index, E element) - 지정된 인덱스에 요소 삽입
//• ArrayList.add(0, element) - 첫 위치 삽입 시 기존 요소들을 모두 한 칸씩 이동시켜야 함 (O(n))
//• LinkedList.add(0, element) - 첫 노드의 포인터만 변경하면 되므로 빠름 (O(1))
//• O(1) - Big-O 표기법으로, 입력 크기와 무관하게 항상 일정한 시간이 걸림을 의미
//• O(n) - 입력 크기 n에 비례해서 시간이 증가함을 의미
//
//============================================
//보충 개념
//============================================
//• 코드에서 ArrayList와 LinkedList를 비교하는 이유
//→ ArrayList는 내부적으로 배열을 사용하므로, 첫 번째 위치에 삽입하면
//   기존 10,000개 요소를 모두 한 칸씩 뒤로 이동시켜야 합니다.
//   이는 10,000번 반복할 때마다 발생하므로 전체 약 5천만 번의 이동 연산이 발생합니다.
//→ LinkedList는 이중 연결 리스트 구조로, 첫 노드에 대한 참조만 변경하면 되므로
//   10,000번의 삽입이 각각 O(1)로 처리됩니다.
//→ 실제 실행 결과는 LinkedList가 수십~수백 배 빠를 것으로 예상됩니다.
//
//• 시간 측정 패턴
//long start = System.nanoTime();
//// 측정할 코드
//long end = System.nanoTime();
//long elapsed = end - start; // 경과 시간(나노초)
//
//============================================
//막혔던 부분
//============================================
//• System.nanoTime()이 무엇인지 모르는 상태
//→ 검색어: "Java System.nanoTime 사용법", "자바 코드 실행시간 측정", "nanoTime vs currentTimeMillis 차이"


