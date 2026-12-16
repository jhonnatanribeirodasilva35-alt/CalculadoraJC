void main() {
    Scanner leitor = new Scanner(System.in);

    /* System.out.println(" Digite o valor do lado A: ");
    double a = leitor.nextDouble();

    System.out.println(" Digite o valor do lado B: ");
    double b = leitor.nextDouble();


    double c = Math.sqrt(Math.pow(a,2) + Math.pow(b,4));
    System.out.printf("A hipotenusa é: %.2f", c); */


    System.out.println(" Digite o raio: ");
    double raio = leitor.nextDouble();

    double circunferencia = 2 * Math.PI * raio;
    double area = Math.PI * Math.pow(raio, 2);
    double volume = (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);

    System.out.printf("\nCircunferência: %.2f", circunferencia);
    System.out.printf("\nÁrea: %.2f", area);
    System.out.printf("\nVolume: %.2f", volume);




    leitor.close();
}