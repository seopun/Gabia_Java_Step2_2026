//#ArrayList_toString #ArrayList.remove()
package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class Day15_03_ArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<String>();
		
		list.add("지건우");
		list.add("김태완");
		list.add("이연승");
		list.add("김자월");
		list.add("김청우");
		list.add("김민석");
		
		System.out.println("아이들팀 전체: " + list);
		System.out.println("--------------------------------");
		
		//반복자
		Iterator<String> it = list.iterator();
		
		while(it.hasNext()) {
			String v = it.next(); //unBoxing
			System.out.println(v);
		}
		
		
		
		
		
		
		
	}

}
//ArrayList가 객체니까 <> 안도 객체가 들어가야 함
//RUD랑 CRUD는 또 뭐지.
//ArrayList는 커다란 가방이라고 생각해라.
//픽스드 랭스가 없으니까 size만큼

//--- 보충 각주 ---
//
//[코드 핵심 개념 - ArrayList의 toString() 자동 호출]
//→ System.out.println("아이들팀 전체: " + list); 이 부분은
// ArrayList의 toString() 메서드를 자동 호출해서 [요소1, 요소2, ...] 형태로 출력합니다.
//→ 배열과 달리 ArrayList는 그냥 출력해도 내용이 보기 좋게 나옵니다.
//→ 현업에서는 디버깅 시 이렇게 리스트 전체를 빠르게 확인합니다.
//
//1. "ArrayList가 객체니까 <> 안도 객체가 들어가야 함"
//→ 판단: 맞는 설명
//→ 정확합니다. 제네릭은 참조형(객체)만 허용합니다.
//→ ArrayList<String>에서 String은 클래스(객체 타입)입니다.
//→ 기본형(int, double 등)은 직접 사용 불가하고 wrapper(Integer, Double)를 써야 합니다.
// 예: ArrayList<int> (불가능)
//     ArrayList<Integer> (가능)
//→ 현업에서는 이 규칙 때문에 오토박싱이 자주 발생합니다.
//
//2. "RUD랑 CRUD는 또 뭐지."
//→ 판단: 학습 질문
//→ CRUD는 데이터베이스와 애플리케이션에서 기본적인 4가지 작업을 의미하는 약어입니다:
// - C (Create): 생성 → list.add()
// - R (Read): 읽기 → list.get(), 조회
// - U (Update): 수정 → list.set()
// - D (Delete): 삭제 → list.remove()
//→ RUD는 CUD에서 C를 뺀 것으로, "읽기, 수정, 삭제"만 의미합니다.
// 하지만 일반적으로는 CRUD라는 용어를 더 많이 씁니다.
//→ 현업에서는 게시판, 회원관리 등 모든 시스템이 기본적으로 CRUD 기능을 제공합니다.
// 예: 회원 가입(C), 회원 조회(R), 정보 수정(U), 회원 탈퇴(D)
//
//3. "ArrayList는 커다란 가방이라고 생각해라."
//→ 판단: 맞는 비유
//→ 좋은 비유입니다. ArrayList는 물건(객체)을 담는 가방처럼:
// - 필요할 때마다 물건을 넣을 수 있고 (add)
// - 꺼낼 수 있고 (get)
// - 빼낼 수 있고 (remove)
// - 가방 크기가 자동으로 늘어납니다 (동적 크기)
//→ 배열은 "칸이 정해진 서랍", ArrayList는 "무한정 늘어나는 가방"으로 이해하면 됩니다.
//
//4. "픽스드 랭스가 없으니까 size만큼"
//→ 판단: 표현은 거칠지만 개념은 맞음
//→ Fixed Length(고정 길이)가 없다는 의미로 이해됩니다.
//→ ArrayList는 동적으로 크기가 변하므로 고정 길이 개념이 없습니다.
//→ 순회할 때 list.size()를 사용하면 실제 저장된 요소 개수만큼만 반복합니다.
// 예: for (int i = 0; i < list.size(); i++)
//→ 배열처럼 빈 공간(기본값 0, null)을 걱정할 필요가 없습니다.
//
//[코드 오타 주의]
//→ while 블록의 주석에 "unBoxing"이라고 적혀있지만, 정확하지 않습니다.
//→ String은 참조형이므로 박싱/언박싱 개념이 적용되지 않습니다.
//→ 언박싱은 wrapper → 기본형 변환만을 의미합니다 (Integer → int 등).
//→ 이 코드는 단순히 Iterator에서 String 객체를 가져오는 것입니다.

//키워드 추천 목록

//학습하신 내용을 바탕으로 다음 키워드들을 추가로 학습하시면 도움이 됩니다:
//#CRUD_Operations - Create, Read, Update, Delete의 의미와 활용
//#ArrayList_toString - 컬렉션의 toString() 메서드 동작
//#Dynamic_Array - 동적 배열의 내부 확장 메커니즘
//#Iterator_vs_Enhanced_For - 두 순회 방식의 차이
//#Generic_Type_Constraint - 제네릭이 참조형만 허용하는 이유
//#Database_CRUD - 데이터베이스와 CRUD 연결
