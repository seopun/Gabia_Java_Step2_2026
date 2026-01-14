//#new Person() 매번 해야 하는 이유 #ArrayList.add() 순서 #ArrayList.get(i) 사용법 #객체 생성 타이밍
package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Day15_04_PersonManage {

	public void personMgr() {

		int select;
		Day15_04_Person p; // 이건 왜 필요한 거지

		// Person객체들만 저장할 ArrayList생성(personarr)
		ArrayList<Day15_04_Person> personarr = new ArrayList<Day15_04_Person>();

		while (true) {
			System.out.print("(1)회원가입, (2)정보삭제, (3)정보검색, (4)종료:");

			Scanner scan = new Scanner(System.in);
			select = Integer.parseInt(scan.nextLine());

			switch (select) {
			case 1: {
				// personarr객체에 Person 클래스 객체 생성
				p = new Day15_04_Person(); // case 1을 선택할 때마다 객체를 1개씩 늘려야 하므로 여기서 new를 통해 객체 생성

				System.out.println("---정보를 추가합니다---");
				System.out.print("이름: ");
				String name = scan.nextLine();
				System.out.print("나이: ");
				int age = Integer.parseInt(scan.nextLine());
				System.out.print("전화번호: ");
				String tel = scan.nextLine();

				p.setName(name);
				p.setAge(age);
				p.setTel(tel);

				// ArrayList에 추가
				personarr.add(p); // 생성된 객체를 list에 넣어야 하므로 add는 가장 마지막에 넣음.

				System.out.println("회원가입완료");
				break;
			}
			case 2: {
				System.out.println("---정보를 삭제합니다--");
				System.out.print("탈퇴회원 이름: ");
				String name = scan.nextLine();
				for (int i = 0; i < personarr.size(); i++) {
					if (personarr.get(i).getName().equals(name)) {
						personarr.remove(i);
						System.out.println(name + "님의 정보가 삭제되었습니다.");
						break;
						
					} else {
						if (i + 1 == personarr.size()) {
							System.out.println(name + "님의 정보는 데이터베이스에 존재하지 않습니다.");
						} // 구조가 특이하네. else 속에 있는 if임.

					}

				} // for
				break;
			}
			case 3: {
				System.out.println("---정보를 출력합니다--");
				System.out.println("등록인원은 " + personarr.size() + "명");

				Iterator<Day15_04_Person> it = personarr.iterator(); // 젠장 <>에 클래스 넣으면 되는 건데.
				
				while (it.hasNext()) {
					p = it.next(); // 언박싱 (Integer -> it)
					System.out.print("이름: " + p.getName());
					System.out.print("나이: " + p.getAge());
					System.out.print("전화번호: " + p.getTel());
					System.out.print("----------------------");
				} // while

				break;
			}
			default:
				System.out.println("프로그램 종료");
				return;
			}// switch
		} // while
	}// PersonMgr
}// class

//--- 보충 각주 (Day15_04_PersonManage.java) ---
//
//[코드 핵심 개념 - get(i)와 메서드 체이닝]
//→ personarr.get(i).getName() 이 부분을 혼자 떠올리지 못하셨다고 하셨죠.
//→ 단계별로 풀어보면:
// 1) personarr.get(i) → ArrayList의 i번째 Person 객체를 반환
// 2) .getName() → 그 Person 객체의 getName() 메서드 호출
// 3) 결과: 그 사람의 이름(String)
//→ 쉽게: "리스트에서 i번째 사람 꺼내서, 그 사람의 이름 가져와"
//→ get(i)는 배열의 arr[i]와 같은 역할. 차이점:
// 배열: arr[0], ArrayList: list.get(0)
//
//1. "Day15_04_Person p; // 이건 왜 필요한 거지"
//→ 판단: 학습 질문
//→ p는 "임시 저장 공간" 역할입니다.
//→ case 1에서 new Person()으로 객체를 만드는 이유:
// - 회원가입 할 때마다 **새로운 사람**을 만들어야 하니까요.
// - 만약 while 밖에서 p = new Person()을 한 번만 하면,
//   두 번째 회원가입 시 첫 번째 사람 정보를 덮어씁니다 (같은 객체니까).
//→ 비유: p는 "손", ArrayList는 "상자". 물건(Person)을 만들어서 손에 들고, 상자에 넣는 과정.
//
//2. "personarr.add(p);가 하는 역할이 뭔지 몰라서 처음에 내가 짠 코드에서는 personarr.add(p);가 제일 위에 있었음"
//→ 판단: 정직한 고백이자 중요한 학습 포인트
//→ add()의 역할: ArrayList에 객체를 "넣는" 메서드입니다.
//→ 순서가 중요한 이유:
// 1) p = new Person(); // 빈 그릇 만들기
// 2) 값 입력받고 setter로 채우기 // 그릇에 내용물 담기
// 3) personarr.add(p); // 가방(ArrayList)에 그릇 넣기
//→ 만약 add(p)를 맨 위에 두면: 빈 그릇을 먼저 가방에 넣고, 그 다음에 값을 채웁니다.
// 이것도 참조 때문에 작동은 하지만, 논리적으로 어색합니다.
//→ **핵심**: 객체를 완성한 후에 리스트에 넣는 게 자연스러운 순서입니다.
//
//3. "그리고 객체 생성을 해야 할 필요를 못 느꼈고"
//→ 판단: 정직한 고백
//→ 이게 초보자가 가장 헷갈리는 부분입니다.
//→ "왜 매번 new Person()을 해야 하나?" 이게 안 와닿는 게 자연스럽습니다.
//→ 이유: ArrayList는 **객체의 참조(주소)**를 저장합니다.
// - 만약 p = new Person()을 한 번만 하면, 모든 add(p)가 **같은 주소**를 가리킵니다.
// - 결과: 리스트에 3명을 넣어도, 셋 다 마지막 사람 정보를 가집니다.
//→ 비유: 메모지에 주소를 쓴다고 생각하세요.
// 같은 주소(p)를 여러 번 적으면, 그 집에 사는 사람이 바뀌면 모든 메모가 바뀝니다.
// 다른 집(new Person())을 만들어야 각자 다른 사람을 가리킵니다.
//
//4. "나머지는 내가 친 거 맞지만, 팀장이 안 알려줬으면 몰랐을 듯."
//→ 판단: 솔직한 자기 평가
//→ Scanner, nextLine, setter 사용은 혼자 하셨고,
// 객체 생성 타이밍과 add() 순서는 강사님께 배운 거군요.
//→ 이게 정상입니다. 첫 ArrayList + 객체 관리 문제는 혼자 100% 풀기 어렵습니다.
//→ **중요**: 이제 "객체를 먼저 만들고 채운 뒤 add"라는 패턴을 배웠으니,
// 다음 문제에서 이 순서를 기억하고 적용해보세요. 그게 진짜 학습입니다.
//
//5. "personarr.get(i).getName() 를 혼자서 못 떠올렸음. get(i)가 뭔지 잘 모르겠음."
//→ 판단: 정직한 고백
//→ case 2, 3은 답을 보고 작성하신 거고, get(i) 개념이 낯선 건 당연합니다.
//→ 지금은 "get(i)는 i번째 요소를 꺼낸다"만 알아두고,
// 다음 문제에서 "리스트의 특정 요소에 접근해야 할 때" get()을 떠올려보세요.
//
//6. "젠장 <>에 클래스 넣으면 되는 건데."
//→ 판단: 답 본 후의 후회
//→ Iterator<Day15_04_Person>의 <>에 클래스 타입을 넣는다는 걸 답 보고 알았군요.
//→ 이런 "아차!" 순간이 중요합니다. 다음엔 <>를 보면 "여기 타입 넣는 거지" 떠올릴 겁니다.
//
//[현실적 평가]
//→ case 1: 80% 혼자 작성, 객체 생성 타이밍과 add() 순서는 배움
//→ case 2, 3: 답 보고 작성, get(i)와 Iterator 사용법 학습
//→ **이 정도면 충분합니다.** 처음 배우는 개념을 100% 혼자 풀 순 없습니다.
//→ 다음 스텝: 비슷한 문제(학생 관리, 책 관리 등)를 답 안 보고 처음부터 다시 작성해보세요.
// 그때 이번에 배운 패턴들을 적용할 수 있다면, 진짜 내 것이 된 겁니다.

