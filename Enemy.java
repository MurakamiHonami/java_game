public class Enemy {
    private String name;
    private String type;
    private int hp;
    private int power;

    public Enemy(String name, String type, int hp, int power) {
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.power = power;
    }

    public String getStatus() {
        return "HP: " + hp + ", Power: " + power;
    }

    public void attack(Player target) {
        int damage = this.power;
        target.takeDamage(damage);
        System.out.println(this.name + " attacks " + target.getName() + " for " + damage + " damage.");
    }
}