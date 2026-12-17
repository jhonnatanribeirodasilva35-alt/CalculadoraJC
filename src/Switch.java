void main() {
    Scanner leitor = new Scanner(System.in);

    System.out.println("Digite o dia da semana: ");
    String day = leitor.nextLine();

String dayformatado = day.substring(0, 1).toUpperCase() + day.substring(1).toLowerCase();

    switch (dayformatado) {
        case "Segunda", "Terça", "Quarta", "Quinta", "Sexta" -> System.out.println("É dia útil");
        case "Sabado", "Domingo" -> System.out.println("É fim de semana");
        default -> System.out.println(day + " não é um dia valido!");
    }

    leitor.close();
}