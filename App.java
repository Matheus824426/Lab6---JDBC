import java.sql.*;

public class App {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://db.eqyhoqnircqzeoxgyjqh.supabase.co:5432/postgres";
        String user = "postgres";
        String pass = "9THDBPHcEP2ntL6R";

        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            System.out.println("--- CONECTADO COM SUCESSO AO SUPABASE ---");
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT 'Conexao OK' as status");
            if (rs.next()) {
                System.out.println("Status do Banco: " + rs.getString("status"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
