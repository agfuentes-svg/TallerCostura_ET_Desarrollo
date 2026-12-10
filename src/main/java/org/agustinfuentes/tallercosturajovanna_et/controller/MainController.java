package org.agustinfuentes.tallercosturajovanna_et.controller;

import org.agustinfuentes.tallercosturajovanna_et.model.Arreglo;
import org.agustinfuentes.tallercosturajovanna_et.model.Bordado;
import org.agustinfuentes.tallercosturajovanna_et.model.ConfeccionMedida;
import org.agustinfuentes.tallercosturajovanna_et.model.Encargo;
import org.agustinfuentes.tallercosturajovanna_et.model.RequierePrueba;
import org.agustinfuentes.tallercosturajovanna_et.repository.EncargoRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * CONTROLLER — Coordina la ventana: lee el formulario, pide al modelo que cree
 * el encargo y al repository que lo guarde, y muestra el resultado.
 * No calcula precios ni escribe SQL.
 */
public class MainController {

    // Tipos de encargo del selector (deben coincidir con getTipo() de cada clase del modelo)
    private static final String ARREGLO = "Arreglo";
    private static final String CONFECCION = "Confección a medida";
    private static final String BORDADO = "Bordado";

    // Formulario: datos comunes (cada nombre = su fx:id en el FXML)
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNumeroOrden;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtCantidad;
    @FXML private TextField txtPlazo;
    @FXML private ComboBox<String> cbEstado;

    // Formulario: datos propios de cada tipo
    @FXML private VBox panelArreglo;
    @FXML private ComboBox<String> cbTipoArreglo;
    @FXML private TextField txtNivel;
    @FXML private VBox panelConfeccion;
    @FXML private TextField txtHoras;
    @FXML private ComboBox<String> cbTela;
    @FXML private VBox panelBordado;
    @FXML private TextField txtColores;
    @FXML private TextField txtAncho;

    // Buscador, tabla y mensajes
    @FXML private TextField txtBuscar;
    @FXML private TableView<Encargo> tablaEncargos;
    @FXML private TableColumn<Encargo, String> colNumero;
    @FXML private TableColumn<Encargo, String> colTipo;
    @FXML private TableColumn<Encargo, String> colPrenda;
    @FXML private TableColumn<Encargo, Integer> colCantidad;
    @FXML private TableColumn<Encargo, Integer> colPlazo;
    @FXML private TableColumn<Encargo, String> colEstado;
    @FXML private TableColumn<Encargo, String> colPruebas;
    @FXML private TableColumn<Encargo, String> colPrecio;
    @FXML private Label lblMensaje;

    private final EncargoRepository repository = new EncargoRepository();
    // La tabla "escucha" esta lista: al hacer add/remove se actualiza sola
    private final ObservableList<Encargo> datos = FXCollections.observableArrayList();
    // Vista filtrada de "datos": es la que muestra la tabla (así funciona el buscador)
    private final FilteredList<Encargo> filtrados = new FilteredList<>(datos, e -> true);
    private final NumberFormat pesos = NumberFormat.getCurrencyInstance(Locale.of("es", "CL"));

    /** JavaFX llama a este método solo, después de cargar el FXML. */
    @FXML
    public void initialize() {
        // Listas cerradas: salen del modelo, que es quien las valida
        cbTipo.getItems().addAll(ARREGLO, CONFECCION, BORDADO);
        cbEstado.getItems().addAll(Encargo.ESTADOS);
        cbTipoArreglo.getItems().addAll(Arreglo.TIPOS_ARREGLO);
        cbTela.getItems().addAll(ConfeccionMedida.TELAS);

        // Columnas: el precio y las pruebas las calcula el MODELO, el controlador solo les da formato
        colNumero.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNumeroOrden()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colPrenda.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcionPrenda()));
        colCantidad.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getCantidadPrendas()));
        colPlazo.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getPlazoDias()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colPruebas.setCellValueFactory(c -> new SimpleStringProperty(textoPruebas(c.getValue())));
        colPrecio.setCellValueFactory(c -> new SimpleStringProperty(pesos.format(c.getValue().calcularPrecio())));
        tablaEncargos.setItems(filtrados);

        // Buscador en tiempo real: cada letra que se escribe vuelve a filtrar la tabla
        txtBuscar.textProperty().addListener((obs, anterior, texto) -> {
            String filtro = texto.trim().toLowerCase();
            filtrados.setPredicate(e -> filtro.isEmpty()
                    || e.getNumeroOrden().toLowerCase().contains(filtro)
                    || e.getDescripcionPrenda().toLowerCase().contains(filtro));
        });

        // Al seleccionar una fila, sus datos pasan al formulario (para actualizarla)
        tablaEncargos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, actual) -> {
            if (actual != null) {
                cargarEnFormulario(actual);
            }
        });

        // Carga inicial: SELECT de las tres tablas a través del repository
        try {
            repository.cargar();
            datos.setAll(repository.listar());
        } catch (SQLException e) {
            mostrarMensaje("Error al leer la base de datos: " + e.getMessage(), true);
        }
        limpiarFormulario();   // deja el formulario listo para un registro nuevo (con el N° de orden sugerido)
    }

    /** Solo queda habilitado el panel del tipo elegido; los otros dos se deshabilitan. */
    @FXML
    private void onCambiarTipo() {
        String tipo = cbTipo.getValue();
        panelArreglo.setDisable(!ARREGLO.equals(tipo));
        panelConfeccion.setDisable(!CONFECCION.equals(tipo));
        panelBordado.setDisable(!BORDADO.equals(tipo));
    }

    @FXML
    private void onRegistrar() {
        try {
            Encargo nuevo = crearEncargo();      // si un dato es inválido, salta al primer catch
            repository.agregar(nuevo);           // 1º se guarda en MySQL (INSERT)...
            datos.add(nuevo);                    // ...2º se muestra en la tabla
            limpiarFormulario();
            mostrarMensaje(nuevo.getNumeroOrden() + " (" + nuevo.getTipo() + ") registrado correctamente.", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);   // dato inválido: el formulario conserva lo escrito
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar en la base de datos: " + e.getMessage(), true);
        }
    }

    /** Reemplaza el encargo seleccionado con los datos del formulario. */
    @FXML
    private void onActualizar() {
        Encargo seleccionado = tablaEncargos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un encargo de la tabla para actualizarlo.", true);
            return;
        }
        try {
            Encargo actualizado = crearEncargo();                 // valida igual que al registrar
            repository.actualizar(seleccionado, actualizado);     // 1º UPDATE en MySQL...
            datos.set(datos.indexOf(seleccionado), actualizado);  // ...2º se reemplaza en la tabla
            limpiarFormulario();
            mostrarMensaje(actualizado.getNumeroOrden() + " (" + actualizado.getTipo() + ") actualizado correctamente.", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (SQLException e) {
            mostrarMensaje("Error al actualizar en la base de datos: " + e.getMessage(), true);
        }
    }

    /** Deja el formulario vacío y sin fila seleccionada (para registrar uno nuevo). */
    @FXML
    private void onLimpiar() {
        limpiarFormulario();
        lblMensaje.setText("");
    }

    /** Elimina el encargo seleccionado, previa confirmación del usuario. */
    @FXML
    private void onEliminar() {
        Encargo seleccionado = tablaEncargos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Debe seleccionar un encargo de la tabla para eliminarlo.", true);
            return;
        }
        if (!confirmarEliminacion(seleccionado)) {
            return;   // el usuario canceló: no se borra nada
        }
        try {
            repository.eliminar(seleccionado);
            datos.remove(seleccionado);
            limpiarFormulario();
            mostrarMensaje(seleccionado.getNumeroOrden() + " (" + seleccionado.getTipo() + ") eliminado correctamente.", false);
        } catch (SQLException e) {
            mostrarMensaje("Error al guardar en la base de datos: " + e.getMessage(), true);
        }
    }

    /**
     * Convierte el formulario en un encargo. El controlador revisa el tipo y que los textos
     * sean números; el resto (formato del N° de orden, rangos, listas cerradas) lo valida el modelo.
     * Solo se leen los datos del tipo elegido: los de los otros tipos no se consideran.
     */
    private Encargo crearEncargo() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Tipo de encargo: debe seleccionar Arreglo, Confección a medida o Bordado.");
        }
        String numero = txtNumeroOrden.getText();
        String descripcion = txtDescripcion.getText();
        int cantidad = entero(txtCantidad, "Cantidad de prendas: debe ser un número entero entre 1 y 50.");
        int plazo = entero(txtPlazo, "Plazo: debe ser un número entero de días entre 1 y 45.");

        Encargo encargo = switch (tipo) {
            case ARREGLO -> new Arreglo(numero, descripcion, cantidad, plazo,
                    cbTipoArreglo.getValue(),
                    entero(txtNivel, "Nivel de dificultad: debe ser un número entero entre 1 y 3."));
            case CONFECCION -> new ConfeccionMedida(numero, descripcion, cantidad, plazo,
                    entero(txtHoras, "Horas estimadas: debe ser un número entero entre 2 y 40."),
                    cbTela.getValue());
            default -> new Bordado(numero, descripcion, cantidad, plazo,
                    entero(txtColores, "Colores de hilo: debe ser un número entero entre 1 y 12."),
                    entero(txtAncho, "Ancho del diseño: debe ser un número entero de cm entre 2 y 40."));
        };
        encargo.setEstado(cbEstado.getValue());
        return encargo;
    }

    /**
     * Copia los datos del encargo al formulario. El tipo y el N° de orden quedan bloqueados:
     * el tipo no puede cambiar (están en tablas distintas) y el número no se puede modificar.
     */
    private void cargarEnFormulario(Encargo e) {
        cbTipo.setValue(e.getTipo());
        cbTipo.setDisable(true);
        txtNumeroOrden.setText(e.getNumeroOrden());
        txtNumeroOrden.setDisable(true);
        txtDescripcion.setText(e.getDescripcionPrenda());
        txtCantidad.setText(String.valueOf(e.getCantidadPrendas()));
        txtPlazo.setText(String.valueOf(e.getPlazoDias()));
        cbEstado.setValue(e.getEstado());
        cbEstado.setDisable(false);   // el estado solo se puede cambiar al editar

        // Se limpian los campos de todos los tipos y luego se llenan los del tipo que corresponde
        limpiarDatosPropios();
        if (e instanceof Arreglo a) {
            cbTipoArreglo.setValue(a.getTipoArreglo());
            txtNivel.setText(String.valueOf(a.getNivelDificultad()));
        } else if (e instanceof ConfeccionMedida c) {
            txtHoras.setText(String.valueOf(c.getHorasEstimadas()));
            cbTela.setValue(c.getTipoTela());
        } else if (e instanceof Bordado b) {
            txtColores.setText(String.valueOf(b.getColoresHilo()));
            txtAncho.setText(String.valueOf(b.getAnchoCm()));
        }
        onCambiarTipo();
    }

    /** Texto -> entero. Si no es número, lanza el mensaje recibido. */
    private int entero(TextField campo, String mensajeError) {
        try {
            return Integer.parseInt(campo.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    /** "2" o "0" para los encargos que requieren pruebas; "—" para los que no (el bordado). */
    private String textoPruebas(Encargo e) {
        return e instanceof RequierePrueba r ? String.valueOf(r.cantidadPruebas()) : "—";
    }

    private boolean confirmarEliminacion(Encargo e) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION,
                "¿Eliminar el encargo " + e.getNumeroOrden() + " (" + e.getTipo() + ")? Esta acción no se puede deshacer.",
                ButtonType.OK, ButtonType.CANCEL);
        alerta.setTitle("Confirmar eliminación");
        alerta.setHeaderText(null);
        // La ventana de confirmación usa la misma hoja de estilos de la aplicación
        var css = MainController.class.getResource("/org/agustinfuentes/tallercosturajovanna_et/view/estilos.css");
        if (css != null) {
            alerta.getDialogPane().getStylesheets().add(css.toExternalForm());
        }
        ((Button) alerta.getDialogPane().lookupButton(ButtonType.OK)).setText("Eliminar");
        ((Button) alerta.getDialogPane().lookupButton(ButtonType.CANCEL)).setText("Cancelar");
        return alerta.showAndWait().filter(boton -> boton == ButtonType.OK).isPresent();
    }

    private void limpiarDatosPropios() {
        cbTipoArreglo.setValue(null);
        txtNivel.clear();
        txtHoras.clear();
        cbTela.setValue(null);
        txtColores.clear();
        txtAncho.clear();
    }

    /** Deja el formulario en modo "registrar": todo vacío, estado Ingresado y N° de orden sugerido. */
    private void limpiarFormulario() {
        tablaEncargos.getSelectionModel().clearSelection();
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtNumeroOrden.setDisable(false);
        txtNumeroOrden.clear();
        txtDescripcion.clear();
        txtCantidad.clear();
        txtPlazo.clear();
        cbEstado.setValue(Encargo.ESTADOS.get(0));   // todo encargo se registra en el primer estado
        cbEstado.setDisable(true);
        limpiarDatosPropios();
        onCambiarTipo();
    }

    /** Cada mensaje reemplaza al anterior; la clase CSS da el color (verde = éxito, rojo = error). */
    private void mostrarMensaje(String texto, boolean esError) {
        lblMensaje.setText(texto);
        lblMensaje.getStyleClass().removeAll("mensaje-ok", "mensaje-error");
        lblMensaje.getStyleClass().add(esError ? "mensaje-error" : "mensaje-ok");
    }
}
