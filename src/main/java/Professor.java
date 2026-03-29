public class Professor extends Usuario{

    public Professor (String user){
        super(user);
    }

    @Override
    public void limite(){
        System.out.println("Você pode acessar qualquer dia");
    }


}

