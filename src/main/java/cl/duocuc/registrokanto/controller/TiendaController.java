package cl.duocuc.registrokanto.controller;

import cl.duocuc.registrokanto.app.AppNavigator;
import cl.duocuc.registrokanto.app.Sesion;
import cl.duocuc.registrokanto.dao.BallsDAOJdbc;
import cl.duocuc.registrokanto.dao.EntrenadorDAOJdbc;
import cl.duocuc.registrokanto.dao.PersistenciaException;
import cl.duocuc.registrokanto.model.Ball;
import cl.duocuc.registrokanto.model.Entrenador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.StringConverter;

import java.io.InputStream;
import java.net.URL;
import java.util.List;

public class TiendaController {

    // ===== DAOs (Paso 1) =====
    private final BallsDAOJdbc ballsDAO = new BallsDAOJdbc();
    private final EntrenadorDAOJdbc entrenadorDAO = new EntrenadorDAOJdbc();

    // ===== Reglas del descuento (Paso 4a) =====
    private static final int CANTIDAD_MINIMA_DESCUENTO = 10;
    private static final double PORCENTAJE_DESCUENTO = 0.10;

    // ===== Ids de las balls según la tabla ball de la BD (Paso 5b-1) =====
    private static final int ID_POKEBALL = 1;
    private static final int ID_SUPERBALL = 2;

    // ===== Estado del controlador (Paso 1) =====
    private Entrenador entrenadorActual;

    // ===== Elementos de la vista (Paso 1) =====
    @FXML private ComboBox<Ball> cmbTipoBall;
    @FXML private TextField txtCantidad;
    @FXML private ImageView imgBall;
    @FXML private Label lblPrecioUnitario;
    @FXML private Label lblSubtotal;
    @FXML private Label lblDescuento;
    @FXML private Label lblTotal;
    @FXML private Label lblSaldo;
    @FXML private Label lblInventario;
    @FXML private Label lblEstado;
    @FXML private Button btnComprar;

    // =====================================================================
    // INICIALIZACIÓN (Pasos 1, 2b y 4c)
    // =====================================================================

    @FXML
    private void initialize() {
        // 1. Traer al entrenador que inició sesión
        entrenadorActual = Sesion.getEntrenadorActual();
        if (entrenadorActual == null) {
            lblEstado.setText("No hay un entrenador en sesión.");
            btnComprar.setDisable(true);
            return;
        }

        // 2. Configurar el ComboBox y los listeners
        configurarComboBox();
        configurarSeleccionBall();   // listener A (Paso 2b / 4c)
        configurarCantidad();        // listener B (Paso 4c)

        // 3. Llenar el ComboBox con las balls de la BD
        try {
            List<Ball> balls = ballsDAO.listarBalls();
            cmbTipoBall.setItems(FXCollections.observableArrayList(balls));
        } catch (PersistenciaException e) {
            lblEstado.setText("Error al cargar las balls: " + e.getMessage());
            btnComprar.setDisable(true);
        }

        // 4. Mostrar saldo e inventario actuales
        actualizarInfoEntrenador();
    }

    // Paso 1: enseñarle al ComboBox a mostrar el nombre de la Ball
    private void configurarComboBox() {
        cmbTipoBall.setConverter(new StringConverter<Ball>() {
            @Override
            public String toString(Ball ball) {
                return (ball == null) ? "" : ball.getNombreBall();
            }

            @Override
            public Ball fromString(String texto) {
                return null; // El ComboBox no es editable, así que no se usa
            }
        });
    }

    // Listener A (Pasos 2b y 4c): se ejecuta al cambiar la ball elegida
    private void configurarSeleccionBall() {
        cmbTipoBall.getSelectionModel().selectedItemProperty().addListener(
                (observable, ballAnterior, ballNueva) -> {
                    actualizarResumen();
                    cargarImagenBall(ballNueva);
                }
        );
    }

    // Listener B (Paso 4c): se ejecuta al escribir o borrar en la cantidad
    private void configurarCantidad() {
        txtCantidad.textProperty().addListener(
                (observable, textoAnterior, textoNuevo) -> actualizarResumen()
        );
    }

    // Paso 1: mostrar saldo e inventario
    private void actualizarInfoEntrenador() {
        lblSaldo.setText("Saldo: $" + entrenadorActual.getSaldoEntrenador());
        lblInventario.setText("PokeBalls: " + entrenadorActual.getCantPokeBalls()
                + "  |  SuperBalls: " + entrenadorActual.getCantSuperBalls());
    }

    // =====================================================================
    // IMAGEN DINÁMICA (Paso 2a)
    // =====================================================================

    private void cargarImagenBall(Ball ball) {
        if (ball == null) {
            imgBall.setImage(null);
            return;
        }

        String ruta = "/cl/duocuc/registrokanto/images/"
                + ball.getNombreBall().toLowerCase() + ".png";

        URL resource = getClass().getResource(ruta);
        if (resource == null) {
            imgBall.setImage(null);
            lblEstado.setText("No se encontró la imagen de " + ball.getNombreBall());
            return;
        }

        try (InputStream stream = resource.openStream()) {
            imgBall.setImage(new Image(stream));
        } catch (Exception e) {
            lblEstado.setText("Error al cargar la imagen de " + ball.getNombreBall());
        }
    }

    // =====================================================================
    // VALIDACIÓN DE CANTIDAD (Paso 3)
    // =====================================================================

    private Integer leerCantidad() {
        String texto = txtCantidad.getText().trim();

        // Control 1: ¿está vacío?
        if (texto.isEmpty()) {
            lblEstado.setText("Ingresa una cantidad.");
            return null;
        }

        // Control 2: ¿es un número entero?
        int cantidad;
        try {
            cantidad = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            lblEstado.setText("La cantidad debe ser un número entero (sin letras ni decimales).");
            return null;
        }

        // Control 3: ¿es mayor a 0?
        if (cantidad <= 0) {
            lblEstado.setText("La cantidad debe ser mayor a 0.");
            return null;
        }

        return cantidad;
    }

    // =====================================================================
    // CÁLCULOS (Paso 4a)
    // =====================================================================

    private int calcularSubtotal(Ball ball, int cantidad) {
        return (int) (ball.getPrecioBall() * cantidad);
    }

    private int calcularDescuento(int subtotal, int cantidad) {
        if (cantidad > CANTIDAD_MINIMA_DESCUENTO) {
            return (int) Math.round(subtotal * PORCENTAJE_DESCUENTO);
        }
        return 0;
    }

    // =====================================================================
    // RESUMEN EN PANTALLA (Paso 4b)
    // =====================================================================

    private void actualizarResumen() {
        // 1. ¿Hay una ball elegida?
        Ball ball = cmbTipoBall.getValue();
        if (ball == null) {
            lblPrecioUnitario.setText("Precio unitario: -");
            limpiarResumen();
            return;
        }

        // 2. Mostrar el precio de una unidad
        lblPrecioUnitario.setText("Precio unitario: $" + (int) ball.getPrecioBall());

        // 3. ¿La cantidad es válida?
        Integer cantidad = leerCantidad();
        if (cantidad == null) {
            limpiarResumen();
            return;
        }

        // 4. Calcular y mostrar
        int subtotal = calcularSubtotal(ball, cantidad);
        int descuento = calcularDescuento(subtotal, cantidad);
        int total = subtotal - descuento;

        lblSubtotal.setText("Subtotal: $" + subtotal);
        if (descuento > 0) {
            int porcentaje = (int) (PORCENTAJE_DESCUENTO * 100);
            lblDescuento.setText("Descuento (" + porcentaje + "%): -$" + descuento);
        } else {
            lblDescuento.setText("Descuento: no aplica (desde "
                    + (CANTIDAD_MINIMA_DESCUENTO + 1) + " unidades)");
        }
        lblTotal.setText("Total: $" + total);
        lblEstado.setText("");
    }

    private void limpiarResumen() {
        lblSubtotal.setText("Subtotal: -");
        lblDescuento.setText("Descuento: -");
        lblTotal.setText("Total: -");
    }

    // =====================================================================
    // COMPRA (Pasos 5a, 5b-1, 5b-2 y 5c)
    // =====================================================================

    @FXML
    private void comprar() {
        // --- 5a: Validaciones ---

        // Validación 1: ¿hay ball seleccionada?
        Ball ball = cmbTipoBall.getValue();
        if (ball == null) {
            lblEstado.setText("Selecciona un tipo de ball antes de comprar.");
            return;
        }

        // Validación 2: ¿la cantidad es válida?
        Integer cantidad = leerCantidad();
        if (cantidad == null) {
            return;
        }

        // Calcular el total (con descuento si corresponde)
        int subtotal = calcularSubtotal(ball, cantidad);
        int descuento = calcularDescuento(subtotal, cantidad);
        int total = subtotal - descuento;

        // Validación 3: ¿le alcanza el saldo?
        int saldoActual = entrenadorActual.getSaldoEntrenador();
        if (saldoActual < total) {
            lblEstado.setText("Saldo insuficiente: necesitas $" + total
                    + " y tienes $" + saldoActual + ".");
            return;
        }

        // --- 5b-1: Hacer la compra en memoria ---

        // Anotar cómo estaba todo ANTES (por si la BD falla)
        int pokeBallsAntes = entrenadorActual.getCantPokeBalls();
        int superBallsAntes = entrenadorActual.getCantSuperBalls();

        // 1. Entregar las balls según el tipo
        switch (ball.getId()) {
            case ID_POKEBALL -> entrenadorActual.setCantPokeBalls(pokeBallsAntes + cantidad);
            case ID_SUPERBALL -> entrenadorActual.setCantSuperBalls(superBallsAntes + cantidad);
            default -> {
                lblEstado.setText("Tipo de ball no soportado: " + ball.getNombreBall());
                return;
            }
        }

        // 2. Cobrar
        entrenadorActual.setSaldoEntrenador(saldoActual - total);

        // --- 5b-2: Guardar en la base de datos ---
        try {
            entrenadorDAO.actualizarEntrenador(entrenadorActual);
        } catch (PersistenciaException e) {
            // La BD falló → devolver todo como estaba antes
            entrenadorActual.setCantPokeBalls(pokeBallsAntes);
            entrenadorActual.setCantSuperBalls(superBallsAntes);
            entrenadorActual.setSaldoEntrenador(saldoActual);
            lblEstado.setText("Error al guardar la compra, no se cobró nada. (" + e.getMessage() + ")");
            return;
        }

        // --- 5c: Refrescar la pantalla ---
        actualizarInfoEntrenador();
        txtCantidad.clear();   // dispara el listener B → por eso el mensaje va DESPUÉS

        String mensaje = "¡Compra exitosa! Compraste " + cantidad + " "
                + ball.getNombreBall() + " por $" + total + ".";
        if (descuento > 0) {
            mensaje += " Ahorraste $" + descuento + ".";
        }
        lblEstado.setText(mensaje);
    }

    // Paso 1: volver a la vista principal
    @FXML
    private void salir() {
        AppNavigator.cambiarVista("vista-principal.fxml", "Principal");
    }
}