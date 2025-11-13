package com.universidad.rrhh.ui;

import com.universidad.rrhh.dao.impl.*;
import com.universidad.rrhh.exception.*;
import com.universidad.rrhh.model.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Ventana principal del sistema de gestión de funcionarios
 */
public class MainFrame extends JFrame {
    
    // DAOs
    private FuncionarioDAO funcionarioDAO;
    private TipoIdentificacionDAO tipoIdentificacionDAO;
    private EstadoCivilDAO estadoCivilDAO;
    
    // Componentes de la interfaz
    private JTable tablaFuncionarios;
    private DefaultTableModel modeloTabla;
    private JButton btnNuevo, btnEditar, btnEliminar, btnBuscar, btnRefrescar;
    private JTextField txtBuscar;
    
    // Datos actuales
    private List<Funcionario> funcionarios;
    
    public MainFrame() {
        inicializarDAOs();
        inicializarComponentes();
        cargarFuncionarios();
    }
    
    private void inicializarDAOs() {
        this.funcionarioDAO = new FuncionarioDAO();
        this.tipoIdentificacionDAO = new TipoIdentificacionDAO();
        this.estadoCivilDAO = new EstadoCivilDAO();
    }
    
    private void inicializarComponentes() {
        setTitle("Sistema de Gestión de Recursos Humanos - Universidad Digital de Antioquia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        // Layout principal
        setLayout(new BorderLayout(10, 10));
        
        // Panel superior - Barra de búsqueda y botones
        JPanel panelSuperior = crearPanelSuperior();
        add(panelSuperior, BorderLayout.NORTH);
        
        // Panel central - Tabla de funcionarios
        JPanel panelCentral = crearPanelTabla();
        add(panelCentral, BorderLayout.CENTER);
        
        // Panel inferior - Información
        JPanel panelInferior = crearPanelInferior();
        add(panelInferior, BorderLayout.SOUTH);
    }
    
    private JPanel crearPanelSuperior() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("Buscar:"));
        
        txtBuscar = new JTextField(30);
        panelBusqueda.add(txtBuscar);
        
        btnBuscar = new JButton("Buscar");
        btnBuscar.addActionListener(e -> buscarFuncionarios());
        panelBusqueda.add(btnBuscar);
        
        btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarFuncionarios());
        panelBusqueda.add(btnRefrescar);
        
        panel.add(panelBusqueda, BorderLayout.WEST);
        
        // Panel de botones de acción
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        btnNuevo = new JButton("Nuevo Funcionario");
        btnNuevo.setBackground(new Color(46, 125, 50));
        btnNuevo.setForeground(Color.WHITE);
        btnNuevo.setFocusPainted(false);
        btnNuevo.addActionListener(e -> abrirFormularioNuevo());
        panelBotones.add(btnNuevo);
        
        btnEditar = new JButton("Editar");
        btnEditar.setBackground(new Color(25, 118, 210));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setFocusPainted(false);
        btnEditar.addActionListener(e -> abrirFormularioEditar());
        btnEditar.setEnabled(false);
        panelBotones.add(btnEditar);
        
        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBackground(new Color(211, 47, 47));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.addActionListener(e -> eliminarFuncionario());
        btnEliminar.setEnabled(false);
        panelBotones.add(btnEliminar);
        
        panel.add(panelBotones, BorderLayout.EAST);
        
        return panel;
    }
    
    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        // Crear modelo de tabla
        String[] columnas = {"ID", "Tipo ID", "No. Identificación", "Nombres", 
                            "Apellidos", "Estado Civil", "Sexo", "Teléfono", 
                            "Fecha Nacimiento"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // No permitir edición directa
            }
        };
        
        tablaFuncionarios = new JTable(modeloTabla);
        tablaFuncionarios.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaFuncionarios.setRowHeight(25);
        tablaFuncionarios.getTableHeader().setReorderingAllowed(false);
        
        // Ocultar columna ID
        tablaFuncionarios.getColumnModel().getColumn(0).setMinWidth(0);
        tablaFuncionarios.getColumnModel().getColumn(0).setMaxWidth(0);
        tablaFuncionarios.getColumnModel().getColumn(0).setWidth(0);
        
        // Listener para habilitar/deshabilitar botones
        tablaFuncionarios.getSelectionModel().addListSelectionListener(e -> {
            boolean seleccionado = tablaFuncionarios.getSelectedRow() != -1;
            btnEditar.setEnabled(seleccionado);
            btnEliminar.setEnabled(seleccionado);
        });
        
        // Doble clic para editar
        tablaFuncionarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    abrirFormularioEditar();
                }
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tablaFuncionarios);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panel.add(new JLabel("Total de funcionarios: 0"));
        return panel;
    }
    
    private void cargarFuncionarios() {
        try {
            System.out.println("DEBUG: Iniciando carga de funcionarios...");
            funcionarios = funcionarioDAO.findAll();
            System.out.println("DEBUG: Funcionarios cargados: " + funcionarios.size());
            actualizarTabla(funcionarios);
            System.out.println("DEBUG: Tabla actualizada exitosamente");
        } catch (DatabaseException e) {
            System.err.println("DEBUG: Error de base de datos: " + e.getMessage());
            e.printStackTrace();
            mostrarError("Error al cargar funcionarios", e.getMessage());
        } catch (Exception e) {
            System.err.println("DEBUG: Error general: " + e.getMessage());
            e.printStackTrace();
            mostrarError("Error general", e.getMessage());
        }
    }
    
    private void buscarFuncionarios() {
        String criterio = txtBuscar.getText().trim();
        
        if (criterio.isEmpty()) {
            cargarFuncionarios();
            return;
        }
        
        try {
            funcionarios = funcionarioDAO.buscarPorNombre(criterio);
            actualizarTabla(funcionarios);
            
            if (funcionarios.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "No se encontraron funcionarios con el criterio: " + criterio,
                    "Búsqueda",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            mostrarError("Error al buscar funcionarios", e.getMessage());
        }
    }
    
    private void actualizarTabla(List<Funcionario> funcionarios) {
        modeloTabla.setRowCount(0);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        for (Funcionario f : funcionarios) {
            Object[] fila = {
                f.getIdFuncionario(),
                f.getTipoIdentificacion().getSigla(),
                f.getNumeroIdentificacion(),
                f.getNombres(),
                f.getApellidos(),
                f.getEstadoCivil().getNombre(),
                f.getSexo() == 'M' ? "Masculino" : "Femenino",
                f.getTelefono(),
                f.getFechaNacimiento().format(formatter)
            };
            modeloTabla.addRow(fila);
        }
        
        // Actualizar contador
        JPanel panelInferior = (JPanel) getContentPane().getComponent(2);
        JLabel lblTotal = (JLabel) panelInferior.getComponent(0);
        lblTotal.setText("Total de funcionarios: " + funcionarios.size());
    }
    
    private void abrirFormularioNuevo() {
        try {
            List<TipoIdentificacion> tiposId = tipoIdentificacionDAO.findAll();
            List<EstadoCivil> estadosCiviles = estadoCivilDAO.findAll();
            
            FuncionarioDialog dialog = new FuncionarioDialog(this, null, 
                tiposId, estadosCiviles);
            dialog.setVisible(true);
            
            if (dialog.isGuardado()) {
                cargarFuncionarios();
                JOptionPane.showMessageDialog(this,
                    "Funcionario creado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException e) {
            mostrarError("Error al abrir formulario", e.getMessage());
        }
    }
    
    private void abrirFormularioEditar() {
        int filaSeleccionada = tablaFuncionarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                "Por favor seleccione un funcionario",
                "Advertencia",
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try {
            int idFuncionario = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
            Funcionario funcionario = funcionarioDAO.findById(idFuncionario);
            
            List<TipoIdentificacion> tiposId = tipoIdentificacionDAO.findAll();
            List<EstadoCivil> estadosCiviles = estadoCivilDAO.findAll();
            
            FuncionarioDialog dialog = new FuncionarioDialog(this, funcionario, 
                tiposId, estadosCiviles);
            dialog.setVisible(true);
            
            if (dialog.isGuardado()) {
                cargarFuncionarios();
                JOptionPane.showMessageDialog(this,
                    "Funcionario actualizado exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (DatabaseException | NotFoundException e) {
            mostrarError("Error al cargar funcionario", e.getMessage());
        }
    }
    
    private void eliminarFuncionario() {
        int filaSeleccionada = tablaFuncionarios.getSelectedRow();
        if (filaSeleccionada == -1) {
            return;
        }
        
        int idFuncionario = (int) modeloTabla.getValueAt(filaSeleccionada, 0);
        String nombreCompleto = modeloTabla.getValueAt(filaSeleccionada, 3) + " " +
                                modeloTabla.getValueAt(filaSeleccionada, 4);
        
        int confirmar = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al funcionario: " + nombreCompleto + "?" +
            "Esta acción eliminará también su grupo familiar y formación académica.",
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirmar == JOptionPane.YES_OPTION) {
            try {
                boolean eliminado = funcionarioDAO.delete(idFuncionario);
                if (eliminado) {
                    cargarFuncionarios();
                    JOptionPane.showMessageDialog(this,
                        "Funcionario eliminado exitosamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (DatabaseException | NotFoundException e) {
                mostrarError("Error al eliminar funcionario", e.getMessage());
            }
        }
    }
    
    private void mostrarError(String titulo, String mensaje) {
        JOptionPane.showMessageDialog(this,
            mensaje,
            titulo,
            JOptionPane.ERROR_MESSAGE);
    }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}