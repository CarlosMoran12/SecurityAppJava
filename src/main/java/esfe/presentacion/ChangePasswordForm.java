package esfe.presentacion; // Indica que esta clase pertenece al paquete "presentacion"

import esfe.persistencia.UserDAO; // Importa UserDAO para poder cambiar la contraseña en la base de datos

import javax.swing.*; // Importa las clases de Swing para crear formularios y componentes gráficos

public class ChangePasswordForm extends JDialog {
    // Esta clase representa el formulario para cambiar la contraseña.
    // Extiende de JDialog porque es una ventana secundaria que se abre sobre MainForm.

    private JPanel mainPanel; // Panel principal del formulario
    private JTextField txtEmail; // Caja de texto donde se muestra o escribe el email del usuario
    private JPasswordField txtPassword; // Campo para escribir la nueva contraseña de forma oculta
    private JButton btnChangePassword; // Botón para confirmar el cambio de contraseña

    private UserDAO userDAO; // Objeto que permite acceder a los métodos de la base de datos relacionados con usuarios

    public ChangePasswordForm(MainForm mainForm) {
        // Constructor del formulario.
        // Recibe el MainForm para abrir esta ventana encima de la ventana principal.

        super(mainForm, "Cambiar contraseña", true);
        // Llama al constructor de JDialog.
        // mainForm indica cuál es la ventana padre.
        // "Cambiar contraseña" es el título de la ventana.
        // true indica que la ventana será modal, o sea, bloquea la ventana principal mientras está abierta.

        this.userDAO = new UserDAO();
        // Crea una instancia de UserDAO para poder usar el método changePassword().

        setContentPane(mainPanel);
        // Indica que el contenido visual del formulario será el panel mainPanel creado en el archivo .form.

        setModal(true);
        // Hace que esta ventana sea modal.

        setTitle("Cambiar contraseña");
        // Coloca el título de la ventana.

        pack();
        // Ajusta el tamaño de la ventana automáticamente según los componentes que contiene.

        setLocationRelativeTo(mainForm);
        // Centra esta ventana respecto al formulario principal.

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        // Permite cerrar solo esta ventana sin cerrar todo el programa.

        if (mainForm.getUserAutenticate() != null) {
            // Verifica si hay un usuario autenticado en el sistema.

            txtEmail.setText(mainForm.getUserAutenticate().getEmail());
            // Si hay un usuario autenticado, coloca automáticamente su email en el campo txtEmail.
        }

        btnChangePassword.addActionListener(e -> changePassword());
        // Cuando se presiona el botón, ejecuta el método changePassword().
    }

    private void changePassword() {
        // Método que valida los datos y cambia la contraseña del usuario.

        try {
            // Se usa try para capturar cualquier error que pueda ocurrir al trabajar con la base de datos.

            String email = txtEmail.getText().trim();
            // Obtiene el email escrito en el campo txtEmail.
            // trim() elimina espacios al inicio y al final.

            String newPassword = new String(txtPassword.getPassword()).trim();
            // Obtiene la nueva contraseña escrita en el campo txtPassword.
            // getPassword() devuelve un arreglo de caracteres, por eso se convierte a String.

            if (email.isEmpty() || newPassword.isEmpty()) {
                // Verifica si el email o la nueva contraseña están vacíos.

                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar el email y la nueva contraseña.",
                        "Campos obligatorios",
                        JOptionPane.WARNING_MESSAGE
                );
                // Muestra una advertencia indicando que faltan datos.

                return;
                // Detiene el método para no continuar si hay campos vacíos.
            }

            int result = userDAO.changePassword(email, newPassword);
            // Llama al método changePassword() de UserDAO.
            // Este método actualiza la contraseña en la base de datos.
            // result guarda cuántas filas fueron afectadas.

            if (result > 0) {
                // Si result es mayor que 0, significa que la contraseña se actualizó correctamente.

                JOptionPane.showMessageDialog(
                        this,
                        "Contraseña actualizada correctamente.",
                        "Sistema",
                        JOptionPane.INFORMATION_MESSAGE
                );
                // Muestra mensaje de éxito.

                dispose();
                // Cierra el formulario después de cambiar la contraseña.

            } else {
                // Si result es 0, significa que no se encontró un usuario activo con ese email.

                JOptionPane.showMessageDialog(
                        this,
                        "No se encontró un usuario activo con ese email.",
                        "Sistema",
                        JOptionPane.WARNING_MESSAGE
                );
                // Muestra mensaje de advertencia.
            }

        } catch (Exception ex) {
            // Captura cualquier error que ocurra durante el proceso.

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );
            // Muestra el mensaje del error en una ventana.
        }
    }
}