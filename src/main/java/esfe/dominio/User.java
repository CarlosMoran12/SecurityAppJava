package esfe.dominio; // Indica que esta clase pertenece al paquete "dominio"

public class User { // Clase que representa la entidad Usuario del sistema

    private int id; // Guarda el identificador único del usuario en la base de datos
    private String name; // Guarda el nombre del usuario
    private String passwordHash; // Guarda la contraseña del usuario en formato hash
    private String email; // Guarda el correo electrónico del usuario
    private byte status; // Guarda el estado del usuario: 1 = activo, 0 = inactivo

    public User() {
        // Constructor vacío.
        // Sirve para crear un objeto User sin enviar datos al inicio.
    }

    public User(int id, String name, String passwordHash, String email, byte status) {
        // Constructor con todos los campos del usuario.
        // Se usa cuando ya se tiene toda la información, incluyendo el ID.

        this.id = id; // Asigna el ID recibido al atributo id
        this.name = name; // Asigna el nombre recibido al atributo name
        this.passwordHash = passwordHash; // Asigna la contraseña hasheada al atributo passwordHash
        this.email = email; // Asigna el correo recibido al atributo email
        this.status = status; // Asigna el estado recibido al atributo status
    }

    public User(String name, String passwordHash, String email, byte status) {
        // Constructor sin ID.
        // Se usa normalmente cuando se va a crear un usuario nuevo,
        // porque el ID lo genera automáticamente la base de datos.

        this.name = name; // Asigna el nombre recibido
        this.passwordHash = passwordHash; // Asigna la contraseña recibida
        this.email = email; // Asigna el correo recibido
        this.status = status; // Asigna el estado recibido
    }

    public int getId() {
        return id; // Devuelve el ID del usuario
    }

    public void setId(int id) {
        this.id = id; // Modifica el ID del usuario
    }

    public String getName() {
        return name; // Devuelve el nombre del usuario
    }

    public void setName(String name) {
        this.name = name; // Modifica el nombre del usuario
    }

    public String getPasswordHash() {
        return passwordHash; // Devuelve la contraseña hasheada del usuario
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash; // Modifica la contraseña hasheada del usuario
    }

    public String getEmail() {
        return email; // Devuelve el correo electrónico del usuario
    }

    public void setEmail(String email) {
        this.email = email; // Modifica el correo electrónico del usuario
    }

    public byte getStatus() {
        return status; // Devuelve el estado del usuario
    }

    public void setStatus(byte status) {
        this.status = status; // Modifica el estado del usuario
    }

    @Override
    public String toString() {
        // Convierte el objeto User en texto.
        // Sirve para mostrar o revisar los datos del usuario en consola.

        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", email='" + email + '\'' +
                ", status=" + status +
                '}';
    }
}