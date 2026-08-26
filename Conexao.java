import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * DaHorta : Capitulo 04
 * A ponte do Java para o MySQL. Esta classe so sabe abrir uma conexao.
 *
 * Atencao: o usuario e a senha estao escritos no codigo apenas para aprender.
 * Isso e inseguro e sera corrigido no Capitulo 07 (segredos fora do codigo).
 * Lembre tambem do Capitulo 02: senha nunca vai para o controle de versao.
 */
public class Conexao {

    private static final String URL = "jdbc:mysql://localhost:3306/dahorta";
    private static final String USUARIO = "root";
    private static final String SENHA = "troque_aqui";

    public static Connection abrir() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
