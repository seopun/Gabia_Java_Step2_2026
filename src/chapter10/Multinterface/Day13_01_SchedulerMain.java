//#toUpperCase #charAt #Schedulernull초기화 #다형성패턴 #Day13
package chapter10.Multinterface;

import java.util.Scanner;

public class Day13_01_SchedulerMain {

public static void main(String[] args) {

	Scanner scan = new Scanner(System.in);

	while (true) {
		System.out.println();
		System.out.println("R or r : 한명씩 차례로 할당");
		System.out.println("L or l : 쉬고 있거나 대기가 가장 적은 상담원에게 할당");
		System.out.println("P or p : 업무 skill 값이 높은 상담원에게 할당");
		System.out.println("S or s : 종료");

		// toUpperCase(): 대소문자 구분 없이
		// charAt(0): 첫 글자만 추출
		System.out.print("전화 상담 방식을 선택하세요 : ");
		char input = scan.next().toUpperCase().charAt(0);
		int ch = (int) input;

		// 다형성: Scheduler 타입으로 선언
		// null 초기화: 지역변수는 반드시 초기화 필요
		Day13_01_Scheduler scheduler = null;

		if (ch == 'R' || ch == 'r') {
			scheduler = new Day13_01_RoundRobin();
		} else if (ch == 'L' || ch == 'l') {
			scheduler = new Day13_01_LeastJob();
		} else if (ch == 'P' || ch == 'p') {
			scheduler = new Day13_01_PriorityAllocation();
		} else if (ch == 'S' || ch == 's') {
			System.out.println("프로그램을 종료합니다.");
			break;
		} else {
			System.out.println("지원하지 않는 서비스입니다.");
			continue;
		}

		// 다형성: 어떤 객체든 같은 메서드 호출
		scheduler.getNextCall();
		scheduler.sendCallToAgent();

	}//while

	scan.close();
}//main

}

/*
================ 3가지 구현 방식 비교 ================

[방법 1: 하드코딩]
char input = scan.next().toUpperCase().charAt(0);
int ch = (int) input;

if (ch == 82 || ch == 114) {  // 'R' or 'r'
    Day13_01_RoundRobin rr = new Day13_01_RoundRobin();
    rr.getNextCall();
    rr.sendCallToAgent();
} else if (ch == 76 || ch == 108) {  // 'L' or 'l'
    Day13_01_LeastJob lj = new Day13_01_LeastJob();
    lj.getNextCall();
    lj.sendCallToAgent();
} else if (ch == 80 || ch == 112) {  // 'P' or 'p'
    Day13_01_PriorityAllocation pa = new Day13_01_PriorityAllocation();
    pa.getNextCall();
    pa.sendCallToAgent();
} else if (ch == 83 || ch == 115) {  // 'S' or 's'
    System.out.println("프로그램을 종료합니다.");
    break;
} else {
    System.out.println("지원하지 않는 서비스입니다.");
}

장점: 작동함
단점: 코드 중복 많음 (18줄)


[방법 2: 아스키코드 + 다형성]
char input = scan.next().toUpperCase().charAt(0);
int ch = (int) input;

Day13_01_Scheduler scheduler = null;

if (ch == 82) {  // 'R'
    scheduler = new Day13_01_RoundRobin();
} else if (ch == 76) {  // 'L'
    scheduler = new Day13_01_LeastJob();
} else if (ch == 80) {  // 'P'
    scheduler = new Day13_01_PriorityAllocation();
} else if (ch == 83) {  // 'S'
    System.out.println("프로그램을 종료합니다.");
    break;
} else {
    System.out.println("지원하지 않는 서비스입니다.");
    continue;
}

scheduler.getNextCall();
scheduler.sendCallToAgent();

장점: 다형성 활용, 코드 중복 없음 (10줄)
단점: 아스키코드 숫자는 가독성 떨어짐


[방법 3: char + 다형성 (강사님 방식, 가장 권장)]
char ch = scan.next().toUpperCase().charAt(0);

Day13_01_Scheduler scheduler = null;

if (ch == 'R') {  // 'R' 직접 비교
    scheduler = new Day13_01_RoundRobin();
} else if (ch == 'L') {
    scheduler = new Day13_01_LeastJob();
} else if (ch == 'P') {
    scheduler = new Day13_01_PriorityAllocation();
} else if (ch == 'S') {
    System.out.println("프로그램을 종료합니다.");
    break;
} else {
    System.out.println("지원하지 않는 서비스입니다.");
    continue;
}

scheduler.getNextCall();
scheduler.sendCallToAgent();

장점: 가독성 최고, 다형성 활용, 코드 간결 (10줄)
단점: 없음 (이게 정답)


================ 아스키코드 참고 ================
'R' = 82    'r' = 114
'L' = 76    'l' = 108
'P' = 80    'p' = 112
'S' = 83    's' = 115

toUpperCase() 사용 시 소문자는 체크 불필요
*/
