package forMe;

public class Day12_01_Slime extends Day12_01_Monster{
	
	private int hp = 50;

	
	@Override
	public void underAttack() {
		int damage=1;
		System.out.println("???: 슬라임이 물리공격을 튕겨냅니다!");
		
        hp-= damage;
        System.out.println("슬라임 남은 체력: "+ hp);
	}

    // [미션] 속성(type)에 따라 다른 데미지를 입도록 만드세요.
    public void magicAttack(String type) {
    	int damage=0;
    	

    	
        if (type.equals("얼음")) {
        	damage=30;
            System.out.println("???: 슬라임이 얼어붙어 30의 치명타를 입습니다!");
        } else if (type.equals("불")) {
        	damage=10;
            System.out.println("???: 슬라임이 불에는 강해서 10의 피해만 입습니다.");
        } else {
            System.out.println("???: 그러나 아무 일도 일어나지 않았습니다.");
        }
        
        hp-= damage;
        System.out.println("슬라임 남은 체력: "+ hp);

    }//magicAttack
    
    public boolean isAlive() {
        return hp > 0;
    }//isAlive
    
    
}
