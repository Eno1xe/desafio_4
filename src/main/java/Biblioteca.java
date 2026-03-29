import java.util.Objects;

public class Biblioteca {

    private int estoque = 3;
    private String autor_1 = "Antoine Saint Exupery";
    private String autor_2 = "Homero";
    private String autor_3 = "Machado de Assis";
    String s = "sim";

    public void Livros(){
        System.out.println("Livros disponíveis: " + estoque);
    }

    public void Autores(){

        System.out.println("Autores: \n"+ autor_1 + "\n" +autor_2 +"\n" + autor_3);
    }

    public void Emprestimos(String rep){
        if(Objects.equals(rep, s) && estoque != 0){
            estoque = estoque - 1;
        } else if (estoque == 0) {
            System.out.println("Sem livros a emprestar");
        }
    }


}
