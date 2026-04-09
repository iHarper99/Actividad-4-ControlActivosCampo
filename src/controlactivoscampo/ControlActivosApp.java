package controlactivoscampo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Implementación de interfaz para Halliburton - CLASE ACTIVO (Dentro del mismo archivo para evitar errores de enlace)
class Activo {
    private String codigo, nombre, categoria, marca, serie, responsable, ubicacion, fechaRegistro, estado;

    public Activo(String codigo, String nombre, String categoria, String marca, String serie,
                  String responsable, String ubicacion, String fechaRegistro, String estado) {
        this.codigo = codigo; this.nombre = nombre; this.categoria = categoria;
        this.marca = marca; this.serie = serie; this.responsable = responsable;
        this.ubicacion = ubicacion; this.fechaRegistro = fechaRegistro; this.estado = estado;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getMarca() { return marca; }
    public String getSerie() { return serie; }
    public String getResponsable() { return responsable; }
    public String getUbicacion() { return ubicacion; }
    public String getFechaRegistro() { return fechaRegistro; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}

public class ControlActivosApp extends JFrame {
    private final List<Activo> inventario = new ArrayList<>();
    private JTextField txtCodigo, txtNombre, txtCategoria, txtMarca, txtSerie, txtResponsable, txtUbicacion, txtFecha, txtBuscar;
    private JComboBox<String> cbEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    public ControlActivosApp() {
        setTitle("Control de Activos en Campo - Prototipo");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Inicializar Componentes
        initComponents();
        cargarDatosDemo();
        refrescarTabla(inventario);
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Formulario (Izquierda)
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setPreferredSize(new Dimension(300, 600));
        
        txtCodigo = new JTextField(); txtNombre = new JTextField(); 
        txtCategoria = new JTextField(); txtMarca = new JTextField();
        txtSerie = new JTextField(); txtResponsable = new JTextField();
        txtUbicacion = new JTextField(); txtFecha = new JTextField(LocalDate.now().toString());
        cbEstado = new JComboBox<>(new String[]{"Disponible", "Asignado", "Mantenimiento"});

        form.add(new JLabel("Código:")); form.add(txtCodigo);
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Ubicación:")); form.add(txtUbicacion);
        form.add(new JLabel("Estado:")); form.add(cbEstado);

        JButton btnAdd = new JButton("Registrar");
        btnAdd.addActionListener(this::registrarActivo);
        form.add(Box.createVerticalStrut(10));
        form.add(btnAdd);

        // Tabla (Centro)
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Ubicación", "Estado"}, 0);
        tabla = new JTable(modeloTabla);
        
        panelPrincipal.add(form, BorderLayout.WEST);
        panelPrincipal.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(panelPrincipal);
    }

    private void registrarActivo(ActionEvent e) {
        Activo a = new Activo(txtCodigo.getText(), txtNombre.getText(), "", "", "", "", txtUbicacion.getText(), txtFecha.getText(), cbEstado.getSelectedItem().toString());
        inventario.add(a);
        refrescarTabla(inventario);
    }

    private void refrescarTabla(List<Activo> lista) {
        modeloTabla.setRowCount(0);
        for (Activo a : lista) {
            modeloTabla.addRow(new Object[]{a.getCodigo(), a.getNombre(), a.getUbicacion(), a.getEstado()});
        }
    }

    private void cargarDatosDemo() {
        inventario.add(new Activo("001", "Taladro", "Manual", "Bosch", "S1", "Juan", "Pozo A", "2026-01-01", "Disponible"));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ControlActivosApp().setVisible(true));
    }
}