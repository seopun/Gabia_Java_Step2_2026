//#
package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class Day15_05_UserInfoMain {

	public static void main(String[] args) {
		// UserInfo 타입이 ArrayList -> arr
		ArrayList<Day15_05_UserInfo> arr = new ArrayList<Day15_05_UserInfo>();

		
		Day15_05_UserInfo u;

		while (true) {
			Scanner scan = new Scanner(System.in);
			u = new Day15_05_UserInfo();

			System.out.print("아이디 생성(exit입력시 종료): ");
			String id = scan.nextLine();
			
			if (id.equals("exit")||id.equals("EXIT")) {
				System.out.println("프로그램이 종료됩니다.");
				break;
			}
			System.out.print("패스워드 입력: ");
			int password = Integer.parseInt(scan.nextLine());

			u.setId(id);
			u.setPassword(password);

			// ArrayList에 추가
			arr.add(u);

			System.out.println(u.getId());
			System.out.println(u.getPassword());
			System.out.println("\n--------------------------");
			
			
		} // while

	}

}
//("exit").equals(info.getID())도 된다는 모양.
//것보다 이거 getter setter 써도 되는 거였음? 멍 때리다가 과제를 못 들어서
//생성자랑 toString으로 문제 풀어보려 하다가 때려쳤는데

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day15_05_UserInfo.java, Day15_05_UserInfoMain.java
//주제: ArrayList로 사용자 정보 관리 (Getter/Setter 활용)
//작성일: 2026년 1월 12일
//============================================
//
//[코드 핵심 개념 - VO(Value Object) 패턴과 컬렉션 활용]
//→ 사용자 정보를 담는 객체를 만들고, ArrayList에 저장하여 관리합니다.
//→ private 필드 + getter/setter를 통해 캡슐화를 구현합니다.
//
//1. "("exit").equals(info.getID())도 된다는 모양."
//→ 판단: (맞음)
//→ 설명: "exit".equals(id)와 id.equals("exit") 모두 동작하지만, 전자가 더 안전합니다.
// 이유는 null-safe 패턴 때문입니다:
// • id.equals("exit"): id가 null이면 NullPointerException 발생
// • "exit".equals(id): id가 null이어도 false를 반환하며 예외 없음
// 리터럴(고정 문자열)을 앞에 두면 null 체크 없이도 안전하게 비교할 수 있습니다.
//→ 실무 활용: 사용자 입력값 비교 시 항상 리터럴을 앞에 두는 것이 관례입니다.
// 특히 웹 애플리케이션에서 요청 파라미터 검증 시 필수적으로 사용됩니다.
//→ 실무 오류 사례: 
// ```java
// String input = request.getParameter("action"); // null 가능
// if (input.equals("delete")) { // NullPointerException!
// ```
// 위 코드는 사용자가 action 파라미터를 전송하지 않으면 즉시 500 에러가 발생합니다.
//→ 관련 코드: if (id.equals("exit")||id.equals("EXIT"))
//
//2. "것보다 이거 getter setter 써도 되는 거였음? 멍 때리다가 과제를 못 들어서"
//→ 판단: (맞음, 그리고 권장됨)
//→ 설명: getter/setter는 당연히 사용 가능하며, 오히려 실무에서 권장되는 방식입니다.
// 주요 이유:
// 1) 캡슐화: private 필드로 외부 직접 접근을 막고, 메서드를 통해서만 접근하도록 함
// 2) 유효성 검사: setter에서 잘못된 값 입력을 방지할 수 있음
//    예) setPassword()에서 음수 입력 시 예외 발생
// 3) 유연성: 나중에 내부 구현을 변경해도 외부 코드는 수정할 필요 없음
//    예) password를 int에서 String으로 변경해도 getter/setter만 수정하면 됨
// 4) 디버깅: setter에 중단점을 걸어 언제 값이 변경되는지 추적 가능
//→ 생성자 vs getter/setter:
// • 생성자: 객체 생성 시 초기값 설정
// • getter/setter: 생성 후 값을 읽거나 수정
// 둘은 목적이 다르며, 함께 사용하는 것이 일반적입니다.
//→ 관련 코드: u.setId(id); u.setPassword(password);
//
//3. "생성자랑 toString으로 문제 풀어보려 하다가 때려쳤는데"
//→ 판단: (학습 과정의 시행착오)
//→ 설명: 생성자와 toString도 가능하지만, 이 문제는 getter/setter 방식이 더 적합합니다.
// 생성자 방식:
// ```java
// Day15_05_UserInfo u = new Day15_05_UserInfo(id, password);
// arr.add(u);
// ```
// 이 방식도 동작하며, 실무에서도 자주 사용됩니다.
// toString은 출력 시 유용하지만, 값 설정과는 무관합니다.
//→ 차이점:
// • 생성자 방식: 객체 생성 시 모든 값을 한 번에 설정 (불변 객체 지향)
// • setter 방식: 객체 생성 후 선택적으로 값 설정 (가변 객체 지향)
// 과제에서 어떤 방식을 요구했는지에 따라 달라집니다.
//→ 관련 코드: Day15_05_UserInfo(String id, int password) 생성자
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• getter - private 필드의 값을 반환하는 메서드
//└ get + 필드명(첫 글자 대문자)로 명명
//• setter - private 필드의 값을 변경하는 메서드
//└ set + 필드명(첫 글자 대문자)로 명명
//• String.equals(Object) - 문자열 내용 비교 (== 는 참조 비교)
//• null-safe 패턴 - 리터럴.equals(변수) 형태로 NullPointerException 방지
//• Integer.parseInt(String) - 문자열을 정수로 변환
//• Scanner.nextLine() - 사용자 입력을 한 줄 단위로 읽음
//• ArrayList.add(E element) - 리스트 끝에 요소 추가
//• VO(Value Object) - 데이터를 담는 용도의 객체
//└ 주로 private 필드 + getter/setter + 생성자로 구성
//
//============================================
//코드 개선 제안
//============================================
//1. Scanner를 while 밖으로 이동
// 현재: 반복할 때마다 새 Scanner 생성 (메모리 낭비)
// 개선: Scanner scan = new Scanner(System.in);을 while 앞으로 이동
//
//2. password 타입 변경 고려
// 현재: int password (보안상 취약, 범위 제한적)
// 개선: String password (해시화 가능, 특수문자 사용 가능)
//
//3. 입력값 유효성 검사 추가
// 예) password가 음수인 경우 재입력 요청
// 예) id가 빈 문자열인 경우 재입력 요청
//
//4. ArrayList 출력 개선
// 현재: 각 필드를 개별적으로 출력
// 개선: UserInfo 클래스에 toString() 추가하여 System.out.println(u); 로 간결하게 출력
//
//5. exit 대소문자 처리 개선
// 현재: equals("exit")||equals("EXIT")
// 개선: equalsIgnoreCase("exit")
//
//============================================
//생성자 vs Getter/Setter 선택 기준
//============================================
//• 생성자 사용: 객체 생성 시 필수 값이 명확하고, 이후 변경하지 않을 때
//예) new UserInfo(id, password); → 불변 객체 지향
//
//• Getter/Setter 사용: 객체 생성 후 값을 점진적으로 설정하거나, 변경이 필요할 때
//예) UserInfo u = new UserInfo(); u.setId(id); → 가변 객체 지향
//
//• 실무: 두 방식을 혼용 (생성자로 필수값 설정 + setter로 선택값 설정)
//예) new UserInfo(id, password); u.setEmail(email);
//
//============================================
//막혔던 부분
//============================================
//• 생성자와 toString으로 문제를 풀려다가 막힘
//→ 검색어: "자바 생성자 vs setter 차이", "getter setter 사용 이유", "Java VO 패턴"
//
//• getter/setter를 사용해도 되는지 확신이 없었음
//→ 검색어: "Java 캡슐화", "private 필드 getter setter", "자바 객체지향 설계"
