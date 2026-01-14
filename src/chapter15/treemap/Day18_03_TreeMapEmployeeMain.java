//#Map
package chapter15.treemap;

import java.util.Map;
import java.util.TreeMap;

public class Day18_03_TreeMapEmployeeMain {

	public static void main(String[] args) {

		// TreeMap 객체(employeeMap) 사원번호를 입력하면 사원의 이름과 나이가 출력
		// id = key, value = Employee

		TreeMap<Integer, Day18_03_Employee> employeeMap = new TreeMap<Integer, Day18_03_Employee>();

		// 직원의 id를 키로, employeeMap에 Employee 객체 4명 추가

		Day18_03_Employee member1 = new Day18_03_Employee("Alice", 30);
		employeeMap.put(102, member1);
		employeeMap.put(101, new Day18_03_Employee("Bob", 25));
		employeeMap.put(104, new Day18_03_Employee("Charlie", 35));
		employeeMap.put(103, new Day18_03_Employee("David", 28));
		
		System.out.println("==직원 정보 출력(번호순 정렬)==");
		for (Map.Entry<Integer, Day18_03_Employee> entry : employeeMap.entrySet()) {
			System.out.println("ID: "+entry.getKey() + "|NAME: " + entry.getValue());
		}

		Integer employeeId = 103;
		System.out.println("\n" + employeeId + "번 사원의 정보| " + employeeMap.get(employeeId));

	}

}

//============================================
//코드 리뷰 및 분석 리포트
//파일: Day18_03_TreeMapEmployeeMain.java
//주제: TreeMap에 사용자 정의 객체(Employee) 저장 및 조회
//작성일: 2026년 1월 14일
//============================================
//
//[코드 핵심 개념 - 사용자 정의 타입을 값으로 사용하는 TreeMap]
//→ TreeMap의 value로 직접 만든 Employee 객체를 넣고, 키(사번) 기준으로 정렬·조회하는 예제입니다.
//→ toString()이 오버라이딩된 Employee를 value로 사용해, 출력 시 사람이 읽기 좋은 형식으로 보이게 합니다.
//
//1. "TreeMap 객체(employeeMap) 사원번호를 입력하면 사원의 이름과 나이가 출력"
//→ 판단: (맞음)
//→ 설명: TreeMap<Integer, Day18_03_Employee> 구조에서 Integer는 사번(id),
//Day18_03_Employee는 사원의 이름·나이를 담은 객체입니다.
//employeeMap.get(사번)으로 Employee 객체를 얻고, Employee의 toString()이 오버라이딩되어 있으므로
//System.out.println 시 "이름: 나이" 형태로 출력됩니다.
//→ 관련 코드: TreeMap<Integer, Day18_03_Employee> employeeMap ...
//
//2. "id = key, value = Employee"
//→ 판단: (맞음)
//→ 설명: Map에서 key는 조회·식별 용도, value는 실제 데이터입니다.
//이 코드에서는 사번(id)을 key로 사용하므로, 중복 없이 특정 직원을 빠르게 찾을 수 있습니다.
//실무에서도 사번, 회원번호, 주문번호처럼 유일한 식별자를 Map의 키로 두고,
//값에 도메인 객체(여기서는 Employee)를 넣는 패턴이 매우 일반적입니다.
//→ 관련 코드: TreeMap<Integer, Day18_03_Employee> ...
//
//3. "직원의 id를 키로, employeeMap에 Employee 객체 4명 추가"
//→ 판단: (맞음)
//→ 설명: member1처럼 변수에 담아서 put() 하거나, new Day18_03_Employee(...)를
//직접 넣어서 put() 하는 두 방식을 모두 사용하셨는데, 둘 다 완전히 올바른 사용법입니다.
//키(102, 101, 104, 103)를 넣는 순서와 상관없이, TreeMap이기 때문에 출력 시에는 사번 기준 오름차순으로 정렬됩니다.
//→ 관련 코드: employeeMap.put(...)
//
//4. for (Map.Entry<Integer, Day18_03_Employee> entry : employeeMap.entrySet()) { ... }
//→ 판단: (맞음)
//→ 설명: entrySet()을 이용해 Map 전체를 순회하는 전형적인 패턴입니다.
//entry.getKey()로 사번, entry.getValue()로 Employee 객체를 가져옵니다.
//Employee의 toString()이 정의되어 있으므로, "ID: 101|NAME: Alice: 30" 같은 형태로 자연스럽게 출력됩니다.
//실무에서도 Map 순회 시 keySet()보다 entrySet()을 선호하는 경우가 많습니다(키·값을 한 번에 얻기 때문).
//→ 관련 코드: for (Map.Entry<Integer, Day18_03_Employee> entry : employeeMap.entrySet())
//
//5. Integer employeeId = 103; / employeeMap.get(employeeId)
//→ 판단: (맞음)
//→ 설명: 키 타입이 Integer이므로, 103을 박싱한 Integer employeeId로 선언한 뒤 get()에 전달하는 것은 자연스러운 코드입니다.
//존재하는 키면 해당 Employee 객체를 반환하고, 존재하지 않으면 null을 반환합니다.
//나중에 방어 코드를 추가한다면, get() 결과가 null인지 체크하거나 getOrDefault를 사용하는 식으로 확장할 수 있습니다.
//→ 관련 코드: employeeMap.get(employeeId)
//
//============================================
//주요 메서드 / 개념 정리
//============================================
//- TreeMap<K, V> - 키 기준 정렬을 보장하는 Map 구현체
//- put(key, value) - 키-값 쌍을 저장, 동일 키가 이미 있으면 값을 덮어씀
//- entrySet() - Map에 저장된 모든 키-값 쌍을 Set<Map.Entry<K, V>>로 반환
//- Map.Entry<K, V> - 키와 값을 하나로 묶어 표현하는 타입
//- get(key) - 키에 해당하는 값을 반환, 없으면 null
//- toString() (Employee에서 재정의) - Employee를 "이름: 나이" 형식 문자열로 반환
//
//============================================
//보충 개념 (주석 없음 구간)
//============================================
//- value로 객체를 쓰는 이유
//- 단순 타입(int, String)보다 훨씬 많은 정보를 담을 수 있고,
//같은 키 체계(사번)를 유지하면서 여러 속성(이름, 나이, 부서 등)을 함께 관리할 수 있습니다.
//- 출력 형식 커스터마이징
//- Employee의 toString()을 수정하면, Map 전체 출력 형식도 같이 바뀝니다.
//- 예를 들어 "Employee{name='Alice', age=30}" 같은 형식으로 바꾸면 로그 분석 시 더 명확해집니다.
