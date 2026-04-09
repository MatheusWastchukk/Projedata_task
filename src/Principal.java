import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Principal {
    private static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormat FORMATADOR_NUMERICO = criarFormatadorNumerico();
    private static final BigDecimal PERCENTUAL_AUMENTO = new BigDecimal("1.10");
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");

    public static void main(String[] args) {
        List<Funcionario> funcionarios = inserirFuncionarios();

        removerFuncionarioJoao(funcionarios);

        System.out.println("3.3 - Funcionarios:");
        imprimirFuncionarios(funcionarios);

        aplicarAumento(funcionarios);

        System.out.println("\n3.4 - Funcionarios com aumento de 10%:");
        imprimirFuncionarios(funcionarios);

        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparPorFuncao(funcionarios);

        System.out.println("\n3.6 - Funcionarios agrupados por funcao:");
        imprimirAgrupadosPorFuncao(funcionariosPorFuncao);

        System.out.println("\n3.8 - Aniversariantes dos meses 10 e 12:");
        imprimirAniversariantes(funcionarios, 10, 12);

        System.out.println("\n3.9 - Funcionario com maior idade:");
        imprimirFuncionarioMaisVelho(funcionarios);

        System.out.println("\n3.10 - Funcionarios em ordem alfabetica:");
        imprimirEmOrdemAlfabetica(funcionarios);

        System.out.println("\n3.11 - Total dos salarios:");
        imprimirTotalSalarios(funcionarios);

        System.out.println("\n3.12 - Quantidade de salarios minimos por funcionario:");
        imprimirSalariosMinimos(funcionarios);
    }

    private static List<Funcionario> inserirFuncionarios() {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        return funcionarios;
    }

    private static void removerFuncionarioJoao(List<Funcionario> funcionarios) {
        funcionarios.removeIf(funcionario -> "João".equalsIgnoreCase(funcionario.getNome()));
    }

    private static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        funcionarios.forEach(Principal::imprimirFuncionario);
    }

    private static void aplicarAumento(List<Funcionario> funcionarios) {
        funcionarios.forEach(funcionario ->
            funcionario.setSalario(funcionario.getSalario().multiply(PERCENTUAL_AUMENTO).setScale(2, RoundingMode.HALF_UP))
        );
    }

    private static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
            .collect(Collectors.groupingBy(Funcionario::getFuncao, LinkedHashMap::new, Collectors.toList()));
    }

    private static void imprimirAgrupadosPorFuncao(Map<String, List<Funcionario>> funcionariosPorFuncao) {
        funcionariosPorFuncao.forEach((funcao, funcionarios) -> {
            System.out.println("Funcao: " + funcao);
            imprimirFuncionarios(funcionarios);
            System.out.println();
        });
    }

    private static void imprimirAniversariantes(List<Funcionario> funcionarios, int... meses) {
        List<Integer> mesesFiltro = new ArrayList<>();
        for (int mes : meses) {
            mesesFiltro.add(mes);
        }

        funcionarios.stream()
            .filter(funcionario -> mesesFiltro.contains(funcionario.getDataNascimento().getMonthValue()))
            .forEach(Principal::imprimirFuncionario);
    }

    private static void imprimirFuncionarioMaisVelho(List<Funcionario> funcionarios) {
        funcionarios.stream()
            .min(Comparator.comparing(Funcionario::getDataNascimento))
            .ifPresent(funcionario -> {
                int idade = Period.between(funcionario.getDataNascimento(), LocalDate.now()).getYears();
                System.out.println("Nome: " + funcionario.getNome());
                System.out.println("Idade: " + idade);
            });
    }

    private static void imprimirEmOrdemAlfabetica(List<Funcionario> funcionarios) {
        funcionarios.stream()
            .sorted(Comparator.comparing(Funcionario::getNome))
            .forEach(Principal::imprimirFuncionario);
    }

    private static void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal totalSalarios = funcionarios.stream()
            .map(Funcionario::getSalario)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Total: " + formatarNumero(totalSalarios));
    }

    private static void imprimirSalariosMinimos(List<Funcionario> funcionarios) {
        funcionarios.forEach(funcionario -> {
            BigDecimal salariosMinimos = funcionario.getSalario().divide(SALARIO_MINIMO, 2, RoundingMode.HALF_UP);
            System.out.println(funcionario.getNome() + ": " + formatarNumero(salariosMinimos) + " salarios minimos");
        });
    }

    private static void imprimirFuncionario(Funcionario funcionario) {
        System.out.println(
            "Nome: " + funcionario.getNome()
                + " | Data Nascimento: " + funcionario.getDataNascimento().format(FORMATADOR_DATA)
                + " | Salario: " + formatarNumero(funcionario.getSalario())
                + " | Funcao: " + funcionario.getFuncao()
        );
    }

    private static String formatarNumero(BigDecimal valor) {
        return FORMATADOR_NUMERICO.format(valor);
    }

    private static DecimalFormat criarFormatadorNumerico() {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(Locale.of("pt", "BR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');

        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00", simbolos);
        decimalFormat.setParseBigDecimal(true);
        return decimalFormat;
    }
}
