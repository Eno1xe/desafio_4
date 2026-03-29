import java.util.Objects;

public abstract class Usuario{

    private String user;

    public Usuario(String user){
        this.user = user;
    }

    public abstract void limite();

    public void Logar(String login){
        if (Objects.equals(login, user)){
            System.out.println("Login efetuado com sucesso!!");
        } else {
            System.out.println("Login incorreto!!");
        }
    }
}
