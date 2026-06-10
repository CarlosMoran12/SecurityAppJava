package esfe.persistencia; // Indica que esta clase pertenece al paquete "persistencia"

import esfe.dominio.User; // Importa la clase User para crear un usuario de prueba
import org.junit.jupiter.api.Test; // Importa la anotación @Test de JUnit para indicar que el método es una prueba

import static org.junit.jupiter.api.Assertions.assertTrue;
// Importa assertTrue, que sirve para comprobar que una condición sea verdadera

public class UserDAOTest {
    // Clase de prueba para verificar que los métodos de UserDAO funcionan correctamente.
    // En este caso, se prueba la creación de un usuario en la base de datos.

    @Test
        // Indica que el método createUser() es una prueba unitaria.
        // JUnit puede ejecutar este método automáticamente como test.

    void createUser() throws Exception {
        // Método de prueba para crear un usuario.
        // throws Exception permite manejar errores que puedan ocurrir al conectar o insertar en la base de datos.

        UserDAO userDAO = new UserDAO();
        // Crea una instancia de UserDAO.
        // UserDAO contiene los métodos para trabajar con la tabla Users.

        User user = new User();
        // Crea un nuevo objeto User vacío.

        user.setName("admin");
        // Asigna el nombre del usuario de prueba.

        user.setEmail("admin" + System.currentTimeMillis() + "@gmail.com");
        // Asigna un email único al usuario.
        // System.currentTimeMillis() agrega un número basado en la hora actual.
        // Esto evita errores por correo duplicado en la base de datos.

        user.setPasswordHash("12345");
        // Asigna la contraseña del usuario.
        // Aunque el campo se llama passwordHash, aquí se envía la contraseña normal.
        // Luego UserDAO.create() se encarga de convertirla en hash antes de guardarla.

        user.setStatus((byte) 1);
        // Asigna el estado del usuario.
        // 1 significa activo.

        int result = userDAO.create(user);
        // Llama al método create() de UserDAO para insertar el usuario en la base de datos.
        // result guarda cuántas filas fueron afectadas.

        assertTrue(result > 0);
        // Verifica que result sea mayor que 0.
        // Si es mayor que 0, significa que el usuario se insertó correctamente.
        // Si no, la prueba falla.
    }
}