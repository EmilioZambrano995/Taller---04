import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class SistemaFacturacion extends JFrame implements ActionListener {

    // Clase interna para representar una factura
    class Factura {
        String numero;
        String cliente;
        String fecha;
        double monto;

        public Factura(String numero, String cliente, String fecha, double monto) {
            this.numero = numero;
            this.cliente = cliente;
            this.fecha = fecha;
            this.monto = monto;
        }

        public String toString() {
            return "Factura N°: " + numero + "\nCliente: " + cliente + "\nFecha: " + fecha + "\nMonto: $" + monto;
        }

        public String toFileString() {
            return numero + "," + cliente + "," + fecha + "," + monto;
        }
    }

    // Lista para guardar facturas
    ArrayList<Factura> facturas = new ArrayList<>();

    // Constructor del JFrame
    public SistemaFacturacion() {
        setTitle("Sistema de Facturación");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Crear botones
        JButton btn1 = new JButton("1. Registrar Factura");
        JButton btn2 = new JButton("2. Consultar Factura");
        JButton btn3 = new JButton("3. Guardar en Archivo");
        JButton btn4 = new JButton("4. Salir");

        // Asignar eventos
        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btn3.addActionListener(this);
        btn4.addActionListener(this);

        // Layout con GridLayout
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);
        panel.add(btn4);

        add(panel);
        setVisible(true);
    }

    // Evento de botones
    public void actionPerformed(ActionEvent e) {
        String opcion = e.getActionCommand();

        if (opcion.contains("1")) {
            registrarFactura();
        } else if (opcion.contains("2")) {
            consultarFactura();
        } else if (opcion.contains("3")) {
            guardarFacturas();
        } else if (opcion.contains("4")) {
            System.exit(0);
        }
    }

    // Método para registrar factura
    private void registrarFactura() {
        String numero = JOptionPane.showInputDialog("Ingrese número de factura:");
        if (numero == null || numero.trim().isEmpty())
            return;

        for (Factura f : facturas) {
            if (f.numero.equals(numero)) {
                JOptionPane.showMessageDialog(this, "Factura ya registrada.");
                return;
            }
        }

        String cliente = JOptionPane.showInputDialog("Ingrese nombre del cliente:");
        String fecha = JOptionPane.showInputDialog("Ingrese fecha (dd/mm/yyyy):");
        String montoStr = JOptionPane.showInputDialog("Ingrese monto:");

        try {
            double monto = Double.parseDouble(montoStr);
            Factura nueva = new Factura(numero, cliente, fecha, monto);
            facturas.add(nueva);
            JOptionPane.showMessageDialog(this, "Factura registrada correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: monto inválido.");
        }
    }

    // Método para consultar factura
    private void consultarFactura() {
        String numero = JOptionPane.showInputDialog("Ingrese número de factura:");
        if (numero == null || numero.trim().isEmpty())
            return;

        for (Factura f : facturas) {
            if (f.numero.equals(numero)) {
                JOptionPane.showMessageDialog(this, f.toString());
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Factura no se encuentra registrada.");
    }

    // Método para guardar facturas en archivo
    private void guardarFacturas() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("facturas.txt"))) {
            for (Factura f : facturas) {
                pw.println("Factura N°: " + f.numero);
                pw.println("Cliente: " + f.cliente);
                pw.println("Fecha: " + f.fecha);
                pw.println("Monto: $" + f.monto);
                pw.println(); // Línea en blanco para separar facturas
            }
            JOptionPane.showMessageDialog(this, "Facturas guardadas en 'facturas.txt'.");

            // Abrir el archivo automáticamente (opcional)
            Desktop.getDesktop().open(new File("facturas.txt"));

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar archivo.");
            e.printStackTrace();
        }
    }

    // Método principal
    public static void main(String[] args) {
        new SistemaFacturacion();
    }
}
