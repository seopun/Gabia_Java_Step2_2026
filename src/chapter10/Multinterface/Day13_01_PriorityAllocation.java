//#우선순위배분 #스킬기반 #Day13
package chapter10.Multinterface;

// Priority: 고객 등급 높으면 → 실력 좋은 상담원 배정
public class Day13_01_PriorityAllocation implements Day13_01_Scheduler {

	@Override
	public void getNextCall() {
		System.out.println("고객 등급이 높은 순서대로 대기열에서 가져옵니다.");
	}

	@Override
	public void sendCallToAgent() {
		System.out.println("업무 Skill 값이 가장 높은 상담원에게 우선적으로 배분 합니다.");
	}

}
