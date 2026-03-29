import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String login;
        String resposta;
        int tipo;
        Biblioteca biblioteca = new Biblioteca();
        Estudante estudante = new Estudante("Enoch");
        Professor professor = new Professor("Gabriel");

        System.out.println("Qual o seu login?");
        login = sc.next();
        System.out.println("Você é: 1 - Estudante, 2 - Professor");
        tipo = sc.nextInt();


        if(tipo == 1){
            estudante.Logar(login);
        } else if (tipo == 2) {
            professor.Logar(login);
        }

        int opcao;
        do{
            System.out.println("   BIBLIOTECA   ");
            System.out.println("1. Estoque ");
            System.out.println("2. Autores ");
            System.out.println("3. Empréstimo ");
            System.out.println("4. Limitações ");
            System.out.println("5. Sair ");

            System.out.println(" Escolha sua opção: ");
            opcao = sc.nextInt();

            switch(opcao){
                case 1:
                    System.out.println("Quantidade em estoque:");
                    biblioteca.Livros();
                    System.out.println();
                    break;
                case 2:
                    biblioteca.Autores();
                    System.out.println();
                    break;
                case 3:
                    System.out.println("Vai retirar um livro?");
                    resposta = sc.next();
                    biblioteca.Emprestimos(resposta);
                    System.out.println();
                    break;
                case 4:
                    if(tipo == 1){
                        estudante.limite();
                    } else {
                        professor.limite();
                    }
                    break;
                case 5:
                    System.out.println("Boa Leitura!");
                    break;
            }


        }while (opcao != 5);
    }
}


