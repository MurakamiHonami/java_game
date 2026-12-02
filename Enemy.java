public class Enemy {
    private String name;
    private int hp;
    private int atk;
    private int mp;

    public Enemy(String name, int hp, int atk, int mp) {
        this.name = name;
        this.hp = hp;
        this.atk = atk;
        this.mp = mp;
    }

    public String getStatus() {
        return "HP: " + hp + ", ATK: " + atk + ", MP: " + mp;
    }

    public void attack(Player target) {
        int damage = this.atk;
        target.hp -= damage;
        System.out.println(this.name + " attacks " + target.name + " for " + damage + " damage.");
    }

    public void Zoltraak(Player target) {
        int damage = this.mp;
        target.hp -= damage;
        System.out.println(this.name + " casts magic on " + target.name + " for " + damage + " damage.");
    }
}