package esfe.utils; // Indica que esta clase pertenece al paquete "utils"

public class CBOption {
    // Clase auxiliar para guardar opciones de un ComboBox.
    // Sirve cuando queremos mostrar un texto al usuario,
    // pero guardar internamente un valor numérico.

    private int value;
    // Guarda el valor real de la opción.
    // Por ejemplo: 1 para Activo, 0 para Inactivo.

    private String text;
    // Guarda el texto que se mostrará en el ComboBox.
    // Por ejemplo: "Activo" o "Inactivo".

    public CBOption() {
        // Constructor vacío.
        // Permite crear un objeto CBOption sin datos iniciales.
    }

    public CBOption(int value, String text) {
        // Constructor con parámetros.
        // Permite crear una opción enviando el valor y el texto.

        this.value = value;
        // Asigna el valor recibido al atributo value.

        this.text = text;
        // Asigna el texto recibido al atributo text.
    }

    public int getValue() {
        // Devuelve el valor interno de la opción.

        return value;
    }

    public void setValue(int value) {
        // Modifica el valor interno de la opción.

        this.value = value;
    }

    public String getText() {
        // Devuelve el texto visible de la opción.

        return text;
    }

    public void setText(String text) {
        // Modifica el texto visible de la opción.

        this.text = text;
    }

    @Override
    public String toString() {
        // Este método define qué texto se mostrará cuando el objeto se use en un ComboBox.
        // Aunque el objeto tenga value y text, visualmente solo se mostrará text.

        return text;
    }
}