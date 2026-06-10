package esfe.presentacion; // Indica que esta clase pertenece al paquete "presentacion"

import esfe.dominio.User; // Importa la clase User para guardar el usuario que inició sesión

import javax.swing.*; // Importa los componentes gráficos de Swing

public class MainForm extends JFrame {
    // Clase que representa la ventana principal del sistema.
    // Extiende de JFrame porque es la ventana principal de la aplicación.

    private User userAutenticate;
    // Variable que guarda el usuario que inició sesión correctamente.
    // Se usa para saber quién está usando el sistema.

    public User getUserAutenticate() {
        // Método getter que devuelve el usuario autenticado.

        return userAutenticate;
        // Retorna el usuario que inició sesión.
    }

    public void setUserAutenticate(User userAutenticate) {
        // Método setter que permite guardar o cambiar el usuario autenticado.

        this.userAutenticate = userAutenticate;
        // Asigna el usuario recibido a la variable userAutenticate.
    }

    public MainForm() {
        // Constructor de la ventana principal.

        setTitle("Sistema en Java de escritorio");
        // Coloca el título de la ventana principal.

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Hace que al cerrar la ventana principal se cierre todo el programa.

        setLocationRelativeTo(null);
        // Centra la ventana en la pantalla.
        // En este caso, como después se maximiza, no se nota mucho.

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        // Abre la ventana en pantalla completa o maximizada.

        createMenu();
        // Llama al método que crea la barra de menú del sistema.
    }

    private void createMenu() {
        // Método encargado de crear el menú superior de la aplicación.

        JMenuBar menuBar = new JMenuBar();
        // Crea la barra de menú principal.

        setJMenuBar(menuBar);
        // Asigna la barra de menú a la ventana principal.

        // Menú Perfil
        JMenu menuPerfil = new JMenu("Perfil");
        // Crea el menú llamado "Perfil".

        menuBar.add(menuPerfil);
        // Agrega el menú Perfil a la barra de menú.

        JMenuItem itemChangePassword = new JMenuItem("Cambiar contraseña");
        // Crea una opción dentro del menú Perfil para cambiar contraseña.

        menuPerfil.add(itemChangePassword);
        // Agrega la opción "Cambiar contraseña" al menú Perfil.

        itemChangePassword.addActionListener(e -> {
            // Evento que se ejecuta cuando el usuario hace clic en "Cambiar contraseña".

            ChangePasswordForm changePasswordForm = new ChangePasswordForm(this);
            // Crea una nueva ventana para cambiar contraseña.
            // Se le pasa "this" porque MainForm será la ventana padre.

            changePasswordForm.setVisible(true);
            // Muestra el formulario de cambiar contraseña.
        });

        JMenuItem itemChangeUser = new JMenuItem("Cambiar de usuario");
        // Crea una opción para cerrar la sesión actual y entrar con otro usuario.

        menuPerfil.add(itemChangeUser);
        // Agrega la opción "Cambiar de usuario" al menú Perfil.

        itemChangeUser.addActionListener(e -> {
            // Evento que se ejecuta cuando el usuario hace clic en "Cambiar de usuario".

            this.setUserAutenticate(null);
            // Borra el usuario autenticado actual.
            // Esto simula cerrar sesión.

            LoginForm loginForm = new LoginForm(this);
            // Crea nuevamente el formulario de login.

            loginForm.setVisible(true);
            // Muestra el login para que otro usuario inicie sesión.

            if (this.getUserAutenticate() == null) {
                // Si después del login no hay usuario autenticado,
                // significa que el usuario cerró o no inició sesión.

                System.exit(0);
                // Cierra todo el sistema.
            }
        });

        JMenuItem itemSalir = new JMenuItem("Salir");
        // Crea una opción para salir del sistema.

        menuPerfil.add(itemSalir);
        // Agrega la opción "Salir" al menú Perfil.

        itemSalir.addActionListener(e -> System.exit(0));
        // Cuando se hace clic en "Salir", se cierra completamente el programa.

        // Menú Mantenimiento
        JMenu menuMantenimiento = new JMenu("Mantenimientos");
        // Crea el menú llamado "Mantenimientos".

        menuBar.add(menuMantenimiento);
        // Agrega el menú Mantenimientos a la barra superior.

        JMenuItem itemUsers = new JMenuItem("Usuarios");
        // Crea una opción para abrir el mantenimiento de usuarios.

        menuMantenimiento.add(itemUsers);
        // Agrega la opción "Usuarios" al menú Mantenimientos.

        itemUsers.addActionListener(e -> {
            // Evento que se ejecuta cuando el usuario hace clic en "Usuarios".

            UserReadingForm userReadingForm = new UserReadingForm(this);
            // Crea el formulario donde se muestran los usuarios registrados.

            userReadingForm.setVisible(true);
            // Muestra la ventana de usuarios.
        });
    }
}