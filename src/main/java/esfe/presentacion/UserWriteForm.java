package esfe.presentacion; // Indica que esta clase pertenece al paquete "presentacion"

import esfe.dominio.User; // Importa la clase User, que representa a un usuario del sistema
import esfe.persistencia.UserDAO; // Importa UserDAO para crear, buscar y actualizar usuarios en la base de datos

import javax.swing.*; // Importa los componentes gráficos de Swing

public class UserWriteForm extends JDialog {
    // Clase que representa el formulario para crear o modificar usuarios.
    // Extiende de JDialog porque es una ventana secundaria que se abre desde UserReadingForm.

    private JPanel mainPanel; // Panel principal del formulario
    private JTextField txtName; // Campo de texto para escribir el nombre del usuario
    private JTextField txtEmail; // Campo de texto para escribir el correo del usuario
    private JPasswordField txtPassword; // Campo para escribir la contraseña de forma oculta
    private JComboBox cbStatus; // ComboBox para seleccionar el estado del usuario: Activo o Inactivo
    private JButton btnOk; // Botón para guardar la información del usuario
    private JButton btnCancel; // Botón para cancelar y cerrar el formulario

    private UserDAO userDAO; // Objeto que permite acceder a los métodos de la base de datos
    private int userId; // Guarda el ID del usuario que se va a modificar. Si es 0, significa que es un usuario nuevo.

    public UserWriteForm(MainForm mainForm) {
        // Constructor usado para crear un usuario nuevo.

        super(mainForm, "Crear usuario", true);
        // Llama al constructor de JDialog.
        // mainForm es la ventana padre.
        // "Crear usuario" es el título de la ventana.
        // true indica que será una ventana modal.

        this.userDAO = new UserDAO();
        // Crea una instancia de UserDAO para poder guardar el usuario en la base de datos.

        this.userId = 0;
        // Como userId es 0, el formulario sabe que se va a crear un usuario nuevo.

        iniciarFormulario(mainForm);
        // Configura la ventana y sus eventos.

        cbStatus.setSelectedIndex(0);
        // Selecciona por defecto la primera opción del ComboBox, que es "Activo".
    }

    public UserWriteForm(MainForm mainForm, int userId) {
        // Constructor usado para modificar un usuario existente.
        // Recibe el ID del usuario que se va a editar.

        super(mainForm, "Modificar usuario", true);
        // Crea la ventana modal con el título "Modificar usuario".

        this.userDAO = new UserDAO();
        // Crea una instancia de UserDAO para consultar y actualizar el usuario.

        this.userId = userId;
        // Guarda el ID del usuario que se va a modificar.

        iniciarFormulario(mainForm);
        // Configura la ventana y sus eventos.

        cargarUsuario();
        // Carga los datos del usuario seleccionado desde la base de datos.
    }

    private void iniciarFormulario(MainForm mainForm) {
        // Método que configura el formulario.

        configurarComboStatus();
        // Llena el ComboBox con las opciones de estado.

        setContentPane(mainPanel);
        // Indica que el contenido visual del formulario será mainPanel.

        setModal(true);
        // Hace que la ventana sea modal.

        pack();
        // Ajusta automáticamente el tamaño de la ventana según sus componentes.

        setLocationRelativeTo(mainForm);
        // Centra esta ventana respecto al formulario principal.

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        // Permite cerrar esta ventana sin cerrar todo el programa.

        btnOk.addActionListener(e -> guardar());
        // Cuando se presiona el botón OK, se ejecuta el método guardar().

        btnCancel.addActionListener(e -> dispose());
        // Cuando se presiona Cancelar, se cierra el formulario.
    }

    private void configurarComboStatus() {
        // Método que configura las opciones del ComboBox de estado.

        cbStatus.removeAllItems();
        // Limpia cualquier opción que ya tenga el ComboBox.

        cbStatus.addItem("Activo");
        // Agrega la opción Activo.

        cbStatus.addItem("Inactivo");
        // Agrega la opción Inactivo.
    }

    private void cargarUsuario() {
        // Método que carga los datos de un usuario existente para poder modificarlo.

        try {
            // Se usa try para capturar errores al consultar la base de datos.

            User user = userDAO.getById(userId);
            // Busca el usuario en la base de datos usando su ID.

            if (user != null) {
                // Si el usuario existe, coloca sus datos en los campos del formulario.

                txtName.setText(user.getName());
                // Coloca el nombre del usuario en el campo txtName.

                txtEmail.setText(user.getEmail());
                // Coloca el email del usuario en el campo txtEmail.

                txtPassword.setText("");
                // Deja la contraseña vacía por seguridad.
                // Si el usuario escribe una nueva contraseña, se actualizará.
                // Si la deja vacía, la contraseña actual no cambia.

                if (user.getStatus() == 1) {
                    // Si el estado del usuario es 1, significa que está activo.

                    cbStatus.setSelectedItem("Activo");
                    // Selecciona la opción Activo.

                } else {
                    // Si el estado no es 1, se toma como inactivo.

                    cbStatus.setSelectedItem("Inactivo");
                    // Selecciona la opción Inactivo.
                }
            }

        } catch (Exception ex) {
            // Captura cualquier error que ocurra al cargar el usuario.

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );
            // Muestra el error en una ventana.
        }
    }

    private void guardar() {
        // Método que guarda un usuario nuevo o actualiza uno existente.

        try {
            // Se usa try para capturar errores al guardar en la base de datos.

            String name = txtName.getText().trim();
            // Obtiene el nombre escrito y elimina espacios al inicio y al final.

            String email = txtEmail.getText().trim();
            // Obtiene el email escrito y elimina espacios al inicio y al final.

            String password = new String(txtPassword.getPassword()).trim();
            // Obtiene la contraseña escrita en el campo password.
            // getPassword() devuelve caracteres, por eso se convierte a String.

            if (name.isEmpty() || email.isEmpty()) {
                // Verifica si el nombre o el email están vacíos.

                JOptionPane.showMessageDialog(
                        this,
                        "Debe ingresar nombre y email.",
                        "Campos obligatorios",
                        JOptionPane.WARNING_MESSAGE
                );
                // Muestra una advertencia indicando que faltan campos obligatorios.

                return;
                // Detiene el método para no guardar datos incompletos.
            }

            byte status;
            // Variable donde se guardará el estado del usuario.

            if (cbStatus.getSelectedItem() != null &&
                    cbStatus.getSelectedItem().toString().equals("Activo")) {
                // Verifica si el estado seleccionado es "Activo".

                status = 1;
                // Si está activo, se guarda como 1.

            } else {
                // Si no es activo, se toma como inactivo.

                status = 0;
                // Si está inactivo, se guarda como 0.
            }

            User user = new User();
            // Crea un objeto User para guardar los datos del formulario.

            user.setName(name);
            // Asigna el nombre al objeto usuario.

            user.setEmail(email);
            // Asigna el email al objeto usuario.

            user.setPasswordHash(password);
            // Asigna la contraseña al objeto usuario.
            // Luego UserDAO se encarga de convertirla en hash antes de guardarla.

            user.setStatus(status);
            // Asigna el estado al objeto usuario.

            int result;
            // Variable que guardará cuántas filas fueron afectadas en la base de datos.

            if (userId == 0) {
                // Si userId es 0, significa que se está creando un usuario nuevo.

                if (password.isEmpty()) {
                    // Para crear un usuario nuevo, la contraseña es obligatoria.

                    JOptionPane.showMessageDialog(
                            this,
                            "Debe ingresar una contraseña.",
                            "Campos obligatorios",
                            JOptionPane.WARNING_MESSAGE
                    );
                    // Muestra advertencia si no se escribió contraseña.

                    return;
                    // Detiene el método para no crear usuario sin contraseña.
                }

                result = userDAO.create(user);
                // Llama al método create() para insertar el usuario en la base de datos.

            } else {
                // Si userId no es 0, significa que se está modificando un usuario existente.

                user.setId(userId);
                // Asigna el ID del usuario que se va a modificar.

                boolean cambiarPassword = !password.isEmpty();
                // Si el campo contraseña no está vacío, se cambiará la contraseña.
                // Si está vacío, la contraseña actual se mantiene igual.

                result = userDAO.update(user, cambiarPassword);
                // Llama al método update() para actualizar el usuario.
            }

            if (result > 0) {
                // Si result es mayor que 0, significa que se guardó correctamente.

                JOptionPane.showMessageDialog(
                        this,
                        "Usuario guardado correctamente.",
                        "Sistema",
                        JOptionPane.INFORMATION_MESSAGE
                );
                // Muestra mensaje de éxito.

                dispose();
                // Cierra el formulario después de guardar.
            }

        } catch (Exception ex) {
            // Captura cualquier error que ocurra al guardar o actualizar.

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );
            // Muestra el error en una ventana.
        }
    }
}