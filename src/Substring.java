void main() {
   Scanner leitor = new Scanner(System.in);

    System.out.println("Digite o seu email: ");
    String  email = leitor.nextLine();

    if(email.contains("@")){
        int naPosicao = email.indexOf('@');

        String username = email.substring(0, naPosicao);
        String dominio = email.substring(naPosicao +1);


        System.out.println("-----------------------------");
        System.out.println("Seu usuario é: " + username);
        System.out.println("O dominio é: " + dominio);
        System.out.println("-----------------------------");

    } else {
        System.out.println("Erro: e-mail inválido! Faltou o '@'.");
    }
}