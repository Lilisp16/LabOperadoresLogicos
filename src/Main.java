
public class Main {
    public static void main(String[] args) {

        System.out.println("Bienvenido a Validador de Perfil de Usuario!");
        ValidadorPerfilUsuario.Usuario usuario = new ValidadorPerfilUsuario.Usuario();
        ValidadorPerfilUsuario.Usuario.datos();
        LogicaValidacion.validacion(usuario);


    }
}
