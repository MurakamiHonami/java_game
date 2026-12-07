import java.util.Scanner;
import java.util.Collections;
import java.util.Random;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class Game {
    private static java.util.Random random = new java.util.Random();
    public static void main(String[] args) {

        DatabaseAccess db = new DatabaseAccess();
        db.DBAccess();

        Scanner scanner = new Scanner(System.in);
        System.out.print("名前を入力してください: ");
        String name = scanner.nextLine();

        System.out.print("職業を入力してください:(1～4): \n");
        
        String[] jobs = db.getJob();
        int jobChoice = scanner.nextInt();
        if (jobChoice < 1 || jobChoice > 4) {
            System.out.println("正しい職業を選択してください");
            return;
        }
        String job = jobs[jobChoice - 1];

        int hp = random.nextInt(100) + 1;
        int atk = 0;
        int mp = 0;
        if (job.equals("戦士") || job.equals("勇者")) {
            atk = random.nextInt(100) + 1;
            mp = random.nextInt(10) + 1;
        } else if (job.equals("魔法使い") || job.equals("聖職者")) {
            atk = random.nextInt(10) + 1;
            mp = random.nextInt(100) + 1;
        }
        
        Player player = new Player(name, job, hp, atk, mp);
        System.out.println("あなたのステータス: " + player.getStatus());
        System.out.println("仲間を選択してください(1～4): ");

        String[] members = db.getMember();
        int memberChoice = scanner.nextInt();
        if (memberChoice < 1 || memberChoice > 4) {
            System.out.println("正しい仲間を選択してください");
            return;
        }
        String member = members[memberChoice - 1];
        Player memberObj = db.selectMember(memberChoice);

        System.out.println("仲間のステータス: " + memberObj.getStatus());
        
        
        List<Integer> numberList = Arrays.asList(1, 2, 3, 4, 5);
        Collections.shuffle(numberList);
        Battle battle = new Battle();
        int count = 0;
        for (int i = 0; i < 5; i++) {
            Enemy enemy = db.selectEnemy(numberList.get(i));
            System.out.println("敵のステータス: " + enemy.getStatus());
            if (battle.fight(player, memberObj, enemy)) {
                break;
            }
            count++;
        }

        if (count == 5) {
            System.out.println(player.name + "一行は魔族から世界を救った！");
        }
    

    }
}