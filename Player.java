class Player {
    public String name;
    private String position;
    public int hp;
    private int mp;
    private int atk;
    private static final int MAX_HEAL=3;
    private int healCount;
    public String weak = "";
    private static java.util.Random random = new java.util.Random();

    public Player(String name, String position, int hp, int atk, int mp) {
        this.name = name;
        this.position = position;
        this.hp = hp;
        this.atk = atk;
        this.mp = mp;
        this.healCount=MAX_HEAL;
    }

    public String getStatus() {
        return "HP: " + hp + ", MP: " + mp + ", ATK: " + atk;
    }

    public void attack(Enemy target) {
        int damage = random.nextInt(this.atk)+1;
        target.hp -= damage;
        System.out.println(this.name + " はattackを行いました。 " + target.name + " に " + damage + " のダメージを与えました");
    }

    public void heal(Player target){
        if(this.healCount>=1){
            canheal(target);
        }else{
            System.out.println("ヒールの使用回数を超えたため使用が出来ません");
        }
    }

    public void canheal(Player target) {
        if (this.mp <= 0) {
            System.out.println(this.name + "mpがないので回復できません");
            return;
        }
        int healPoint = random.nextInt(50) + 1;
        target.hp += healPoint;
        this.mp -= 10;
        this.healCount--;
        System.out.println(this.name + "は" + healPoint + " HP回復した。");
        System.out.println("ヒールの残り使用回数"+healCount+"回");
    }
}