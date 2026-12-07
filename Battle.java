class Battle {
    public boolean fight(Player player, Player member, Enemy enemy) {
        java.util.Random random = new java.util.Random();
        while (player.hp > 0 && enemy.hp > 0) { 
        System.out.println(player.name + "のターン");
        System.out.println("1:攻撃 2:回復\n");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println(player.name + "は" + enemy.name + "を攻撃した！");
            player.attack(enemy);
            if (enemy.hp <= 0) {
                System.out.println(enemy.name + "は倒れた！");
                break;
            }
            System.out.println(enemy.name + "の残りHP: " + enemy.hp);
        } else if (choice == 2) {
            System.out.println("1:自分を回復 2:仲間を回復\n");
            if (scanner.nextInt() == 1) {
                player.heal(player);
                System.out.println(player.name + "は回復した！");
            } else {
                player.heal(member);
                System.out.println(member.name + "は回復した！");
            }
        } else {
            System.out.println("無効な選択です");
        }
        if (member.hp > 0) {
            int isWeak = random.nextInt(3) + 1;
            if (isWeak == 3) {
                System.out.println(member.name + "は" + member.weak + "のためお休み。");
                continue;
            }
            System.out.println(member.name + "のターン");
            System.out.println("1:攻撃 2:回復\n");
            java.util.Scanner memberScanner = new java.util.Scanner(System.in);
            int memberChoice = memberScanner.nextInt();
            if (memberChoice == 1) {
                System.out.println(member.name + "は" + enemy.name + "を攻撃した！");
                member.attack(enemy);
                if (enemy.hp <= 0) {
                    System.out.println(enemy.name + "は倒れた！");
                    break;
                }
                System.out.println(enemy.name + "の残りHP: " + enemy.hp);
            } else if (memberChoice == 2) {
                System.out.println("1:自分を回復 2:仲間を回復\n");
                if (memberScanner.nextInt() == 1) {
                    member.heal(member);
                    System.out.println(member.name + "は回復した！");
                } else {
                    member.heal(player);
                    System.out.println(player.name + "は回復した！");
                }
            } else {
                System.out.println("無効な選択です");
            }
        if (enemy.hp > 0) {
            System.out.println(enemy.name + "は" + player.name + "を攻撃した！");
            int action = random.nextInt(2)+1;
            if (action == 1) {
                enemy.attack(player);
                System.out.println(player.name + "の残りHP: " + player.hp);
            } else {
                enemy.Zoltraak(player);
                System.out.println(player.name + "の残りHP: " + player.hp);
            }
        }     
    }
        }
        if (player.hp <= 0) {
            System.out.println(player.name + "は倒れた！");
            System.out.println(player.name + "の冒険は終わった...");
            return true;
        } else if (enemy.hp <= 0) {
            System.out.println(player.name + "の冒険は続く...");
            return false;
        }
        return false;
        }

    }
    