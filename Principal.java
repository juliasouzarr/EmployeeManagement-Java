import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.util.Locale;
import java.time.Period;

public class Principal {

    public static void main(String[] args) {
      
      // 3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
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

      // 3.2 – Remover o funcionário “João” da lista.
      funcionarios.removeIf(f -> f.getNome().equals("João"));

      // 3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
      // • informação de data deve ser exibido no formato dd/mm/aaaa;
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
      
      //• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
      NumberFormat nf = NumberFormat.getInstance(new Locale("pt", "BR"));
      nf.setMinimumFractionDigits(2);

    for (Funcionario f : funcionarios) {
    String dataFormatada = f.getDataNascimento().format(formatter);
    String salarioFormatado = nf.format(f.getSalario());

    System.out.println(
        "Nome: " + f.getNome() +
        " | Data Nascimento: " + dataFormatada +
        " | Salário: " + salarioFormatado +
        " | Função: " + f.getFuncao()
        );
    }
    
    // 3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
    for (Funcionario f : funcionarios) {
    BigDecimal novoSalario = f.getSalario().multiply(new BigDecimal("1.10"));
    f.setSalario(novoSalario);
    }
    
    // 3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
    Map<String, List<Funcionario>> agrupados = new HashMap<>();
    for (Funcionario f : funcionarios) {
    agrupados
        .computeIfAbsent(f.getFuncao(), funcao -> new ArrayList<>())
        .add(f);
    }
    
    for (Map.Entry<String, List<Funcionario>> entry : agrupados.entrySet()) {
    
    String funcao = entry.getKey();
    List<Funcionario> lista = entry.getValue();

    // 3.6 – Imprimir os funcionários, agrupados por função.
    System.out.println("\nFunção: " + funcao);

      for (Funcionario f : lista) {
        System.out.println(" • " + f.getNome());
      }
    }
    
    // 3.7 ??
    
    // 3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
    System.out.println("\nFuncionários que fazem aniversário em Outubro ou Dezembro:");

    for (Funcionario f : funcionarios) {
    int mes = f.getDataNascimento().getMonthValue();

      if (mes == 10 || mes == 12) {
        System.out.println(" - " + f.getNome());
      }
    }

    // 3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
    Funcionario maisVelho = funcionarios.get(0);

    for (Funcionario f : funcionarios) {
      if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
        maisVelho = f;
      }
    }
    int idade = Period.between(
      maisVelho.getDataNascimento(),
      LocalDate.now()
    ).getYears();

    System.out.println("\nFuncionário mais velho: Nome: " + maisVelho.getNome() + " | Idade: " + idade);

    // 3.10 – Imprimir a lista de funcionários por ordem alfabética.
    funcionarios.sort((f1, f2) -> f1.getNome().compareTo(f2.getNome()));
    
    System.out.println("\nFuncionários em ordem alfabética:");
    
    for (Funcionario f : funcionarios) {
      System.out.println(" - " + f.getNome());
    }
    
    // 3.11 – Imprimir o total dos salários dos funcionários.
    BigDecimal totalSalarios = BigDecimal.ZERO;

    for (Funcionario f : funcionarios) {
      totalSalarios = totalSalarios.add(f.getSalario());
    }
    
    System.out.println("\nTotal dos salários: " + nf.format(totalSalarios));
    
    // 3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
    System.out.println("\nQuantidade de salários mínimos por funcionário:");
    
    BigDecimal salarioMinimo = new BigDecimal("1212");
    for (Funcionario f : funcionarios) {
      BigDecimal qtdSalarios = f.getSalario().divide(salarioMinimo, 2, java.math.RoundingMode.HALF_UP);

      System.out.println(
        f.getNome() + " ganha " + qtdSalarios + " salários mínimos"
      );
    }

  }
}
