package esfe.presentacion; // Indica que esta clase pertenece al paquete "presentacion"

import esfe.dominio.User; // Importa la clase User, que representa al usuario del sistema
import esfe.persistencia.UserDAO; // Importa UserDAO para poder validar el inicio de sesión con la base de datos

import javax.swing.*; // Importa los componentes gráficos de Swing
import java.awt.event.WindowAdapter; // Permite controlar eventos de la ventana
import java.awt.event.WindowEvent; // Representa eventos relacionados con la ventana

public class LoginForm extends JDialog {
    // Clase que representa el formulario de inicio de sesión.
    // Extiende de JDialog porque es una ventana secundaria/modal.

    private JPanel mainPanel; // Panel principal del formulario
    private JTextField txtEmail; // Campo donde el usuario escribe su email
    private JPasswordField txtPassword; // Campo donde el usuario escribe su contraseña de forma oculta
    private JButton btnLogin; // Botón para iniciar sesión
    private JButton btnSalir; // Botón para salir del sistema

    private UserDAO userDAO; // Objeto que permite consultar usuarios en la base de datos
    private MainForm mainForm; // Referencia al formulario principal del sistema

    public LoginForm(MainForm mainForm) {
        // Constructor del formulario LoginForm.
        // Recibe el MainForm para abrir el login encima de la ventana principal.

        super(mainForm, "Login", true);
        // Llama al constructor de JDialog.
        // mainForm es la ventana padre.
        // "Login" es el título de la ventana.
        // true indica que será modal, o sea, no deja usar la ventana principal hasta cerrar el login.

        this.mainForm = mainForm;
        // Guarda la referencia del formulario principal.

        this.userDAO = new UserDAO();
        // Crea una instancia de UserDAO para poder usar el método authenticate().

        setContentPane(mainPanel);
        // Define que el contenido visual del formulario será mainPanel.

        setModal(true);
        // Hace que la ventana sea modal.

        setTitle("Login");
        // Coloca el título de la ventana.

        pack();
        // Ajusta automáticamente el tamaño de la ventana según sus componentes.

        setLocationRelativeTo(mainForm);
        // Centra el formulario de login respecto al formulario principal.

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        // Evita que el usuario cierre la ventana con la X sin controlar la acción.

        btnSalir.addActionListener(e -> System.exit(0));
        // Cuando se presiona el botón Salir, se cierra completamente el programa.

        btnLogin.addActionListener(e -> login());
        // Cuando se presiona el botón Login, se ejecuta el método login().

        addWindowListener(new WindowAdapter() {
            // Agrega un evento para controlar cuando el usuario intenta cerrar la ventana.

            @Override
            public void windowClosing(WindowEvent e) {
                // Este método se ejecuta cuando el usuario presiona la X de la ventana.

                System.exit(0);
                // Cierra completamente el sistema.
            }
        });
    }

    private void login() {
        // Método encargado de validar el email y la contraseña ingresados.

        try {
            // Se usa try para capturar errores que puedan ocurrir al consultar la base de datos.

            String email = txtEmail.getText().trim();
            // Obtiene el email escrito por el usuario.
            // trim() elimina espacios al inicio y al final.

            String password = new String(txtPassword.getPassword()).trim();
            // Obtiene la contraseña escrita por el usuario.
            // getPassword() devuelve caracteres, por eso se convierte a String.

            if (email.isEmpty() || password.isEmpty()) {
                // Verifica si el email o la contraseña están vacíos.

                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar email y contraseña.",
                        "Login",
                        JOptionPane.WARNING_MESSAGE
                );
                // Muestra un mensaje de advertencia si faltan datos.

                return;
                // Detiene el método para no continuar con el login.
            }

            User user = new User();
            // Crea un objeto User para guardar temporalmente los datos ingresados.

            user.setEmail(email);
            // Asigna el email ingresado al objeto user.

            user.setPasswordHash(password);
            // Asigna la contraseña ingresada.
            // Aunque el atributo se llama passwordHash, aquí todavía es la contraseña normal.
            // Luego UserDAO se encarga de verificarla contra el hash de la base de datos.

            User userAut = userDAO.authenticate(user);
            // Llama al método authenticate() de UserDAO.
            // Este método busca el usuario por email y verifica la contraseña.

            if (userAut != null && userAut.getId() > 0) {
                // Si userAut no es null y tiene un ID válido, significa que el login fue correcto.

                this.mainForm.setUserAutenticate(userAut);
                // Guarda el usuario autenticado dentro del MainForm.

                this.dispose();
                // Cierra el formulario de login.

            } else {
                // Si no se encontró el usuario o la contraseña es incorrecta.

                JOptionPane.showMessageDialog(
                        this,
                        "Email y password incorrecto.",
                        "Login",
                        JOptionPane.WARNING_MESSAGE
                );
                // Muestra mensaje de error de credenciales.
            }

        } catch (Exception ex) {
            // Captura cualquier error que ocurra durante el proceso de login.

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );
            // Muestra el mensaje del error en pantalla.
        }
    }
}