package chapter07;

public class Guest {

    // ===== 멤버변수(필드) =====
    // private으로 선언하면 외부에서 직접 접근 불가 → 캡슐화(Encapsulation)
    // 반드시 getter/setter 메서드를 통해서만 읽고 쓸 수 있음
	private String name;
	private String gender;
	
	
    // ===== 생성자 =====
    // (기본 생성자는 필드 초기화 없이 객체만 생성할 때 사용)
    // 지금은 Guide 생성자에서 new Guest()로 생성 후, setter로 값을 넣는 구조
	
	
    // ===== getter / setter =====
    // getter: private 필드의 값을 읽어오는 메서드
	public String getName() {
		return name;
	}
	
    // setter: private 필드에 값을 저장하는 메서드
    // 매개변수로 받은 name을 this.name(필드)에 대입
	public void setName(String name) {
		this.name = name;
	}
	
	public String getGender() {
		return gender;
	}
	
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	

}//clas
