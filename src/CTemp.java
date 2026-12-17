void main() {
        Scanner leitor = new Scanner(System.in);

        double temp;
        double NovaTemp;
        String unidade;

        System.out.println("Conversor de temperatura");
        System.out.println("Digite a temperatura");
        temp = leitor.nextDouble();
        System.out.println("Converter para Celsius ou Fahrenheit (C/F): ");
        unidade = leitor.next().toUpperCase();


        NovaTemp = unidade.equals("C")
                ? (temp - 32) / 1.8
                : (temp * 1.8) + 32;


         System.out.printf("A Temperatura convertida é: %.1f %s%n", NovaTemp, unidade);

         leitor.close();

}

