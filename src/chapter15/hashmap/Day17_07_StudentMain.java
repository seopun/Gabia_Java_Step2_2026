//#
package chapter15.hashmap;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Day17_07_StudentMain {

	public static void main(String[] args) {

		// 학생정보, 점수
		Map<Day17_07_Student, Integer> map = new HashMap<Day17_07_Student, Integer>();

		// 중복X
		map.put(new Day17_07_Student(1, "이수정"), 95); //key new Student(input, name)
		map.put(new Day17_07_Student(1, "이수정"), 95);

		map.put(new Day17_07_Student(2, "김우진"), 85);
		map.put(new Day17_07_Student(3, "박진영"), 98);

		System.out.println("총 인원: " + map.size());

		// 순환구조
		Set<Day17_07_Student> keySet = map.keySet();
		Iterator<Day17_07_Student> keyIterator = keySet.iterator();

		while (keyIterator.hasNext()) {
			Day17_07_Student key = keyIterator.next();
			Integer value = map.get(key);
			System.out.println(key + ": " + value);
		} // while
		
		
		System.out.println();

		Scanner scan = new Scanner(System.in);
		Day17_07_Student std;
		int input;
		String name;

		while (true) {
			System.out.print("학생 번호를 입력하세요: ");
			input = scan.nextInt();
			System.out.print("학생 이름을 입력하세요: ");
			name = scan.next();
			std = new Day17_07_Student(input, name);

			if (map.containsKey(std)) {
				System.out.println(name + "학생의 점수는: " + map.get(std));
				break;
			} else {
				System.out.println("해당 학생의 데이터가 존재하지 않습니다.");
			}

		}//while
		
		
		
		
	}//main

}
// map은 컬렉션이므로 size가 있음.
// hashCode()랑 equals()가 없으면 중복을 인지 못함. 힙메모리 주소를 근거로 비교하므로
// hashCode()랑 equals()는 커스터마이징 객체가 있으면 반드시 사용.