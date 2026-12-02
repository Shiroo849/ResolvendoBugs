public class Desafio03 {
    public static void main(String[] args) {
        //ORIGINAL
        /*
        double valorCompra = 150.00;
        double desconto = 10;

        double valorFinal = valorCompra - desconto / 100;

        System.out.println("Valor final: R$ " + valorFinal);
         */
        //ALTERAÇÃO

        double valorCompra = 150.00;
        double desconto = 10;

        double valorFinal = valorCompra - (valorCompra * desconto / 100);

        System.out.println("Valor final: R$ " + valorFinal);
    }
}

