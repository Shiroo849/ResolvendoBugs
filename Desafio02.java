public class Desafio02 {
    public static void main(String[] args) {

        double media = 6.5;
        /* ORIGINAL
        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media >= 5) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Recuperação");
        */

        // ALTERAÇÃO
        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media <= 5) {
            System.out.println("Reprovado");
        } else {
            System.out.println("Recuperação");
        }
    }
}

//Pergunta: As mensagens estão sendo exibidas corretamente para cada faixa de nota?
//Resposta: Não, pois te um erro de sinal no else if, fazendo com que se o aluno tirar 6, ele será reprovado ao invês de ficar em recuperação

