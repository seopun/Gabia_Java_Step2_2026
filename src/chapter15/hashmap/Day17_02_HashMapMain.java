//#
package chapter15.hashmap;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Day17_02_HashMapMain {

	public static void main(String[] args) {

		Map<String, String> map = new HashMap<String, String>();

		// id:key | 비번:value
		map.put("Spring", "123"); // Spring = 123
		map.put("Summer", "1234");
		map.put("Fall", "12345");
		map.put("Winter", "123456");

		Scanner scan = new Scanner(System.in);

		while (true) {
			System.out.println("아이디와 비밀번호를 입력하세요!");
			System.out.print("아이디 : ");
			String id = scan.next();

			// 입력한 아이디 존재 여부
			if (map.containsKey(id)) {
				// 비번 받기
				System.out.print("비밀번호 : ");
				String pw = scan.next();

				// 비번 일치 여부
				if (map.get(id).equals(pw)) {
					System.out.println("로그인 성공!");
					break;
				} else {
					System.out.println("비밀번호가 일치하지 않습니다.");
					continue;
				} // in if

			} else {
				System.out.println("입력하신 아이디는 존재하지 않습니다.");
			} // out if
		} // while

	}
}
// map.get(id)로 아이디를 끌고 오고 pw와 맞는지 비교. 근데 왜 equals임? key가 자동으로 value가 되나.
// get으로 끌고 오면 Entry가 줄어드는 거 아닌가. 상관없나.

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day17_02_HashMapMain.java
//주제: HashMap을 활용한 로그인 검증 시스템
//작성일: 2026년 1월 13일
//============================================
//
//[코드 핵심 개념 - HashMap의 containsKey, get, equals 조합]
//→ HashMap에 id/password를 저장하고, 사용자 입력과 비교하여 로그인 검증을 구현했습니다.
//→ containsKey()로 id 존재 확인, get(id)로 value 조회, equals()로 비밀번호 일치 확인하는 전형적인 패턴입니다.
//
//1. "map.get(id)로 아이디를 끌고 오고 pw와 맞는지 비교. 근데 왜 equals임? key가 자동으로 value가 되나."
//→ 판단: (거칠지만 맞음)
//→ 설명: get(id)는 "id라는 key에 해당하는 value를 반환"합니다.
//       
//       [동작 원리]
//       - map.put("Spring", "123"): "Spring"이라는 key에 "123"이라는 value 저장.
//       - map.get("Spring"): "123"이라는 String 반환.
//       - map.get(id).equals(pw): 반환된 String("123")과 입력받은 pw를 문자열 비교.
//       
//       [왜 equals를 쓰나]
//       - get(id)는 String 객체를 반환합니다.
//       - String 비교는 == 이 아닌 equals()를 사용해야 내용 비교가 가능합니다.
//       - == 은 주소 비교이므로 "123" == "123" 이 false가 될 수 있습니다.
//       
//       "key가 자동으로 value가 되나"는 틀린 표현입니다.
//       정확히는 "get(key)가 그 key에 연결된 value를 가져온다"입니다.
//→ 관련 코드: map.get(id).equals(pw)
//
//2. "get으로 끌고 오면 Entry가 줄어드는 거 아닌가. 상관없나."
//→ 판단: (틀림/오해)
//→ 설명: get()은 조회만 할 뿐 Entry를 삭제하지 않습니다.
//       
//       [Map 메서드 역할]
//       - get(key): 읽기 전용. Map 내용 변경 없음.
//       - remove(key): 삭제. Entry 개수가 줄어듦.
//       - put(key, value): 추가/수정. Entry 개수 증가 또는 유지.
//       
//       현재 코드는 get()만 사용하므로 로그인을 100번 시도해도 Entry 개수는 그대로 4개입니다.
//       Queue의 poll()은 꺼내면서 삭제하지만, Map의 get()은 그렇지 않습니다.
//→ 관련 코드: map.get(id)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//• containsKey(Object key) - key 존재 여부 확인 (boolean)
//└ 로그인 시스템에서 id 유효성 검증에 사용
//• get(Object key) - key에 해당하는 value 반환 (없으면 null)
//└ 읽기 전용, Entry 삭제 안 함
//• equals(Object obj) - 문자열 내용 비교 (String 메서드)
//└ == 는 주소 비교이므로 문자열 비교 시 equals 필수
//============================================
//보충 개념
//============================================
//• 로그인 검증 흐름
//1. containsKey(id)로 id 존재 확인
//2. get(id)로 저장된 비밀번호 조회
//3. equals()로 입력 비밀번호와 비교
//4. 일치하면 로그인 성공, break
//
//• get()과 remove() 차이
//- get: 읽기만, Entry 유지
//- remove: 삭제, Entry 감소
