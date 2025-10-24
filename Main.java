public class Main {
    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        int soma1 = calc.somar(5, 10);
        System.out.println("Soma de 2 inteiros: " + soma1);

        int soma2 = calc.somar(2, 4, 6);
        System.out.println("Soma de 3 inteiros: " + soma2);

        double soma3 = calc.somar(5.5, 2.3);
        System.out.println("Soma de 2 doubles: " + soma3);
    }
}
