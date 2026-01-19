//오전 수업 마지막
//#
package chapter18.stream;

import java.util.Arrays;

public class Day19_04_StreamOperationMain {

	public static void main(String[] args) {

		int arr[] = { 39, 58, 88, 56, 77, 99, 23 };

		System.out.println("기본형 스트림 통계 메서드");
		System.out.println("배열의 합: " + Arrays.stream(arr).sum());
		System.out.println("배열의 평균: " + Arrays.stream(arr).average());
		System.out.println("배열의 최대값: " + Arrays.stream(arr).max());
		System.out.println("배열의 최소값: " + Arrays.stream(arr).min());
		System.out.println("배열의 요소 개수: " + Arrays.stream(arr).count());

	}

}
//============================================
//코드 리뷰 및 분석 리포트
//파일: Day19_04_StreamOperationMain.java
//주제: 기본형 스트림의 통계 메서드
//작성일: 2026-01-15
//============================================
//
//[코드 핵심 개념 - IntStream 통계 메서드]
//→ int[] 배열을 IntStream으로 변환해서 sum, average, max, min, count 같은 통계 메서드를 바로 사용하는 예시입니다.
//→ 기본형 스트림(IntStream, LongStream, DoubleStream)은 일반 Stream과 달리 숫자 계산에 특화된 메서드를 제공합니다.
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• Arrays.stream(int[]) - int 배열을 IntStream으로 변환. 기본형 전용 스트림 생성
//└ 어원: stream = "흐름" → 배열을 데이터 흐름으로 변환
//• sum() - IntStream의 모든 요소를 더한 합계를 int로 반환
//└ 어원: sum = "합계" (라틴어 summa)
//• average() - IntStream의 평균값을 OptionalDouble로 반환. 빈 스트림일 경우 Optional.empty() 반환
//└ 어원: average = "평균" (중간값)
//• max() - IntStream의 최댓값을 OptionalInt로 반환. 빈 스트림일 경우 Optional.empty() 반환
//└ 어원: maximum의 약자
//• min() - IntStream의 최솟값을 OptionalInt로 반환. 빈 스트림일 경우 Optional.empty() 반환
//└ 어원: minimum의 약자
//• count() - IntStream의 요소 개수를 long으로 반환
//└ 어원: count = "세다"
//• IntStream - int 타입 전용 스트림. sum, average 같은 숫자 연산 메서드 제공
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//• average(), max(), min()은 Optional 타입을 반환합니다.
//빈 배열일 경우 값이 없을 수 있어서 Optional로 감싸져 있습니다.
//실제 값을 꺼낼 때는 .getAsDouble(), .getAsInt()를 써야 합니다.
//• sum()과 count()는 Optional이 아니라 바로 int/long을 반환합니다.
//빈 배열일 때 sum은 0, count는 0L을 반환합니다.
//• 기본형 스트림(IntStream, LongStream, DoubleStream)만 이런 통계 메서드를 지원합니다.
//일반 Stream<Integer>는 이 메서드들이 없습니다.
//└ 검색어: "java IntStream sum average", "java stream statistics methods", 
//          "java OptionalInt OptionalDouble 사용법"
