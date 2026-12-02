public class Desafio01 {
    public static void main(String[] args) {

        double nota1 = 8.0;
        double nota2 = 7.0;
        double nota3 = 9.0;

        // Original
        // double media = nota1 + nota2 + nota3 / 3;

        // Alteração
        double media = (nota1 + nota2 + nota3) /3;

        System.out.println("Média: " + media);
    }
}

// Pergunta: Por que a média apresentada não é 8?
// Resposta: A média é dferete de oito pois não existiam parenteses separando as notas da divisão

