package esfe.presentacion; // Indica que esta clase pertenece al paquete "presentacion"

import esfe.dominio.User; // Importa la clase User, que representa a los usuarios del sistema
import esfe.persistencia.UserDAO; // Importa UserDAO para consultar, crear, modificar y eliminar usuarios

import javax.swing.*; // Importa los componentes gráficos de Swing
import javax.swing.table.DefaultTableModel; // Permite manejar el modelo de datos de la tabla
import java.util.List; // Permite trabajar con listas de usuarios

public class UserReadingForm extends JDialog {
    // Clase que representa el formulario para visualizar usuarios.
    // Extiende de JDialog porque es una ventana secundaria que se abre desde MainForm.

    private JPanel mainPanel; // Panel principal del formulario
    private JTextField txtName; // Campo de texto para buscar usuarios por nombre
    private JTable tableUsers; // Tabla donde se mostrarán los usuarios
    private JButton btnCreate; // Botón para crear un nuevo usuario
    private JButton btnUpdate; // Botón para modificar un usuario seleccionado
    private JButton btnDelete; // Botón para eliminar o desactivar un usuario seleccionado

    private UserDAO userDAO; // Objeto que permite acceder a los métodos de la base de datos
    private MainForm mainForm; // Referencia al formulario principal
    private DefaultTableModel tableModel; // Modelo que controla las columnas y filas de la tabla

    public UserReadingForm(MainForm mainForm) {
        // Constructor del formulario.
        // Recibe el MainForm para abrir esta ventana encima de la principal.

        super(mainForm, "Usuarios", true);
        // Llama al constructor de JDialog.
        // mainForm es la ventana padre.
        // "Usuarios" es el título.
        // true indica que será una ventana modal.

        this.mainForm = mainForm;
        // Guarda la referencia del formulario principal.

        this.userDAO = new UserDAO();
        // Crea una instancia de UserDAO para trabajar con los usuarios en la base de datos.

        setContentPane(mainPanel);
        // Indica que el contenido visual del formulario será mainPanel.

        setModal(true);
        // Hace que la ventana sea modal.

        setTitle("Usuarios");
        // Coloca el título de la ventana.

        pack();
        // Ajusta automáticamente el tamaño de la ventana según sus componentes.

        setLocationRelativeTo(mainForm);
        // Centra esta ventana respecto a MainForm.

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        // Permite cerrar esta ventana sin cerrar todo el programa.

        configurarTabla();
        // Configura las columnas de la tabla de usuarios.

        cargarUsuarios();
        // Carga los usuarios desde la base de datos al abrir el formulario.

        txtName.addActionListener(e -> cargarUsuarios());
        // Cuando se presiona Enter en el campo de búsqueda, carga usuarios filtrados por nombre.

        btnCreate.addActionListener(e -> crearUsuario());
        // Cuando se presiona el botón Crear, abre el formulario para registrar un usuario.

        btnUpdate.addActionListener(e -> modificarUsuario());
        // Cuando se presiona el botón Modificar, abre el formulario con los datos del usuario seleccionado.

        btnDelete.addActionListener(e -> eliminarUsuario());
        // Cuando se presiona el botón Eliminar, desactiva el usuario seleccionado.
    }

    private void configurarTabla() {
        // Método encargado de preparar la tabla donde se mostrarán los usuarios.

        tableModel = new DefaultTableModel();
        // Crea el modelo de la tabla.

        tableModel.addColumn("Id");
        // Agrega la columna para mostrar el ID del usuario.

        tableModel.addColumn("Nombre");
        // Agrega la columna para mostrar el nombre del usuario.

        tableModel.addColumn("Email");
        // Agrega la columna para mostrar el correo del usuario.

        tableModel.addColumn("Estado");
        // Agrega la columna para mostrar si el usuario está activo o inactivo.

        tableUsers.setModel(tableModel);
        // Asigna el modelo creado a la tabla tableUsers.
    }

    private void cargarUsuarios() {
        // Método que carga usuarios desde la base de datos y los muestra en la tabla.

        try {
            // Se usa try para capturar errores que puedan ocurrir al consultar la base de datos.

            tableModel.setRowCount(0);
            // Limpia la tabla antes de volver a cargar los datos.

            String name = txtName.getText().trim();
            // Obtiene el texto escrito en el campo de búsqueda.
            // trim() elimina espacios al inicio y al final.

            List<User> users = userDAO.searchByName(name);
            // Busca usuarios activos cuyo nombre coincida con el texto ingresado.

            for (User user : users) {
                // Recorre la lista de usuarios encontrados.

                Object[] row = new Object[4];
                // Crea una fila con 4 columnas: Id, Nombre, Email y Estado.

                row[0] = user.getId();
                // Coloca el ID del usuario en la primera columna.

                row[1] = user.getName();
                // Coloca el nombre del usuario en la segunda columna.

                row[2] = user.getEmail();
                // Coloca el email del usuario en la tercera columna.

                row[3] = user.getStatus() == 1 ? "Activo" : "Inactivo";
                // Si status es 1 muestra "Activo", de lo contrario muestra "Inactivo".

                tableModel.addRow(row);
                // Agrega la fila a la tabla.
            }

        } catch (Exception ex) {
            // Captura cualquier error que ocurra al cargar los usuarios.

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Sistema",
                    JOptionPane.ERROR_MESSAGE
            );
            // Muestra el error en una ventana.
        }
    }

    private void crearUsuario() {
        // Método que abre el formulario para crear un nuevo usuario.

        UserWriteForm userWriteForm = new UserWriteForm(mainForm);
        // Crea el formulario UserWriteForm en modo creación.

        userWriteForm.setVisible(true);
        // Muestra el formulario para crear usuario.

        cargarUsuarios();
        // Cuando se cierra el formulario, vuelve a cargar la tabla para mostrar cambios.
    }

    private void modificarUsuario() {
        // Método que permite modificar un usuario seleccionado en la tabla.

        int selectedRow = tableUsers.getSelectedRow();
        // Obtiene la fila seleccionada en la tabla.

        if (selectedRow == -1) {
            // Si selectedRow es -1, significa que no se seleccionó ninguna fila.

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un usuario.",
                    "Sistema",
                    JOptionPane.WARNING_MESSAGE
            );
            // Muestra una advertencia indicando que se debe seleccionar un usuario.

            return;
            // Detiene el método para no continuar.
        }

        int id = Integer.parseInt(tableUsers.getValueAt(selectedRow, 0).toString());
        // Obtiene el ID del usuario seleccionado desde la primera columna de la tabla.

        UserWriteForm userWriteForm = new UserWriteForm(mainForm, id);
        // Crea el formulario UserWriteForm en modo edición, enviando el ID del usuario.

        userWriteForm.setVisible(true);
        // Muestra el formulario para modificar usuario.

        cargarUsuarios();
        // Recarga la tabla después de cerrar el formulario.
    }

    private void eliminarUsuario() {
        // Método que elimina o desactiva un usuario seleccionado.

        int selectedRow = tableUsers.getSelectedRow();
        // Obtiene la fila seleccionada en la tabla.

        if (selectedRow == -1) {
            // Verifica si no se seleccionó ningún usuario.

            JOptionPane.showMessageDialog(
                    this,
                    "Debe seleccionar un usuario.",
                    "Sistema",
                    JOptionPane.WARNING_MESSAGE
            );
            // Muestra mensaje de advertencia.

            return;
            // Detiene el método.
        }

        int id = Integer.parseInt(tableUsers.getValueAt(selectedRow, 0).toString());
        // Obtiene el ID del usuario seleccionado.

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro que desea eliminar este usuario?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );
        // Muestra una ventana de confirmación antes de eliminar.

        if (confirm == JOptionPane.YES_OPTION) {
            // Si el usuario confirma que sí desea eliminar.

            try {
                // Se usa try para capturar errores al eliminar el usuario.

                int result = userDAO.delete(id);
                // Llama al método delete() de UserDAO.
                // En este proyecto no borra físicamente, solo cambia status a 0.

                if (result > 0) {
                    // Si result es mayor que 0, significa que se actualizó correctamente.

                    JOptionPane.showMessageDialog(
                            this,
                            "Usuario eliminado correctamente.",
                            "Sistema",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                    // Muestra mensaje de éxito.

                    cargarUsuarios();
                    // Recarga la tabla para quitar el usuario desactivado de la lista.
                }

            } catch (Exception ex) {
                // Captura errores durante la eliminación.

                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Sistema",
                        JOptionPane.ERROR_MESSAGE
                );
                // Muestra el error en pantalla.
            }
        }
    }
}