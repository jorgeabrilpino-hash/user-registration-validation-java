package pe.edu.tecsup.labs;

public class Main {

    public static void main(String[] args) {

        UserRegistrationService service = new UserRegistrationService();

        // Caso 1: Contraseña muy corta
        service.registerUser("juan", "123", "juan@correo");
        System.out.println(service.getLastErrorMessage());

        // Caso 2: username null y correo inválido
        service.registerUser(null, "12345678", "correo-sin-arroba");
        System.out.println(service.getLastErrorMessage());

        // Caso 3: fuerza excepción al guardar (username "error")
        service.registerUser("error", "12345678", "error@correo.com");
        System.out.println(service.getLastErrorMessage());
    }
}
