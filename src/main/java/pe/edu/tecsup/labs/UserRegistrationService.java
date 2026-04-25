package pe.edu.tecsup.labs;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Servicio para registrar usuarios con validaciones adecuadas
 * y buenas prácticas de desarrollo.
 */
public class UserRegistrationService {

    private static final Logger LOGGER = Logger.getLogger(UserRegistrationService.class.getName());

    // Lista de usuarios registrados (se guarda un objeto User en un sistema real)
    private final List<String> registeredUsers = new ArrayList<>();

    private static final int MIN_PASSWORD_LENGTH = 8;

    // Último mensaje de error (mejor privado, expuesto con getter)
    private String lastErrorMessage = "";

    public String getLastErrorMessage() {
        return lastErrorMessage;
    }

    /**
     * Registra un nuevo usuario.
     * @return true si se registra correctamente, false en caso contrario.
     */
    public boolean registerUser(String username, String password, String email) {

        if (!validateUsername(username)) return false;
        if (!validatePassword(password)) return false;
        if (!validateEmail(email)) return false;

        try {
            saveUser(username, password, email);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Error al guardar usuario: " + username, e);
            lastErrorMessage = "No se pudo guardar el usuario. Intente nuevamente.";
            return false;
        }

        System.out.println("Usuario registrado correctamente: " + username);
        return true;
    }

    // ---------------- VALIDACIONES -----------------

    private boolean validateUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            lastErrorMessage = "El nombre de usuario está vacío o es inválido.";
            return false;
        }

        if (registeredUsers.contains(username)) {
            lastErrorMessage = "El usuario ya está registrado.";
            return false;
        }

        return true;
    }

    private boolean validatePassword(String password) {
        if (password == null) {
            lastErrorMessage = "La contraseña no puede ser null.";
            return false;
        }

        if (password.length() < MIN_PASSWORD_LENGTH) {
            lastErrorMessage = "La contraseña debe tener al menos " + MIN_PASSWORD_LENGTH + " caracteres.";
            return false;
        }

        return true;
    }

    private boolean validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            lastErrorMessage = "El email no puede estar vacío.";
            return false;
        }

        // Valida presencia de @ y .
        if (!email.contains("@") || !email.contains(".")) {
            lastErrorMessage = "El formato del correo electrónico es inválido.";
            return false;
        }

        return true;
    }

    // ---------------- GUARDADO -----------------

    private void saveUser(String username, String password, String email) throws Exception {
        if ("error".equals(username)) {
            throw new Exception("Nombre de usuario no permitido.");
        }

        registeredUsers.add(username);
    }

    // ---------------- MÉTODOS AUXILIARES -----------------

    /**
     * Devuelve la longitud de una cadena.
     * Si es null devuelve -1.
     */
    public int getStringLength(String text) {
        if (text == null) {
            return -1;
        }
        return text.length();
    }
}
