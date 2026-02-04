//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConversorUI {

    private ExchangeService service = new ExchangeService();

    public void iniciar() {

        // 🕒 Formateador de hora
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        // 📜 Modelo del historial
        DefaultListModel<String> historialModel = new DefaultListModel<>();
        JList<String> historialLista = new JList<>(historialModel);
        JScrollPane scroll = new JScrollPane(historialLista);

        JFrame frame = new JFrame("Conversor de Monedas");
        frame.setSize(450, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // Panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel del formulario
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));

        JTextField txtMonto = new JTextField();
        String[] monedas = {"USD", "EUR", "ARS", "BRL", "GBP", "JPY"};
        JComboBox<String> comboOrigen = new JComboBox<>(monedas);
        JComboBox<String> comboDestino = new JComboBox<>(monedas);
        JButton btnConvertir = new JButton("Convertir");
        JButton btnLimpiar = new JButton("Limpiar Historial");
        JLabel resultado = new JLabel("Resultado: ");

        panelForm.add(new JLabel("Cantidad:"));
        panelForm.add(txtMonto);
        panelForm.add(new JLabel("Moneda Origen:"));
        panelForm.add(comboOrigen);
        panelForm.add(new JLabel("Moneda Destino:"));
        panelForm.add(comboDestino);
        panelForm.add(new JLabel());
        panelForm.add(btnConvertir);
        panelForm.add(btnLimpiar);
        panelForm.add(resultado);

        // Agregamos al panel principal
        panelPrincipal.add(panelForm, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);

        frame.add(panelPrincipal);

        //  Acción del botón
        btnConvertir.addActionListener(e -> {
            try {
                double monto = Double.parseDouble(txtMonto.getText());
                String origen = comboOrigen.getSelectedItem().toString();
                String destino = comboDestino.getSelectedItem().toString();

                double tasa = service.obtenerTasa(origen, destino);
                double convertido = monto * tasa;

                resultado.setText(String.format("Resultado: %.2f %s", convertido, destino));

                //  Hora actual
                String hora = LocalDateTime.now().format(formatter);

                //  Registro
                String registro = String.format("[%s] %.2f %s → %.2f %s",
                        hora, monto, origen, convertido, destino);

                historialModel.addElement(registro);
                guardarEnArchivo(registro);


            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
            }
        });

        btnLimpiar.addActionListener(e -> {
            historialModel.clear();
        });

        frame.setVisible(true);
    }

    private void guardarEnArchivo(String registro) {
        try (FileWriter fw = new FileWriter("historial_conversiones.txt", true)) {
            fw.write(registro + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Error al guardar historial: " + e.getMessage());
        }
    }
}