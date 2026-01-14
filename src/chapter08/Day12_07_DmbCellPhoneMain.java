package chapter08;

public class Day12_07_DmbCellPhoneMain {

	public static void main(String[] args) {
		
		
		//11 Java폰 블랙
		Day12_07_DmbCellPhone dmb = new Day12_07_DmbCellPhone(11, "Java폰", "블랙");
		
		//상속받은 필드
		System.out.println("모델: "+dmb.model);
		System.out.println("색상: "+dmb.color);
		
		//자식클래스 필드
		System.out.println("채널: "+dmb.channel);
		
		System.out.println();
		//전화통화 구현
		dmb.powerOn();
		dmb.powerOff();
		dmb.bell();
		dmb.sendVoice("여보세요");
		dmb.receiveVoice("점심 뭐 먹어?");
		dmb.sendVoice("아무거나");
		dmb.hangUp();
		
		System.out.println();
		dmb.turnOnDmb();
		dmb.changeChannelDmb(5);
		dmb.turnOffDmb();
		
		
	}//main
	
	
	
	
	
	
	
	
	
	
	
}
