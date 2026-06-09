package esfe;

import esfe.dominio.User;
import esfe.persistencia.UserDAO;
import esfe.utils.PasswordHasher;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        String passwordHash = PasswordHasher.hashPassword("123456");

        User user = new User(
                "Carlos Moran",
                passwordHash,
                "carlos" + System.currentTimeMillis() + "@gmail.com",
                (byte) 1
        );

        boolean inserted = userDAO.insert(user);

        if (inserted) {
            System.out.println("Usuario insertado correctamente.");
        } else {
            System.out.println("No se pudo insertar el usuario.");
        }

        List<User> users = userDAO.getAll();

        System.out.println("Lista de usuarios:");

        for (User u : users) {
            System.out.println(u);
        }
    }
}