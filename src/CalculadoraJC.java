void main() {
        Scanner leitor = new Scanner(System.in);
        System.out.println("-----------------------------------");
        System.out.println("Calculadora de Juros Composta");
        System.out.println("-----------------------------------");

        System.out.println("Qual o valor inicial que deseja investir: ");
        int c = leitor.nextInt();
        System.out.println("Qual será a taxa de juros ao mês ?");
        double i = leitor.nextDouble();
        System.out.println("Por quantos meses você quer deixar esse dinheiro rendendo ?");
        int t = leitor.nextInt();
        double m = i / 100;
        double M = c * Math.pow(1 + m, t);
        double lJ = M - c;
        System.out.println("------------------------------------");
        System.out.printf("Valor investido: R$ %d",c);
        System.out.printf("\nTotal em juros(lucro): R$ %.2f", lJ);
        System.out.printf("\nValor final acumulado: R$ %.2f", M);

    leitor.close();
}