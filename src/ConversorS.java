void main() {
 Scanner leitor = new Scanner(System.in);
    System.out.println("Conversor de Peso");
    System.out.println("Digite 1 para converter de Kg para libras ");
    System.out.println("Digite 2 para converter de libras para kg ");

    int escolha = leitor.nextInt();

    if(escolha == 1){
        System.out.println("Digite o peso em quilos: ");
        double kg = leitor.nextDouble();
        double libras = kg * 2.20462;
        System.out.printf("O resultado: %.2f libras%n", libras);
    } else if (escolha == 2){
        System.out.println("Digite o peso em libras: ");
        double libras = leitor.nextDouble();
        double kg = libras / 2.20462;
        System.out.printf("O resultado: %.2f quilos%n", kg);
    } else {
        System.out.println("opção inválida!");
    }
 leitor.close();
}