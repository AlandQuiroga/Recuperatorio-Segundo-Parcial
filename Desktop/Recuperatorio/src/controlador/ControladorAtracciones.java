package controlador;
import entidades.*;
import persistencia.*;
import excepciones.AtraccionExistenteException;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControladorAtracciones {
    @FXML private TextField id, nombre, capacidad, costo, anio, velocidad, profundidad;
    @FXML private ComboBox<Fabricante> fabricante;
    @FXML private RadioButton mecanica, acuatica;
    @FXML private ListView<Atraccion> lista;
    private GestorAtracciones gestor = new GestorAtracciones();
    private boolean listo;
    @FXML private void initialize() {
        try {
            fabricante.getItems().setAll(CargadorFabricantes.cargar());
            gestor.cargar();
            listo = true;
            actualizar();
        } catch (IOException | ClassNotFoundException | NumberFormatException e) { error(e.getMessage()); }
        cambiarTipo();
    }
    @FXML private void cambiarTipo() {
        velocidad.setDisable(!mecanica.isSelected());
        profundidad.setDisable(mecanica.isSelected());
    }
    private Atraccion leer(int codigo) {
        int c = Integer.parseInt(capacidad.getText());
        double m = Double.parseDouble(costo.getText());
        int a = Integer.parseInt(anio.getText());
        if (codigo <= 0 || nombre.getText().trim().isEmpty() || c <= 0 || !Double.isFinite(m) || m < 0 || a <= 0 || fabricante.getValue() == null) throw new IllegalArgumentException("Completá los datos con valores válidos");
        if (a < fabricante.getValue().getAnioFundacion()) throw new IllegalArgumentException("El año de instalación no puede ser anterior a la fundación del fabricante");
        if (mecanica.isSelected()) {
            double v = Double.parseDouble(velocidad.getText());
            if (!Double.isFinite(v) || v <= 0) throw new IllegalArgumentException("Velocidad máxima inválida");
            return new AtraccionMecanica(codigo, nombre.getText(), c, m, a, fabricante.getValue(), v);
        }
        double p = Double.parseDouble(profundidad.getText());
        if (!Double.isFinite(p) || p <= 0) throw new IllegalArgumentException("Profundidad máxima inválida");
        return new AtraccionAcuatica(codigo, nombre.getText(), c, m, a, fabricante.getValue(), p);
    }
    @FXML private void agregar() {
        if (!listo) return;
        try { gestor.agregar(leer(Integer.parseInt(id.getText()))); actualizar(); }
        catch (IOException | AtraccionExistenteException | IllegalArgumentException e) { error(e.getMessage()); }
    }
    @FXML private void modificar() {
        if (!listo) return;
        Atraccion a = lista.getSelectionModel().getSelectedItem();
        if (a == null) { error("Seleccioná una atracción"); return; }
        try { gestor.modificar(a, leer(a.getIdAtraccion())); actualizar(); }
        catch (IOException | IllegalArgumentException e) { error(e.getMessage()); }
    }
    @FXML private void eliminar() {
        if (!listo) return;
        Atraccion a = lista.getSelectionModel().getSelectedItem();
        if (a == null) { error("Seleccioná una atracción"); return; }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, a.toString());
        confirmacion.setHeaderText("¿Eliminar la atracción?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            try { gestor.eliminar(a); actualizar(); } catch (IOException e) { error(e.getMessage()); }
        }
    }
    @FXML private void seleccionar() {
        Atraccion a = lista.getSelectionModel().getSelectedItem();
        if (a == null) return;
        id.setText(String.valueOf(a.getIdAtraccion())); id.setDisable(true);
        nombre.setText(a.getNombre()); capacidad.setText(String.valueOf(a.getCapacidadMaxima()));
        costo.setText(String.valueOf(a.getCostoMantenimiento())); anio.setText(String.valueOf(a.getAnioInstalacion()));
        fabricante.setValue(null);
        for (Fabricante f : fabricante.getItems()) if (f.getId() == a.getFabricante().getId()) fabricante.setValue(f);
        velocidad.clear(); profundidad.clear();
        if (a instanceof AtraccionMecanica) {
            mecanica.setSelected(true); velocidad.setText(String.valueOf(((AtraccionMecanica)a).getVelocidadMaxima()));
        } else { acuatica.setSelected(true); profundidad.setText(String.valueOf(((AtraccionAcuatica)a).getProfundidadMaxima())); }
        cambiarTipo();
    }
    @FXML private void limpiar() {
        lista.getSelectionModel().clearSelection(); id.setDisable(false);
        id.clear(); nombre.clear(); capacidad.clear(); costo.clear(); anio.clear(); velocidad.clear(); profundidad.clear();
        fabricante.setValue(null); mecanica.setSelected(true); cambiarTipo();
    }
    private void actualizar() { lista.getItems().setAll(gestor.listar()); limpiar(); }
    @FXML private void verAltaCapacidad() {
        if (!listo) return;
        try { String texto = gestor.exportarAltaCapacidad(); mostrar("Atracciones de alta capacidad", texto.isEmpty() ? "No hay atracciones con capacidad superior a 50 personas" : texto); }
        catch (IOException e) { error(e.getMessage()); }
    }
    @FXML private void verCostoTotal() { if (listo) mostrar("Costo total de mantenimiento", "$" + gestor.costoTotalMantenimiento() + " mensuales"); }
    private void mostrar(String titulo, String texto) {
        Alert a = new Alert(Alert.AlertType.INFORMATION); a.setTitle(titulo); a.setHeaderText(titulo);
        TextArea area = new TextArea(texto); area.setEditable(false); area.setWrapText(true); a.getDialogPane().setContent(area); a.showAndWait();
    }
    private void error(String mensaje) { new Alert(Alert.AlertType.ERROR, mensaje).showAndWait(); }
}