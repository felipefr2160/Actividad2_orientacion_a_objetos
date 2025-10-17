import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaLogistica extends JFrame {

    private Logistica logistica = new Logistica();

    // Componentes UI
    private JTextField txtCodigo, txtCliente, txtPeso, txtDistancia;
    private JComboBox<String> comboTipo;
    private DefaultTableModel modeloTabla;
    private JTable tablaEnvios;

    public VentanaLogistica() {
        setTitle("Operador Logístico");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panelEntrada = new JPanel(new GridLayout(5, 2, 5, 5));
        panelEntrada.setBorder(BorderFactory.createTitledBorder("Datos del envío"));

        panelEntrada.add(new JLabel("Código:"));
        txtCodigo = new JTextField();
        panelEntrada.add(txtCodigo);

        panelEntrada.add(new JLabel("Cliente:"));
        txtCliente = new JTextField();
        panelEntrada.add(txtCliente);

        panelEntrada.add(new JLabel("Peso (kg):"));
        txtPeso = new JTextField();
        panelEntrada.add(txtPeso);

        panelEntrada.add(new JLabel("Distancia (km):"));
        txtDistancia = new JTextField();
        panelEntrada.add(txtDistancia);

        panelEntrada.add(new JLabel("Tipo:"));
        comboTipo = new JComboBox<>(new String[]{"Terrestre", "Aéreo", "Marítimo"});
        panelEntrada.add(comboTipo);

        JButton btnAgregar = new JButton("Agregar Envío");
        JButton btnRetirar = new JButton("Retirar Envío");

        btnAgregar.addActionListener(e -> agregarEnvio());
        btnRetirar.addActionListener(e -> retirarEnvio());

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnAgregar);
        panelBotones.add(btnRetirar);

        modeloTabla = new DefaultTableModel(new String[]{"Tipo", "Código", "Cliente", "Peso (kg)", "Distancia (km)", "Costo"}, 0);
        tablaEnvios = new JTable(modeloTabla);

        JScrollPane scrollPane = new JScrollPane(tablaEnvios);

        // Layout general
        setLayout(new BorderLayout(10, 10));
        add(panelEntrada, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    private void agregarEnvio() {
        try {
            String codigo = txtCodigo.getText().trim();
            String cliente = txtCliente.getText().trim();
            double peso = Double.parseDouble(txtPeso.getText().trim());
            double distancia = Double.parseDouble(txtDistancia.getText().trim());
            String tipo = (String) comboTipo.getSelectedItem();

            if (codigo.isEmpty() || cliente.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingrese todos los datos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Envio envio;
            switch (tipo) {
                case "Terrestre":
                    envio = new Terrestre(codigo, cliente, peso, distancia);
                    break;
                case "Aéreo":
                    envio = new Aereo(codigo, cliente, peso, distancia);
                    break;
                case "Marítimo":
                    envio = new Maritimo(codigo, cliente, peso, distancia);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Tipo de envío inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
            }

            logistica.agregarEnvio(envio);
            actualizarTabla();
            limpiarCampos();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Peso y distancia deben ser números válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void retirarEnvio() {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese el código del envío a retirar:");
        if (codigo != null && !codigo.trim().isEmpty()) {
            boolean eliminado = logistica.retirarEnvio(codigo.trim());
            if (eliminado) {
                JOptionPane.showMessageDialog(this, "Envío retirado correctamente.");
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "No se encontró envío con ese código.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0); // Limpiar tabla
        List<Envio> lista = logistica.listarEnvios();
        for (Envio e : lista) {
            String tipo;
            if (e instanceof Terrestre) tipo = "Terrestre";
            else if (e instanceof Aereo) tipo = "Aéreo";
            else tipo = "Marítimo";

            modeloTabla.addRow(new Object[]{
                    tipo,
                    e.getCodigo(),
                    e.getCliente(),
                    e.getPeso(),
                    e.getDistancia(),
                    String.format("%.2f", e.calcularTarifa())
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        txtCliente.setText("");
        txtPeso.setText("");
        txtDistancia.setText("");
    }


}
