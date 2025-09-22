package Principal;
import javax.swing.text.TabableView;
import java.net.StandardSocketOptions;
import java.sql.*;
import java.util.ArrayList;

public class ConexãoSql {
    static String url = "jdbc:sqlite:sample.db";
    static String tabelaAtual = "alunos";
    static String[] colunasProfessores = new String[]{"nome","idade","especialidade","formação"};
    static String[] colunasAlunos = new String[]{"nome","idade","serie","problemas"};
    public static String pegarConexãoDeinserção() {
       String Conexão = "";
       if (tabelaAtual.equals("alunos")) {
           Conexão = "INSERT INTO alunos (nome,idade,serie,problemas) VALUES (?,?,?,?)";
       } else if (tabelaAtual.equals("professores")) {
           Conexão = "INSERT INTO professores (nome,idade,especialidade,formação) VALUES (?,?,?,?)";
       }
       return Conexão;
    }

    public static String pegarConexãoDeLeitura(){
        String Conexão = "";
        if (tabelaAtual.equals("alunos")) {
            Conexão = "SELECT * FROM alunos";
        } else if (tabelaAtual.equals("professores")) {
            Conexão = "SELECT * FROM professores";
        }
        return Conexão;
    }
    public static void criar_tabela(){
        try(Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement();
        ){
            stmt.execute("CREATE TABLE IF NOT EXISTS alunos(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT,"+
                    "nome TEXT," +
                    "idade INTEGER," +
                    "serie TEXT," +
                    "problemas TEXT," +
                    "primeiroBimestre TEXT" +
                    "segundoBimestre TEXT," +
                    "terceiroBimestre TEXT," +
                    "quartoBimestre TEXT)");
            stmt.execute("CREATE TABLE IF NOT EXISTS professores(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "nome TEXT," +
                    "idade INTEGER," +
                    "especialidade TEXT," +
                    "formação TEXT)");
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public static ArrayList<String> ler_tabela(){
        ArrayList<String> Lista = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()){

            ResultSet rs = stmt.executeQuery(pegarConexãoDeLeitura());
            while(rs.next()){
                if (tabelaAtual.equals("alunos")){
                    Lista.add(String.format("%s;%s;%s;%s;%s",(rs.getInt("id")),rs.getString("nome"),rs.getInt("idade"),rs.getString("serie"),rs.getString("problemas")));
                } else if(tabelaAtual.equals("professores")){
                    Lista.add(String.format("%s;%s;%s;%s;%s",rs.getInt("id"),rs.getString("nome"),rs.getInt("idade"),rs.getString("especialidade"),rs.getString("formação")));
                }
            }
            for (String Item: Lista){
                System.out.println(Item);
            }
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return Lista;
    }
    public static void inserir_dados(Alunos aluno){
        String Conexão = pegarConexãoDeinserção();
        try(Connection conn = DriverManager.getConnection(url);
            PreparedStatement pstmt = conn.prepareStatement(Conexão);
        ){
            String[] Dados = aluno.pegar_dados();
            pstmt.setString(1, Dados[0]);
            pstmt.setInt(2, Integer.parseInt(Dados[1]));
            pstmt.setString(3, Dados[2]);
            pstmt.setString(4, Dados[3]);

            pstmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public static void inserir_dados(Professores professor){
        String Conexão = pegarConexãoDeinserção();
        try (Connection conn = DriverManager.getConnection(url);
             PreparedStatement pstmt = conn.prepareStatement(Conexão)){
            String[] dados = professor.pegar_dados();
            pstmt.setString(1,dados[0]);
            pstmt.setInt(2,Integer.parseInt(dados[1]));
            pstmt.setString(3,dados[2]);
            pstmt.setString(4,dados[3]);

            pstmt.executeUpdate();
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public static void mudar_tabela(String novaTabela){
        System.out.printf("Mudando de %s para %s",tabelaAtual,novaTabela);
        tabelaAtual = novaTabela;
    }

    public static String pegar_nome_do_professor(String Email){
        String Nome = "";
        try(Connection conn = DriverManager.getConnection(url);
            PreparedStatement pstmt = conn.prepareStatement("SELECT nome FROM professores WHERE email = ?")){
            pstmt.setString(1,Email);
            ResultSet rs =  pstmt.executeQuery();
            Nome = rs.getString("nome");
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return Nome;
    }
    public static String pegar_materia_do_professor(String Email){
        String Materia = "";
        try (Connection conn = DriverManager.getConnection(url);
            PreparedStatement pstmt = conn.prepareStatement("SELECT materia FROM professores WHERE email = ?")){
            pstmt.setString(1,Email);
            ResultSet rs = pstmt.executeQuery();
            Materia = rs.getString("materia");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return Materia;
    }

    public static ArrayList<String> extrair_problemas(){
        ArrayList<String> lista = new ArrayList<>();
        String Conexão = pegarConexãoDeLeitura();
        try(Connection conn = DriverManager.getConnection(url);
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(Conexão)){
            while (rs.next()){
                lista.add(String.format("Aluno: %s  Problemas: %s",rs.getString("nome"),rs.getString("problemas")));
            }
        } catch(SQLException e){
            System.out.println(e.getMessage());
        }
        return lista;
    }
    public static void main(String[] args) {
        System.out.println("Eu nn sei mano");
    }
}
