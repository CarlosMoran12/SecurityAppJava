package esfe; // Indica que esta clase pertenece al paquete principal "esfe"

import esfe.presentacion.LoginForm; // Importa el formulario de inicio de sesión
import esfe.presentacion.MainForm; // Importa el formulario principal del sistema

import javax.swing.*; // Importa las herramientas de Swing para trabajar con interfaces gráficas

public class Main {
    // Clase principal del proyecto.
    // Desde aquí inicia la ejecución del programa.

    public static void main(String[] args) {
        // Método principal de Java.
        // Es el primer método que se ejecuta cuando inicia la aplicación.

        SwingUtilities.invokeLater(() -> {
            // Ejecuta la interfaz gráfica dentro del hilo correcto de Swing.
            // Esto ayuda a que las ventanas funcionen correctamente.

            try {
                // Se usa try porque puede ocurrir un error al cargar el estilo visual del sistema.

                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                // Aplica el estilo visual del sistema operativo.
                // Por ejemplo, hace que los botones y ventanas se vean más parecidos a Windows.

            } catch (Exception ex) {
                // Si ocurre un error al cargar el estilo visual, entra aquí.

                System.out.println("No se pudo cargar el estilo visual del sistema.");
                // Muestra un mensaje en consola, pero el programa sigue funcionando.
            }

            MainForm mainForm = new MainForm();
            // Crea la ventana principal del sistema.

            mainForm.setVisible(true);
            // Muestra la ventana principal.
            // Aunque se muestre primero, el LoginForm aparecerá encima porque es modal.

            LoginForm loginForm = new LoginForm(mainForm);
            // Crea el formulario de inicio de sesión.
            // Se le pasa mainForm para que el login esté relacionado con la ventana principal.

            loginForm.setVisible(true);
            // Muestra el formulario de login.
            // Como es modal, bloquea el uso del sistema hasta iniciar sesión o salir.

            if (mainForm.getUserAutenticate() == null) {
                // Verifica si después del login no hay usuario autenticado.
                // Si es null, significa que el usuario no inició sesión correctamente.

                System.exit(0);
                // Cierra completamente el programa.
            }
        });
    }
}