package chapter08;
// #다형성(Polymorphism) #객체배열 #상속 #UpCasting #매개변수다형성
// 배열과 상속을 이용해서 멘털을 부셔봐요.
import java.util.Scanner;

public class Day12_11_CalculatorMain_EX {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

        // [핵심 1] 다형성 배열 (Parent Array)
        // - "부모 클래스(Example01) 타입의 방 2개를 만들고, 각각 자식 객체(Plus, Minus)를 넣음."
        // - 부모 타입 변수에는 모든 자식 객체를 담을 수 있다! (자동 형변환/UpCasting)
		Day12_11_Example01[] calculators = { 
				new Day12_11_CalPlus(), // 0번 방: 더하기 기계 들어감
				new Day12_11_CalMinus() // 1번 방: 빼기 기계 들어감
				};
		
        /* 
         * [배열의 실제 동작 원리 풀이]
         * Day12_11_Example01 c1 = new Day12_11_CalPlus();  // 부모 = 자식 (가능)
         * Day12_11_Example01 c2 = new Day12_11_CalMinus(); // 부모 = 자식 (가능)
         * 
         * calculators[0] = c1;
         * calculators[1] = c2;
         * -> 이렇게 하나씩 변수 만들 필요 없이 배열로 한 번에 관리하는 것.
         */


		System.out.print("정수 A를 입력하세요: ");
		int a = s.nextInt();
		System.out.print("정수 B를 입력하세요: ");
		int b = s.nextInt();

		
		// 방법1: 향상된 for문 (가장 추천하는 방식)
		for (Day12_11_Example01 ca : calculators) {
			System.out.println(ca.getClass().getSimpleName() + ": " + ca.getResult(a, b));
		}
		System.out.println();

		// 방법2: 메서드 매개변수 활용
		int plus = calc(new Day12_11_CalPlus(), a, b);
		System.out.println("두 수의 합: " + plus);
		int minus = calc(new Day12_11_CalMinus(), a, b);
		System.out.println("두 수의 차: " + minus);
		System.out.println();

		// 방법3: 방법2를 좀 더 단축한 것
		System.out.println("두 수의 합: " + calc(new Day12_11_CalPlus(), a, b));
		System.out.println("두 수의 차: " + calc(new Day12_11_CalMinus(), a, b));

		
		
		// [디버깅 구간] 눈으로 확인하기
        System.out.println("\n============== [DEBUG START] ==============");
        
        // 1) 배열의 크기 확인
        System.out.println("배열의 길이(calculators.length): " + calculators.length);
        
        // 2) 배열 안에 진짜 뭐가 들어있나 찍어보기
        // 출력 결과 예시: chapter08.Day12_11_CalPlus@6d06d69c
        // 해석: [패키지.클래스명] @ [해시코드(참조ID)]
        System.out.println("calculators[0]의 내용물: " + calculators[0]);
        System.out.println("calculators[1]의 내용물: " + calculators[1]);
        
        // 3) 향상된 for문 없이 수동으로 꺼내보기
        // calculators[0]은 곧 CalPlus 객체의 주소이므로, 바로 .찍고 메서드 호출 가능
        System.out.println("-------------------------------------------");
        System.out.println("수동 호출 [0]: " + calculators[0].getResult(a, b)); 
        System.out.println("수동 호출 [1]: " + calculators[1].getResult(a, b));
        System.out.println("============== [DEBUG END] ================\n");
		
		s.close();
	}// main

    // [핵심 2] 매개변수의 다형성
    // - 이 메서드가 없었다면? calcPlus(CalPlus p), calcMinus(CalMinus m) 처럼 메서드를 2개 만들어야 함.
    // - 부모 타입(Example01)으로 받겠다고 선언하면, 모든 자식들이 다 들어올 수 있음.
	public static int calc(Day12_11_Example01 e, int a, int b) {
		// 들어온 놈이 Plus면 합을, Minus면 차를 알아서 계산함 (오버라이딩 덕분)
		return e.getResult(a, b);
	}

}

/*
 * [배열을 모르는 내가 기존에 쓴 답] 
 * Example calPlus = new CalPlus();
 * System.out.println("CalPlus: "+calPlus.getResult(a, b));
 * 
 * Example calMinus = new CalMinus();
 * System.out.println("CalMinus: "+calMinus.getResult(a, b));
 * 
 * 
    ca.getClass(): 야 ca, 너 겉옷 벗어봐. 누구야? -> "저 CalPlus입니다."
    .getSimpleName(): 이름 너무 기니까 패키지 떼고 이름만 대. -> "CalPlus"
    ca.getResult(a, b): 그래, 가지고 있는 getResult 버튼 눌러서 계산해. -> (덧셈 실행)
 */
