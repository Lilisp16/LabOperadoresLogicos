public class LogicaValidacion {

      public static void validacion(ValidadorPerfilUsuario.Usuario usuario){

            boolean accesoExclusivo;
            boolean calificaPromocion;
            boolean perfilIncompleto;
            boolean perfilActivoTotal;



            accesoExclusivo = usuario.edad >= 18 && usuario.esPremium;

            calificaPromocion = usuario.saldoCuenta >= 1000 || usuario.edad < 25;

            perfilIncompleto = usuario.saldoCuenta == 0 || !usuario.nombreUsuario.equals("invitado");

            perfilActivoTotal = !perfilIncompleto && (accesoExclusivo ||calificaPromocion);

            System.out.println("Acceso exclusivo: " + accesoExclusivo);
            System.out.println("Califica Promocion: " + calificaPromocion);
            System.out.println("Perfil Incompleto: " + perfilIncompleto);
            System.out.println("Perfil Activo: " + perfilActivoTotal);


        }


}