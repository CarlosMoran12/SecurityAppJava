package esfe.utils; // Indica que esta clase pertenece al paquete "utils"

import java.security.MessageDigest; // Permite usar algoritmos de encriptación o hash
import java.security.NoSuchAlgorithmException; // Maneja el error si el algoritmo solicitado no existe

public class PasswordHasher {
    // Clase encargada de convertir contraseñas normales en contraseñas hasheadas.
    // También sirve para verificar si una contraseña ingresada coincide con el hash guardado.

    public static String hashPassword(String password) {
        // Método que recibe una contraseña normal y la convierte en un hash usando SHA-256.
        // Es static porque se puede usar sin crear un objeto de PasswordHasher.

        try {
            // Se usa try porque puede ocurrir un error si el algoritmo no existe.

            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            // Crea un objeto MessageDigest usando el algoritmo SHA-256.
            // SHA-256 convierte un texto en una cadena segura de 64 caracteres hexadecimales.

            byte[] hashBytes = messageDigest.digest(password.getBytes());
            // Convierte la contraseña en bytes y luego genera el hash.

            StringBuilder stringBuilder = new StringBuilder();
            // StringBuilder sirve para construir el texto final del hash.

            for (byte b : hashBytes) {
                // Recorre cada byte generado por el algoritmo SHA-256.

                stringBuilder.append(String.format("%02x", b));
                // Convierte cada byte a formato hexadecimal.
                // %02x asegura que cada valor tenga dos caracteres.
            }

            return stringBuilder.toString();
            // Devuelve el hash final como texto.

        } catch (NoSuchAlgorithmException e) {
            // Captura el error si Java no encuentra el algoritmo SHA-256.

            throw new RuntimeException("Error al generar el hash de la contraseña", e);
            // Lanza un error para avisar que no se pudo generar el hash.
        }
    }

    public static boolean verifyPassword(String passwordIngresada, String passwordHashDB) {
        // Método que verifica si una contraseña ingresada coincide con la contraseña guardada en la base de datos.
        // Recibe la contraseña normal y el hash guardado en SQL Server.

        String passwordIngresadaHash = hashPassword(passwordIngresada);
        // Convierte la contraseña ingresada en hash usando el mismo método hashPassword().

        return passwordIngresadaHash.equals(passwordHashDB);
        // Compara el hash generado con el hash guardado en la base de datos.
        // Si son iguales, devuelve true.
        // Si son diferentes, devuelve false.
    }
}