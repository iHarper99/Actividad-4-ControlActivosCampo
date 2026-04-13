package controlactivoscampo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Activo {
    private String codigo, nombre, categoria, marca, serie, responsable, ubicacion, fechaRegistro, estado;

    public Activo(String codigo, String nombre, String categoria, String marca, String serie,
                  String responsable, String ubicacion, String fechaRegistro, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.serie = serie;
        this.responsable = responsable;
        this.ubicacion = ubicacion;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getMarca() { return marca; }
    public String getSerie() { return serie; }
    public String getResponsable() { return responsable; }
    public String getUbicacion() { return ubicacion; }
    public String getFechaRegistro() { return fechaRegistro; }
    public String getEstado() { return estado; }

    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setSerie(String serie) { this.serie = serie; }
    public void setResponsable(String responsable) { this.responsable = responsable; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public void setEstado(String estado) { this.estado = estado; }
}

public class ControlActivosApp extends JFrame {

    private final List<Activo> inventario = new ArrayList<>();
    private final List<Movimiento> historial = new ArrayList<>();

    private static final String ARCHIVO_ACTIVOS = "activos_auto.csv";
    private static final String ARCHIVO_HISTORIAL = "historial_auto.csv";

    private JTextField txtCodigo, txtNombre, txtCategoria, txtMarca, txtSerie,
            txtResponsable, txtUbicacion, txtFecha, txtBuscar;
    private JComboBox<String> cbEstado, cbFiltroEstado;
    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private JLabel lblTotal, lblDisponibles, lblAsignados, lblMantenimiento;

    private DefaultListModel<String> modeloHistorial;
    private JList<String> listaHistorial;

    public ControlActivosApp() {
        setTitle("Control de Activos en Campo");
        setSize(1450, 760);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        cargarDatosIniciales();
        refrescarTabla(inventario);
        actualizarIndicadores();
        verificarAlertas();

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardarActivosAutomaticamente();
                guardarHistorialAutomaticamente();
            }
        });
    }

    private void initComponents() {
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel panelTop = new JPanel(new GridLayout(1, 4, 10, 10));
        lblTotal = crearTarjeta("Total activos: 0");
        lblDisponibles = crearTarjeta("Disponibles: 0");
        lblAsignados = crearTarjeta("Asignados: 0");
        lblMantenimiento = crearTarjeta("Mantenimiento: 0");

        panelTop.add(lblTotal);
        panelTop.add(lblDisponibles);
        panelTop.add(lblAsignados);
        panelTop.add(lblMantenimiento);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Registro de activo"));
        form.setPreferredSize(new Dimension(380, 580));

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtCategoria = new JTextField();
        txtMarca = new JTextField();
        txtSerie = new JTextField();
        txtResponsable = new JTextField();
        txtUbicacion = new JTextField();
        txtFecha = new JTextField(LocalDate.now().toString());
        txtBuscar = new JTextField();

        cbEstado = new JComboBox<>(new String[]{"Disponible", "Asignado", "Mantenimiento"});
        cbFiltroEstado = new JComboBox<>(new String[]{"Todos", "Disponible", "Asignado", "Mantenimiento"});

        form.add(new JLabel("Código:")); form.add(txtCodigo);
        form.add(new JLabel("Nombre:")); form.add(txtNombre);
        form.add(new JLabel("Categoría:")); form.add(txtCategoria);
        form.add(new JLabel("Marca:")); form.add(txtMarca);
        form.add(new JLabel("Serie:")); form.add(txtSerie);
        form.add(new JLabel("Responsable:")); form.add(txtResponsable);
        form.add(new JLabel("Ubicación:")); form.add(txtUbicacion);
        form.add(new JLabel("Fecha:")); form.add(txtFecha);
        form.add(new JLabel("Estado:")); form.add(cbEstado);

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnEditar = new JButton("Editar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnExportar = new JButton("Exportar CSV");
        JButton btnExportarHistorial = new JButton("Exportar historial");
        JButton btnSimular = new JButton("Generar 10 demo");

        btnRegistrar.addActionListener(this::registrarActivo);
        btnEditar.addActionListener(this::editarActivo);
        btnEliminar.addActionListener(this::eliminarActivo);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnExportar.addActionListener(e -> exportarCSV());
        btnExportarHistorial.addActionListener(e -> exportarHistorialCSV());
        btnSimular.addActionListener(e -> generarActivosDemo());

        form.add(btnRegistrar);
        form.add(btnEditar);
        form.add(btnEliminar);
        form.add(btnLimpiar);
        form.add(btnExportar);
        form.add(btnExportarHistorial);
        form.add(btnSimular);

        JPanel panelCentro = new JPanel(new BorderLayout(10, 10));

        JPanel panelBusqueda = new JPanel(new GridLayout(2, 1, 5, 5));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("Búsqueda y filtros"));

        JPanel fila1 = new JPanel(new BorderLayout(10, 10));
        fila1.add(new JLabel("Buscar por código, nombre o ubicación:"), BorderLayout.WEST);
        fila1.add(txtBuscar, BorderLayout.CENTER);

        JPanel fila2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fila2.add(new JLabel("Filtrar por estado:"));
        fila2.add(cbFiltroEstado);

        JButton btnBuscar = new JButton("Buscar");
        JButton btnMostrarTodo = new JButton("Mostrar todo");
        JButton btnAplicarFiltro = new JButton("Aplicar filtro");

        btnBuscar.addActionListener(e -> buscarActivos());
        btnMostrarTodo.addActionListener(e -> {
            txtBuscar.setText("");
            cbFiltroEstado.setSelectedIndex(0);
            refrescarTabla(inventario);
        });
        btnAplicarFiltro.addActionListener(e -> filtrarPorEstado());

        fila2.add(btnAplicarFiltro);
        fila2.add(btnBuscar);
        fila2.add(btnMostrarTodo);

        panelBusqueda.add(fila1);
        panelBusqueda.add(fila2);

        modeloTabla = new DefaultTableModel(
                new String[]{"Código", "Nombre", "Categoría", "Marca", "Serie", "Responsable", "Ubicación", "Fecha", "Estado"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setDefaultRenderer(Object.class, new EstadoColorRenderer());
        tabla.setRowHeight(24);

        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarActivoSeleccionado();
            }
        });

        panelCentro.add(panelBusqueda, BorderLayout.NORTH);
        panelCentro.add(new JScrollPane(tabla), BorderLayout.CENTER);

        modeloHistorial = new DefaultListModel<>();
        listaHistorial = new JList<>(modeloHistorial);
        JScrollPane scrollHistorial = new JScrollPane(listaHistorial);
        scrollHistorial.setBorder(BorderFactory.createTitledBorder("Historial de movimientos"));
        scrollHistorial.setPreferredSize(new Dimension(430, 0));

        panelPrincipal.add(panelTop, BorderLayout.NORTH);
        panelPrincipal.add(form, BorderLayout.WEST);
        panelPrincipal.add(panelCentro, BorderLayout.CENTER);
        panelPrincipal.add(scrollHistorial, BorderLayout.EAST);

        add(panelPrincipal);
    }

    private JLabel crearTarjeta(String texto) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setOpaque(true);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        label.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        label.setBackground(new Color(245, 245, 245));
        return label;
    }

    private void agregarMovimiento(String descripcion) {
        Movimiento movimiento = new Movimiento(descripcion);
        historial.add(movimiento);
        modeloHistorial.addElement(movimiento.toString());
    }

    private void cargarDatosIniciales() {
        boolean activosCargados = cargarActivosAutomaticamente();
        boolean historialCargado = cargarHistorialAutomaticamente();

        if (!activosCargados) {
            cargarDatosDemo();
        }

        if (!historialCargado && historial.isEmpty()) {
            agregarMovimiento("Sistema iniciado");
        }
    }

    private void registrarActivo(ActionEvent e) {
        if (!validarCampos()) return;

        String codigo = txtCodigo.getText().trim();

        for (Activo a : inventario) {
            if (a.getCodigo().equalsIgnoreCase(codigo)) {
                JOptionPane.showMessageDialog(this, "Ya existe un activo con ese código.");
                return;
            }
        }

        Activo a = new Activo(
                txtCodigo.getText().trim(),
                txtNombre.getText().trim(),
                txtCategoria.getText().trim(),
                txtMarca.getText().trim(),
                txtSerie.getText().trim(),
                txtResponsable.getText().trim(),
                txtUbicacion.getText().trim(),
                txtFecha.getText().trim(),
                cbEstado.getSelectedItem().toString()
        );

        inventario.add(a);
        refrescarTabla(inventario);
        actualizarIndicadores();
        agregarMovimiento("Activo " + a.getCodigo() + " REGISTRADO");
        guardarActivosAutomaticamente();
        guardarHistorialAutomaticamente();
        limpiarFormulario();
        verificarAlertas();

        JOptionPane.showMessageDialog(this, "Activo registrado correctamente.");
    }

    private void editarActivo(ActionEvent e) {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un activo para editar.");
            return;
        }

        if (!validarCampos()) return;

        String codigoSeleccionado = tabla.getValueAt(fila, 0).toString();

        for (Activo a : inventario) {
            if (a.getCodigo().equals(codigoSeleccionado)) {
                a.setCodigo(txtCodigo.getText().trim());
                a.setNombre(txtNombre.getText().trim());
                a.setCategoria(txtCategoria.getText().trim());
                a.setMarca(txtMarca.getText().trim());
                a.setSerie(txtSerie.getText().trim());
                a.setResponsable(txtResponsable.getText().trim());
                a.setUbicacion(txtUbicacion.getText().trim());
                a.setFechaRegistro(txtFecha.getText().trim());
                a.setEstado(cbEstado.getSelectedItem().toString());

                agregarMovimiento("Activo " + a.getCodigo() + " EDITADO");
                break;
            }
        }

        refrescarTabla(inventario);
        actualizarIndicadores();
        guardarActivosAutomaticamente();
        guardarHistorialAutomaticamente();
        limpiarFormulario();
        verificarAlertas();

        JOptionPane.showMessageDialog(this, "Activo editado correctamente.");
    }

    private void eliminarActivo(ActionEvent e) {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un activo para eliminar.");
            return;
        }

        String codigo = tabla.getValueAt(fila, 0).toString();

        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar el activo con código " + codigo + "?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            inventario.removeIf(a -> a.getCodigo().equals(codigo));
            refrescarTabla(inventario);
            actualizarIndicadores();
            agregarMovimiento("Activo " + codigo + " ELIMINADO");
            guardarActivosAutomaticamente();
            guardarHistorialAutomaticamente();
            limpiarFormulario();
            verificarAlertas();

            JOptionPane.showMessageDialog(this, "Activo eliminado correctamente.");
        }
    }

    private void buscarActivos() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        String estadoFiltro = cbFiltroEstado.getSelectedItem().toString();

        List<Activo> filtrados = new ArrayList<>();

        for (Activo a : inventario) {
            boolean coincideTexto =
                    a.getCodigo().toLowerCase().contains(texto) ||
                    a.getNombre().toLowerCase().contains(texto) ||
                    a.getUbicacion().toLowerCase().contains(texto);

            boolean coincideEstado =
                    estadoFiltro.equals("Todos") || a.getEstado().equalsIgnoreCase(estadoFiltro);

            if (coincideTexto && coincideEstado) {
                filtrados.add(a);
            }
        }

        refrescarTabla(filtrados);
    }

    private void filtrarPorEstado() {
        String estadoFiltro = cbFiltroEstado.getSelectedItem().toString();

        if (estadoFiltro.equals("Todos")) {
            refrescarTabla(inventario);
            return;
        }

        List<Activo> filtrados = new ArrayList<>();

        for (Activo a : inventario) {
            if (a.getEstado().equalsIgnoreCase(estadoFiltro)) {
                filtrados.add(a);
            }
        }

        refrescarTabla(filtrados);
    }

    private void cargarActivoSeleccionado() {
        int fila = tabla.getSelectedRow();

        if (fila != -1) {
            txtCodigo.setText(tabla.getValueAt(fila, 0).toString());
            txtNombre.setText(tabla.getValueAt(fila, 1).toString());
            txtCategoria.setText(tabla.getValueAt(fila, 2).toString());
            txtMarca.setText(tabla.getValueAt(fila, 3).toString());
            txtSerie.setText(tabla.getValueAt(fila, 4).toString());
            txtResponsable.setText(tabla.getValueAt(fila, 5).toString());
            txtUbicacion.setText(tabla.getValueAt(fila, 6).toString());
            txtFecha.setText(tabla.getValueAt(fila, 7).toString());
            cbEstado.setSelectedItem(tabla.getValueAt(fila, 8).toString());
        }
    }

    private boolean validarCampos() {
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El código es obligatorio.");
            return false;
        }

        if (txtNombre.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El nombre es obligatorio.");
            return false;
        }

        if (txtUbicacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "La ubicación es obligatoria.");
            return false;
        }

        return true;
    }

    private void limpiarFormulario() {
        txtCodigo.setText("");
        txtNombre.setText("");
        txtCategoria.setText("");
        txtMarca.setText("");
        txtSerie.setText("");
        txtResponsable.setText("");
        txtUbicacion.setText("");
        txtFecha.setText(LocalDate.now().toString());
        cbEstado.setSelectedIndex(0);
        tabla.clearSelection();
    }

    private void refrescarTabla(List<Activo> lista) {
        modeloTabla.setRowCount(0);

        for (Activo a : lista) {
            modeloTabla.addRow(new Object[]{
                    a.getCodigo(),
                    a.getNombre(),
                    a.getCategoria(),
                    a.getMarca(),
                    a.getSerie(),
                    a.getResponsable(),
                    a.getUbicacion(),
                    a.getFechaRegistro(),
                    a.getEstado()
            });
        }
    }

    private void actualizarIndicadores() {
        int total = inventario.size();
        int disponibles = 0;
        int asignados = 0;
        int mantenimiento = 0;

        for (Activo a : inventario) {
            switch (a.getEstado()) {
                case "Disponible":
                    disponibles++;
                    break;
                case "Asignado":
                    asignados++;
                    break;
                case "Mantenimiento":
                    mantenimiento++;
                    break;
            }
        }

        lblTotal.setText("Total activos: " + total);
        lblDisponibles.setText("Disponibles: " + disponibles);
        lblAsignados.setText("Asignados: " + asignados);
        lblMantenimiento.setText("Mantenimiento: " + mantenimiento);

        lblDisponibles.setBackground(disponibles == 0 ? new Color(248, 215, 218) : new Color(212, 237, 218));
        lblAsignados.setBackground(asignados >= 5 ? new Color(255, 243, 205) : new Color(245, 245, 245));
        lblMantenimiento.setBackground(mantenimiento >= 3 ? new Color(248, 215, 218) : new Color(245, 245, 245));
    }

    private void verificarAlertas() {
        int disponibles = 0;
        int mantenimiento = 0;

        for (Activo a : inventario) {
            if (a.getEstado().equals("Disponible")) {
                disponibles++;
            }
            if (a.getEstado().equals("Mantenimiento")) {
                mantenimiento++;
            }
        }

        if (disponibles == 0) {
            agregarMovimiento("ALERTA: No hay activos disponibles");
        }

        if (mantenimiento >= 3) {
            agregarMovimiento("ALERTA: Hay " + mantenimiento + " activos en mantenimiento");
        }
    }

    private void generarActivosDemo() {
        int base = inventario.size() + 1;

        for (int i = 0; i < 10; i++) {
            String codigo = String.format("AUTO%03d", base + i);
            String estado;

            if (i % 3 == 0) {
                estado = "Disponible";
            } else if (i % 3 == 1) {
                estado = "Asignado";
            } else {
                estado = "Mantenimiento";
            }

            Activo activo = new Activo(
                    codigo,
                    "Activo Demo " + (base + i),
                    "Equipo",
                    "MarcaX",
                    "SER" + (base + i),
                    "Responsable " + (base + i),
                    "Campo " + ((i % 4) + 1),
                    LocalDate.now().toString(),
                    estado
            );

            inventario.add(activo);
            agregarMovimiento("Activo " + codigo + " GENERADO AUTOMÁTICAMENTE");
        }

        refrescarTabla(inventario);
        actualizarIndicadores();
        guardarActivosAutomaticamente();
        guardarHistorialAutomaticamente();
        verificarAlertas();

        JOptionPane.showMessageDialog(this, "Se generaron 10 activos demo.");
    }

    private void exportarCSV() {
        try {
            String ruta = System.getProperty("user.dir") + "/activos.csv";
            FileWriter writer = new FileWriter(ruta);

            writer.write("Codigo,Nombre,Categoria,Marca,Serie,Responsable,Ubicacion,Fecha,Estado\n");

            for (Activo a : inventario) {
                writer.write(
                        limpiarCSV(a.getCodigo()) + "," +
                        limpiarCSV(a.getNombre()) + "," +
                        limpiarCSV(a.getCategoria()) + "," +
                        limpiarCSV(a.getMarca()) + "," +
                        limpiarCSV(a.getSerie()) + "," +
                        limpiarCSV(a.getResponsable()) + "," +
                        limpiarCSV(a.getUbicacion()) + "," +
                        limpiarCSV(a.getFechaRegistro()) + "," +
                        limpiarCSV(a.getEstado()) + "\n"
                );
            }

            writer.close();
            JOptionPane.showMessageDialog(this, "Archivo exportado en:\n" + ruta);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al exportar el archivo.");
        }
    }

    private void exportarHistorialCSV() {
        try {
            String ruta = System.getProperty("user.dir") + "/historial_movimientos.csv";
            FileWriter writer = new FileWriter(ruta);

            writer.write("Fecha,Descripcion\n");

            for (Movimiento m : historial) {
                writer.write(limpiarCSV(m.getFecha()) + "," + limpiarCSV(m.getDescripcion()) + "\n");
            }

            writer.close();
            JOptionPane.showMessageDialog(this, "Historial exportado en:\n" + ruta);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al exportar el historial.");
        }
    }

    private String limpiarCSV(String texto) {
        if (texto == null) return "";
        return texto.replace(",", " ").replace("\n", " ").replace("\r", " ");
    }

    private void guardarActivosAutomaticamente() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_ACTIVOS))) {
            for (Activo a : inventario) {
                writer.write(
                        limpiarCSV(a.getCodigo()) + "," +
                        limpiarCSV(a.getNombre()) + "," +
                        limpiarCSV(a.getCategoria()) + "," +
                        limpiarCSV(a.getMarca()) + "," +
                        limpiarCSV(a.getSerie()) + "," +
                        limpiarCSV(a.getResponsable()) + "," +
                        limpiarCSV(a.getUbicacion()) + "," +
                        limpiarCSV(a.getFechaRegistro()) + "," +
                        limpiarCSV(a.getEstado())
                );
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("No se pudo guardar automáticamente el inventario.");
        }
    }

    private boolean cargarActivosAutomaticamente() {
        File archivo = new File(ARCHIVO_ACTIVOS);

        if (!archivo.exists()) {
            return false;
        }

        inventario.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(",", -1);

                if (partes.length == 9) {
                    inventario.add(new Activo(
                            partes[0], partes[1], partes[2], partes[3], partes[4],
                            partes[5], partes[6], partes[7], partes[8]
                    ));
                }
            }

            return !inventario.isEmpty();

        } catch (IOException ex) {
            System.out.println("No se pudo cargar automáticamente el inventario.");
            return false;
        }
    }

    private void guardarHistorialAutomaticamente() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_HISTORIAL))) {
            for (Movimiento m : historial) {
                writer.write(limpiarCSV(m.getFecha()) + "," + limpiarCSV(m.getDescripcion()));
                writer.newLine();
            }
        } catch (IOException ex) {
            System.out.println("No se pudo guardar automáticamente el historial.");
        }
    }

    private boolean cargarHistorialAutomaticamente() {
        File archivo = new File(ARCHIVO_HISTORIAL);

        if (!archivo.exists()) {
            return false;
        }

        historial.clear();
        modeloHistorial.clear();

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(",", 2);

                if (partes.length == 2) {
                    modeloHistorial.addElement(partes[0] + " - " + partes[1]);
                }
            }

            return modeloHistorial.getSize() > 0;

        } catch (IOException ex) {
            System.out.println("No se pudo cargar automáticamente el historial.");
            return false;
        }
    }

    private void cargarDatosDemo() {
        inventario.add(new Activo("001", "Taladro", "Herramienta", "Bosch", "S1", "Juan", "Pozo A", "2026-01-01", "Disponible"));
        inventario.add(new Activo("002", "Llave de impacto", "Herramienta", "Makita", "S2", "Carlos", "Pozo B", "2026-01-05", "Asignado"));
        inventario.add(new Activo("003", "Generador", "Equipo", "Honda", "S3", "Luis", "Taller", "2026-01-07", "Mantenimiento"));

        agregarMovimiento("Activo 001 CARGADO COMO DATO DEMO");
        agregarMovimiento("Activo 002 CARGADO COMO DATO DEMO");
        agregarMovimiento("Activo 003 CARGADO COMO DATO DEMO");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ControlActivosApp().setVisible(true));
    }

    class EstadoColorRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                       boolean hasFocus, int row, int column) {

            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            String estado = table.getValueAt(row, 8).toString();

            if (isSelected) {
                c.setBackground(new Color(180, 205, 255));
            } else {
                switch (estado) {
                    case "Disponible":
                        c.setBackground(new Color(212, 237, 218));
                        break;
                    case "Asignado":
                        c.setBackground(new Color(255, 243, 205));
                        break;
                    case "Mantenimiento":
                        c.setBackground(new Color(248, 215, 218));
                        break;
                    default:
                        c.setBackground(Color.WHITE);
                        break;
                }
            }

            return c;
        }
    }
}