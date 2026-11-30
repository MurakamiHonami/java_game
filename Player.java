class Player {
    private String name;
    private String position;
    private int hp;
    private int mp;
    private int atk;
    private static java.util.Random random = new java.util.Random();

    public Player(String name, String position, int hp, int atk, int mp) {
        this.name = name;
        this.position = position;
        this.hp = hp;
        this.atk = atk;
        this.mp = mp;
    }

    public String getStatus() {
        return "HP: " + hp + ", MP: " + mp + ", ATK: " + atk;
    }

    public void attack(Player target) {
        int damage = 10;
        target.hp -= damage;
        System.out.println(this.name + " attacks " + target.name + " for " + damage + " damage.");
    }

    public void heal() {
        if (this.mp <= 0) {
            System.out.println(this.name + "mpがないので回復できません");
            return;
        }
        int healPoint = random.nextInt(50) + 1;
        this.hp += healPoint;
        this.mp -= 10;
        System.out.println(this.name + "は" + healPoint + " HP回復した。");
    }
}