import java.sql.*;

public class DatabaseAccess {
private static java.util.Random random = new java.util.Random();
  private Connection Connect() {
    // 変数の準備
    Connection con = null;
    try {
        Class.forName("org.mariadb.jdbc.Driver");
        con = DriverManager.getConnection("jdbc:mariadb://localhost:3306/java_db?serverTimezone=JST&sslMode=disable", "root", "");
    } catch (ClassNotFoundException e) {
        System.out.println("JDBCドライバのロードでエラーが発生しました");
    } catch (SQLException e) {
        System.out.println("データベースへのアクセスでエラーが発生しました。");
        e.printStackTrace();
    }
    return con;
  }

  private void Disconnect(Connection con) {
    try {
        if (con != null) {
            con.close();
        }
    } catch (SQLException e) {
        System.out.println("データベースのクローズでエラーが発生しました。");
    }
  }

 public void DBAccess() {
        Connection con = Connect();

    // SQL文の作成
        
        String sql = "SELECT * FROM user";
        try {
            // SQL実行準備
            PreparedStatement stmt = con.prepareStatement(sql);
            // 実行結果取得
            ResultSet rs = stmt.executeQuery();

            System.out.println("DBと接続しました");
                
          // データがなくなるまで(rs.next()がfalseになるまで)繰り返す
        
                //     String id = rs.getString("id");
                //     String name = rs.getString("name");

                //     // 出力
                //     System.out.println(id + ":" + name);
                // }
            
        } catch (SQLException e) {
            System.out.println("SQLの実行でエラーが発生しました。");
            e.printStackTrace();
        } finally {
            Disconnect(con);
        }
 }

 public String[] getJob() {
    Connection con = Connect();
    String sql = "SELECT * FROM job";

    try {
        PreparedStatement stmt = con.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        String[] jobs = new String[4];
        while (rs.next()) {
            String id = rs.getString("id");
            String name = rs.getString("class");
            jobs[Integer.parseInt(id) - 1] = name;
            System.out.println(id + ":" + name);
        }
        return jobs;
    } catch (SQLException e) {
        System.out.println("SQLの実行でエラーが発生しました。");
        e.printStackTrace();
    } finally {
        Disconnect(con);
    }
    return null;
    }

    public String[] getMember() {
        Connection con = Connect();
        String sql = "SELECT * FROM member";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            String[] members = new String[4];
            while (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                members[Integer.parseInt(id) - 1] = name;
                System.out.println(id + ":" + name);
            }
            return members;
        } catch (SQLException e) {
            System.out.println("SQLの実行でエラーが発生しました。");
            e.printStackTrace();
        } finally {
            Disconnect(con);
        }
        return null;
    }
    public Player selectMember(int memberChoice) {
        Connection con = Connect();
        String sql = "SELECT * FROM member WHERE id = ?";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, memberChoice);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                System.out.println( id + ":" + name+"が仲間になりました");
                String className = rs.getString("class");
                int hp = rs.getInt("hp");
                int atk = rs.getInt("atk");
                int mp = rs.getInt("mp");
                String weak = rs.getString("weak");

                Player player = new Player(name, className, hp, atk, mp);
                player.weak = weak;
                return player;
                
            }
        } catch (SQLException e) {
            System.out.println("SQLの実行でエラーが発生しました。");
            e.printStackTrace();
        } finally {
            Disconnect(con);
        }
        return null;
    }

    public Enemy selectEnemy(int enemyChoice) {

        Connection con = Connect();
        String sql = "SELECT * FROM enemy WHERE id = ?";

        try {
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1, enemyChoice);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String id = rs.getString("id");
                String name = rs.getString("name");
                System.out.println(id + ":" + name + "が現れた！");
                int hp = rs.getInt("hp");
                int atk = rs.getInt("atk");
                int mp = rs.getInt("mp");

                Enemy enemy = new Enemy(name, hp, atk, mp);
                return enemy;
            }
        } catch (SQLException e) {
            System.out.println("SQLの実行でエラーが発生しました。");
            e.printStackTrace();
        } finally {
            Disconnect(con);
        }
        return null;
    }

}