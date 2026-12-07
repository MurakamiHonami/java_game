public class Enemy {
    public String name;
    public int hp;
    private int atk;
    private int mp;

    public Enemy(String name, int hp, int atk, int mp) {
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.mp = mp;
    }
    private static java.util.Random random = new java.util.Random();

    public String getStatus() {
        return "HP: " + hp + ", ATK: " + atk + ", MP: " + mp;
    }

    public void attack(Player target) {
        int damage = this.atk;
        target.hp -= damage;
        System.out.println(this.name + " は " + target.name + " に " + damage + " のダメージを与えた。");
    }

    public void Zoltraak(Player target) {
        int damage = this.mp;
        target.hp -= random.nextInt(damage)+1;
        System.out.println(this.name + " は " + target.name + " に " + damage + " の魔法ダメージを与えた。");
    }
}