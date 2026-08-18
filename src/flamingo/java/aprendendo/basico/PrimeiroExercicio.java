package flamingo.java.aprendendo.basico;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/*Eu <nome>, morando no endereço <endereco>, cofirmo
    o salario de <salario> na data <data>.
     */
public class PrimeiroExercicio {
    public static void main(String[] args){

        String nome = "Lucas";
        String endereco = "Rua Sao joaquim, 426";
        float salario= 10500.50f;
        LocalDate hoje = LocalDate.now();
        DateTimeFormatter formatadorData = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = hoje.format(formatadorData);


        System.out.printf(
                "Eu %s, morando no endereço %s, confirmo o salário de R$ %.2f na data %s.%n,",
                nome,endereco,salario,dataFormatada
        );





    }
}
