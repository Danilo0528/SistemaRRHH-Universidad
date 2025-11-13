package com.universidad.rrhh.ui;

import com.universidad.rrhh.dao.impl.FuncionarioDAO;
import com.universidad.rrhh.exception.*;
import com.universidad.rrhh.model.*;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

/**
 * Diálogo para crear y editar funcionarios
 */
public class FuncionarioDialog extends JDialog {
    
    private FuncionarioDAO funcionarioDAO;
    private Funcionario funcionario;
    private boolean guardado = false;
    
    // Componentes del formulario
    private JComboBox<TipoIdentificacion> cmbTipoId;
    private JTextField txtNumeroId;
    private JTextField txtNombres;
    private JTextField txtApellidos;
    private JComboBox<EstadoCivil> cmbEstadoCivil;
    private JRadioButton rbMasculino;
    private JRadioButton rbFemenino;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JTextField txtFechaNacimiento;
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    public FuncionarioDialog(JFrame parent, Funcionario funcionario,
                            List<TipoIdentificacion> tiposId,
                            List<EstadoCivil> estadosCiviles) {
        super(parent, funcionario == null ? "Nuevo Funcionario" : "Editar Funcionario", true);
        this.funcionario = funcionario;
        this.funcionarioDAO = new FuncionarioDAO();
        
        inicializarComponentes(tiposId, estadosCiviles);
        
        if (funcionario != null) {
            cargarDatos();
        }
        
        setSize(600, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
    }
    
    private void inicializarComponentes(List<TipoIdentificacion> tiposId,
                                       List<EstadoCivil> estadosCiviles) {
        setLayout(new BorderLayout(10, 10));
        
        // Panel principal con formulario
        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        int fila = 0;
        
        // Tipo de Identificación
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Tipo de Identificación:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        cmbTipoId = new JComboBox<>();
        for (TipoIdentificacion tipo : tiposId) {
            cmbTipoId.addItem(tipo);
        }
        cmbTipoId.setPreferredSize(new Dimension(300, 25));
        panelFormulario.add(cmbTipoId, gbc);
        
        fila++;
        
        // Número de Identificación
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*No. Identificación:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        txtNumeroId = new JTextField(20);
        panelFormulario.add(txtNumeroId, gbc);
        
        fila++;
        
        // Nombres
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Nombres:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        txtNombres = new JTextField(20);
        panelFormulario.add(txtNombres, gbc);
        
        fila++;
        
        // Apellidos
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Apellidos:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        txtApellidos = new JTextField(20);
        panelFormulario.add(txtApellidos, gbc);
        
        fila++;
        
        // Estado Civil
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Estado Civil:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        cmbEstadoCivil = new JComboBox<>();
        for (EstadoCivil estado : estadosCiviles) {
            cmbEstadoCivil.addItem(estado);
        }
        cmbEstadoCivil.setPreferredSize(new Dimension(300, 25));
        panelFormulario.add(cmbEstadoCivil, gbc);
        
        fila++;
        
        // Sexo
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Sexo:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        JPanel panelSexo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        rbMasculino = new JRadioButton("Masculino", true);
        rbFemenino = new JRadioButton("Femenino");
        ButtonGroup grupoSexo = new ButtonGroup();
        grupoSexo.add(rbMasculino);
        grupoSexo.add(rbFemenino);
        panelSexo.add(rbMasculino);
        panelSexo.add(rbFemenino);
        panelFormulario.add(panelSexo, gbc);
        
        fila++;
        
        // Dirección
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("Dirección:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        txtDireccion = new JTextField(20);
        panelFormulario.add(txtDireccion, gbc);
        
        fila++;
        
        // Teléfono
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("Teléfono:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        txtTelefono = new JTextField(20);
        panelFormulario.add(txtTelefono, gbc);
        
        fila++;
        
        // Fecha de Nacimiento
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.EAST;
        panelFormulario.add(new JLabel("*Fecha de Nacimiento:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = fila;
        gbc.anchor = GridBagConstraints.WEST;
        JPanel panelFecha = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtFechaNacimiento = new JTextField(10);
        panelFecha.add(txtFechaNacimiento);
        panelFecha.add(new JLabel("(dd/mm/yyyy)"));
        panelFormulario.add(panelFecha, gbc);
        
        fila++;
        
        // Nota de campos obligatorios
        gbc.gridx = 0; gbc.gridy = fila;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.WEST;
        JLabel lblObligatorio = new JLabel("* Campos obligatorios");
        lblObligatorio.setForeground(Color.RED);
        lblObligatorio.setFont(new Font("Arial", Font.ITALIC, 11));
        panelFormulario.add(lblObligatorio, gbc);
        
        add(panelFormulario, BorderLayout.CENTER);
        
        // Panel de botones
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        
        btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(new Color(46, 125, 50));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardar());
        panelBotones.add(btnGuardar);
        
        btnCancelar = new JButton("Cancelar");
        btnCancelar.addActionListener(e -> dispose());
        panelBotones.add(btnCancelar);
        
        add(panelBotones, BorderLayout.SOUTH);
    }
    
    private void cargarDatos() {
        // Seleccionar tipo de identificación
        for (int i = 0; i < cmbTipoId.getItemCount(); i++) {
            if (cmbTipoId.getItemAt(i).getIdTipoIdentificacion() == 
                    funcionario.getTipoIdentificacion().getIdTipoIdentificacion()) {
                cmbTipoId.setSelectedIndex(i);
                break;
            }
        }
        
        txtNumeroId.setText(funcionario.getNumeroIdentificacion());
        txtNombres.setText(funcionario.getNombres());
        txtApellidos.setText(funcionario.getApellidos());
        
        // Seleccionar estado civil
        for (int i = 0; i < cmbEstadoCivil.getItemCount(); i++) {
            if (cmbEstadoCivil.getItemAt(i).getIdEstadoCivil() == 
                    funcionario.getEstadoCivil().getIdEstadoCivil()) {
                cmbEstadoCivil.setSelectedIndex(i);
                break;
            }
        }
        
        if (funcionario.getSexo() == 'M') {
            rbMasculino.setSelected(true);
        } else {
            rbFemenino.setSelected(true);
        }
        
        txtDireccion.setText(funcionario.getDireccion());
        txtTelefono.setText(funcionario.getTelefono());
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        txtFechaNacimiento.setText(funcionario.getFechaNacimiento().format(formatter));
    }
    
    private void guardar() {
        try {
            // Validar campos vacíos
            if (!validarCampos()) {
                return;
            }
            
            // Crear o actualizar funcionario
            if (funcionario == null) {
                funcionario = new Funcionario();
            }
            
            // Asignar valores
            funcionario.setTipoIdentificacion((TipoIdentificacion) cmbTipoId.getSelectedItem());
            funcionario.setNumeroIdentificacion(txtNumeroId.getText().trim());
            funcionario.setNombres(txtNombres.getText().trim());
            funcionario.setApellidos(txtApellidos.getText().trim());
            funcionario.setEstadoCivil((EstadoCivil) cmbEstadoCivil.getSelectedItem());
            funcionario.setSexo(rbMasculino.isSelected() ? 'M' : 'F');
            funcionario.setDireccion(txtDireccion.getText().trim());
            funcionario.setTelefono(txtTelefono.getText().trim());
            
            // Parsear fecha
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate fecha = LocalDate.parse(txtFechaNacimiento.getText().trim(), formatter);
            funcionario.setFechaNacimiento(fecha);
            
            // Guardar en la base de datos
            if (funcionario.getIdFuncionario() == 0) {
                int id = funcionarioDAO.insert(funcionario);
                funcionario.setIdFuncionario(id);
            } else {
                funcionarioDAO.update(funcionario);
            }
            
            guardado = true;
            dispose();
            
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                "Formato de fecha inválido. Use el formato dd/mm/yyyy",
                "Error de Validación",
                JOptionPane.ERROR_MESSAGE);
        } catch (DatabaseException e) {
            JOptionPane.showMessageDialog(this,
                e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        } catch (NotFoundException e) {
            JOptionPane.showMessageDialog(this,
                "No se encontró el funcionario a actualizar",
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private boolean validarCampos() {
        if (cmbTipoId.getSelectedItem() == null) {
            mostrarError("Debe seleccionar un tipo de identificación");
            return false;
        }
        
        if (txtNumeroId.getText().trim().isEmpty()) {
            mostrarError("El número de identificación es obligatorio");
            txtNumeroId.requestFocus();
            return false;
        }
        
        if (txtNombres.getText().trim().isEmpty()) {
            mostrarError("Los nombres son obligatorios");
            txtNombres.requestFocus();
            return false;
        }
        
        if (txtApellidos.getText().trim().isEmpty()) {
            mostrarError("Los apellidos son obligatorios");
            txtApellidos.requestFocus();
            return false;
        }
        
        if (cmbEstadoCivil.getSelectedItem() == null) {
            mostrarError("Debe seleccionar un estado civil");
            return false;
        }
        
        if (txtFechaNacimiento.getText().trim().isEmpty()) {
            mostrarError("La fecha de nacimiento es obligatoria");
            txtFechaNacimiento.requestFocus();
            return false;
        }
        
        return true;
    }
    
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this,
            mensaje,
            "Error de Validación",
            JOptionPane.WARNING_MESSAGE);
    }
    
    public boolean isGuardado() {
        return guardado;
    }
}