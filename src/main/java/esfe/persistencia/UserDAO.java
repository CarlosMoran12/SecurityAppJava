package esfe.persistencia; // Indica que esta clase pertenece al paquete "persistencia"

import esfe.dominio.User; // Importa la clase User, que representa a los usuarios del sistema
import esfe.utils.PasswordHasher; // Importa la clase que permite encriptar y verificar contraseñas

import java.sql.Connection; // Permite manejar la conexión con la base de datos
import java.sql.PreparedStatement; // Permite preparar consultas SQL de forma segura
import java.sql.ResultSet; // Permite leer los resultados de una consulta SELECT
import java.util.ArrayList; // Permite crear listas dinámicas
import java.util.List; // Permite trabajar con listas de usuarios

public class UserDAO { // Clase encargada de hacer operaciones con la tabla Users

    public User authenticate(User user) throws Exception {
        // Método que sirve para iniciar sesión.
        // Recibe un usuario con email y contraseña, y verifica si existe en la base de datos.

        User userAut = null;
        // Esta variable guardará el usuario autenticado si las credenciales son correctas.
        // Si no son correctas, se queda en null.

        String sql = "SELECT id, name, email, passwordHash, status FROM Users WHERE email = ? AND status = 1";
        // Consulta SQL que busca un usuario activo por su email.
        // El signo ? se reemplaza luego por el email ingresado.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre la conexión con la base de datos.
            // Prepara la consulta SQL para evitar errores o inyección SQL.

            ps.setString(1, user.getEmail());
            // Coloca el email del usuario en el primer signo ? de la consulta.

            try (ResultSet rs = ps.executeQuery()) {
                // Ejecuta la consulta SELECT y guarda los resultados en rs.

                if (rs.next()) {
                    // Si encontró un usuario con ese email activo, entra aquí.

                    String passwordHashDB = rs.getString("passwordHash");
                    // Obtiene la contraseña hasheada guardada en la base de datos.

                    boolean passwordCorrecta = PasswordHasher.verifyPassword(
                            user.getPasswordHash(),
                            passwordHashDB
                    );
                    // Verifica si la contraseña ingresada coincide con el hash guardado.

                    if (passwordCorrecta) {
                        // Si la contraseña es correcta, crea el usuario autenticado.

                        userAut = new User();

                        userAut.setId(rs.getInt("id")); // Guarda el ID del usuario
                        userAut.setName(rs.getString("name")); // Guarda el nombre del usuario
                        userAut.setEmail(rs.getString("email")); // Guarda el email del usuario
                        userAut.setPasswordHash(passwordHashDB); // Guarda el hash de la contraseña
                        userAut.setStatus(rs.getByte("status")); // Guarda el estado del usuario
                    }
                }
            }
        }

        return userAut;
        // Devuelve el usuario autenticado.
        // Si el login falló, devuelve null.
    }

    public List<User> searchByName(String name) throws Exception {
        // Método que busca usuarios activos por nombre.

        List<User> users = new ArrayList<>();
        // Lista donde se guardarán los usuarios encontrados.

        String sql = """
                SELECT id, name, email, passwordHash, status
                FROM Users
                WHERE status = 1 AND name LIKE ?
                ORDER BY id DESC
                """;
        // Consulta SQL que busca usuarios activos cuyo nombre se parezca al texto ingresado.
        // ORDER BY id DESC muestra primero los usuarios más recientes.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara la consulta.

            ps.setString(1, "%" + name + "%");
            // Coloca el texto de búsqueda.
            // Los signos % permiten buscar coincidencias parciales.

            try (ResultSet rs = ps.executeQuery()) {
                // Ejecuta la consulta SELECT.

                while (rs.next()) {
                    // Recorre todos los usuarios encontrados.

                    User user = new User();

                    user.setId(rs.getInt("id")); // Obtiene el ID del usuario
                    user.setName(rs.getString("name")); // Obtiene el nombre del usuario
                    user.setEmail(rs.getString("email")); // Obtiene el email del usuario
                    user.setPasswordHash(rs.getString("passwordHash")); // Obtiene la contraseña hasheada
                    user.setStatus(rs.getByte("status")); // Obtiene el estado del usuario

                    users.add(user);
                    // Agrega el usuario a la lista.
                }
            }
        }

        return users;
        // Devuelve la lista de usuarios encontrados.
    }

    public User getById(int id) throws Exception {
        // Método que busca un usuario por su ID.

        User user = null;
        // Aquí se guardará el usuario encontrado.
        // Si no existe, se queda en null.

        String sql = "SELECT id, name, email, passwordHash, status FROM Users WHERE id = ?";
        // Consulta SQL para buscar un usuario por ID.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara la consulta.

            ps.setInt(1, id);
            // Coloca el ID recibido en el signo ?.

            try (ResultSet rs = ps.executeQuery()) {
                // Ejecuta la consulta.

                if (rs.next()) {
                    // Si encontró el usuario, crea el objeto User.

                    user = new User();

                    user.setId(rs.getInt("id")); // Asigna el ID
                    user.setName(rs.getString("name")); // Asigna el nombre
                    user.setEmail(rs.getString("email")); // Asigna el email
                    user.setPasswordHash(rs.getString("passwordHash")); // Asigna el hash
                    user.setStatus(rs.getByte("status")); // Asigna el estado
                }
            }
        }

        return user;
        // Devuelve el usuario encontrado o null si no existe.
    }

    public int create(User user) throws Exception {
        // Método que crea un nuevo usuario en la base de datos.

        int result;
        // Guarda cuántas filas fueron insertadas.

        String sql = "INSERT INTO Users (name, email, passwordHash, status) VALUES (?, ?, ?, ?)";
        // Consulta SQL para insertar un nuevo usuario.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara el INSERT.

            ps.setString(1, user.getName());
            // Coloca el nombre del usuario.

            ps.setString(2, user.getEmail());
            // Coloca el email del usuario.

            ps.setString(3, PasswordHasher.hashPassword(user.getPasswordHash()));
            // Hashea la contraseña antes de guardarla en la base de datos.

            ps.setByte(4, user.getStatus());
            // Coloca el estado del usuario: 1 activo, 0 inactivo.

            result = ps.executeUpdate();
            // Ejecuta el INSERT y devuelve cuántas filas fueron afectadas.
        }

        return result;
        // Devuelve el resultado de la inserción.
        // Si es mayor que 0, significa que se creó correctamente.
    }

    public int update(User user, boolean cambiarPassword) throws Exception {
        // Método que actualiza los datos de un usuario.
        // El parámetro cambiarPassword indica si también se cambiará la contraseña.

        int result;
        // Guarda cuántas filas fueron modificadas.

        String sql;
        // Aquí se guardará la consulta SQL que se usará.

        if (cambiarPassword) {
            // Si se quiere cambiar la contraseña, se incluye passwordHash en el UPDATE.

            sql = "UPDATE Users SET name = ?, email = ?, passwordHash = ?, status = ? WHERE id = ?";
        } else {
            // Si no se quiere cambiar la contraseña, solo se actualizan nombre, email y estado.

            sql = "UPDATE Users SET name = ?, email = ?, status = ? WHERE id = ?";
        }

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara la consulta UPDATE.

            ps.setString(1, user.getName());
            // Coloca el nuevo nombre del usuario.

            ps.setString(2, user.getEmail());
            // Coloca el nuevo email del usuario.

            if (cambiarPassword) {
                // Si se cambiará la contraseña:

                ps.setString(3, PasswordHasher.hashPassword(user.getPasswordHash()));
                // Hashea y coloca la nueva contraseña.

                ps.setByte(4, user.getStatus());
                // Coloca el estado del usuario.

                ps.setInt(5, user.getId());
                // Coloca el ID del usuario que se va a actualizar.

            } else {
                // Si no se cambiará la contraseña:

                ps.setByte(3, user.getStatus());
                // Coloca el estado del usuario.

                ps.setInt(4, user.getId());
                // Coloca el ID del usuario que se va a actualizar.
            }

            result = ps.executeUpdate();
            // Ejecuta el UPDATE.
        }

        return result;
        // Devuelve cuántas filas fueron modificadas.
    }

    public int delete(int id) throws Exception {
        // Método para eliminar un usuario de forma lógica.
        // No borra el registro de la base, solo cambia status a 0.

        int result;
        // Guarda cuántas filas fueron modificadas.

        String sql = "UPDATE Users SET status = 0 WHERE id = ?";
        // Consulta que desactiva al usuario.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara la consulta.

            ps.setInt(1, id);
            // Coloca el ID del usuario que se quiere desactivar.

            result = ps.executeUpdate();
            // Ejecuta el UPDATE.
        }

        return result;
        // Devuelve cuántas filas fueron afectadas.
    }

    public int changePassword(String email, String newPassword) throws Exception {
        // Método que cambia la contraseña de un usuario activo usando su email.

        int result;
        // Guarda cuántas filas fueron modificadas.

        String sql = "UPDATE Users SET passwordHash = ? WHERE email = ? AND status = 1";
        // Consulta SQL que actualiza la contraseña solo si el usuario está activo.

        try (Connection connection = ConnectionManager.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {
            // Abre conexión y prepara la consulta.

            ps.setString(1, PasswordHasher.hashPassword(newPassword));
            // Hashea la nueva contraseña antes de guardarla.

            ps.setString(2, email);
            // Coloca el email del usuario al que se le cambiará la contraseña.

            result = ps.executeUpdate();
            // Ejecuta el UPDATE.
        }

        return result;
        // Devuelve cuántas filas fueron modificadas.
    }
}