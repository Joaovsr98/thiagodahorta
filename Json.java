import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/*
 * DaHorta : Capitulo 04
 * JSON na mao. Sem biblioteca, sem framework.
 *
 * Este ajudante faz duas coisas: transforma um Produto em texto JSON
 * (serializar) e le um JSON simples de volta para um Produto (analisar).
 *
 * Atencao: o analisador aqui cobre apenas objetos planos, com valores
 * de texto, numero ou booleano, e nao trata aspas escapadas dentro de texto.
 * Isso e de proposito: serve para voce sentir o trabalho que uma biblioteca
 * de JSON faz por voce. No seu projeto com Spring Boot, isso vem pronto.
 */
public class Json {

    // ---------- serializar: objeto para JSON ----------

    public static String paraJson(Produto p) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"id\":").append(p.getId()).append(",");
        sb.append("\"nome\":\"").append(escapar(p.getNome())).append("\",");
        sb.append("\"descricao\":\"").append(escapar(p.getDescricao())).append("\",");
        sb.append("\"preco\":").append(p.getPreco() != null ? p.getPreco().toPlainString() : "null").append(",");
        sb.append("\"disponivel\":").append(p.isDisponivel()).append(",");
        sb.append("\"categoriaId\":").append(p.getCategoriaId());
        sb.append("}");
        return sb.toString();
    }

    public static String paraJson(List<Produto> lista) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < lista.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append(paraJson(lista.get(i)));
        }
        sb.append("]");
        return sb.toString();
    }

    // ---------- analisar: JSON para objeto ----------

    public static Produto paraProduto(String corpo) {
        Map<String, String> campos = lerCampos(corpo);
        Produto p = new Produto();
        if (campos.containsKey("nome")) {
            p.setNome(campos.get("nome"));
        }
        if (campos.containsKey("descricao")) {
            p.setDescricao(campos.get("descricao"));
        }
        if (campos.containsKey("preco")) {
            p.setPreco(new BigDecimal(campos.get("preco")));
        }
        if (campos.containsKey("disponivel")) {
            p.setDisponivel(Boolean.parseBoolean(campos.get("disponivel")));
        }
        if (campos.containsKey("categoriaId")) {
            p.setCategoriaId(Integer.parseInt(campos.get("categoriaId")));
        }
        return p;
    }

    private static Map<String, String> lerCampos(String json) {
        Map<String, String> campos = new LinkedHashMap<>();
        if (json == null) {
            return campos;
        }
        int i = json.indexOf('{');
        if (i < 0) {
            return campos;
        }
        i++;
        int n = json.length();
        while (i < n) {
            while (i < n && (Character.isWhitespace(json.charAt(i)) || json.charAt(i) == ',')) {
                i++;
            }
            if (i >= n || json.charAt(i) == '}') {
                break;
            }
            if (json.charAt(i) != '"') {
                break;
            }
            int fimChave = json.indexOf('"', i + 1);
            String chave = json.substring(i + 1, fimChave);
            i = fimChave + 1;

            while (i < n && json.charAt(i) != ':') {
                i++;
            }
            i++;
            while (i < n && Character.isWhitespace(json.charAt(i))) {
                i++;
            }

            String valor;
            if (i < n && json.charAt(i) == '"') {
                int fimValor = json.indexOf('"', i + 1);
                valor = json.substring(i + 1, fimValor);
                i = fimValor + 1;
            } else {
                int j = i;
                while (j < n && json.charAt(j) != ',' && json.charAt(j) != '}') {
                    j++;
                }
                valor = json.substring(i, j).trim();
                i = j;
            }
            campos.put(chave, valor);
        }
        return campos;
    }

    private static String escapar(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
