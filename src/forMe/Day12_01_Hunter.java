package forMe;

public class Day12_01_Hunter {
	
	private int mp = 60;
	
    // 다형성: Monster 타입으로 모든 몬스터(슬라임, 오크 등)를 다 받을 수 있음
    public void fire(Day12_01_Monster monster) {
        System.out.print("헌터가 물리공격을 합니다 -> ");
        monster.underAttack();
    }//fire()
    
    public boolean canUseMagic() {
        return this.mp >= 20; // 20 이상이면 true, 아니면 false
    }
    
    public void fireMagic(Day12_01_Slime monster, String magicType) {
        if (this.mp<20) {
        	System.out.println("mp가 부족합니다");
        	return;
        }
        
        this.mp-=20;
        System.out.println("헌터가 " + magicType + " 마법을 시전합니다!");
        
        // [미션] 들어온 몬스터를 Slime으로 캐스팅해서 magicAttack 호출하기
        monster.magicAttack(magicType);
    }//fireMagic()
    
    
}
