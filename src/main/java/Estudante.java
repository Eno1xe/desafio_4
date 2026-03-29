public class Estudante extends Usuario {

    public Estudante (String user){
        super(user);
    }

    @Override
    public void limite(){
        System.out.println("Você só pode acessar em dias da semana");
    }

}
