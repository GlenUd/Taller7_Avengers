import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.ArrayList;

public class Ventana extends JFrame {

    private JPanel Principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtMision;
    private JComboBox cboPeligro;
    private JTextField txtPago;
    private JButton btnCalcular;
    private JList list1;
    private JButton ORDENARPORNIVELButton;
    private JComboBox comboBox1;
    private JButton btnBusacar;
    private JList lstBusqueda;
    private JButton ORDENARPORIDButton;
    private JButton ORDENARPORCOSTOButton;


    private Registro registro = new Registro();
    private DefaultListModel<String> modeloLista = new DefaultListModel<>();
    private DefaultListModel<String> modeloBusqueda = new DefaultListModel<>();

    public Ventana() {
        setContentPane(Principal);
        setTitle("Rol de Misiones Avengers");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        list1.setModel(modeloLista);
        lstBusqueda.setModel(modeloBusqueda);

        btnCalcular.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarAvenger();
            }
        });

        ORDENARPORIDButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorID();
            }
        });

        ORDENARPORNIVELButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorNivel();
            }
        });

        ORDENARPORCOSTOButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ordenarPorCosto();
            }
        });

        btnBusacar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarAvenger();
            }
        });
    }

    private void registrarAvenger() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String nombre = txtNombre.getText().trim();
            String mision = txtMision.getText().trim();
            int peligro = Integer.parseInt(cboPeligro.getSelectedItem().toString());
            double pago = Double.parseDouble(txtPago.getText().trim());

            if (nombre.isEmpty() || mision.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nombre y misión son obligatorios.");
                return;
            }

            Avenger a = new Avenger(id, nombre, mision, peligro, pago);

            if (registro.existeId(id)) {
                registro.modificar(a);
                JOptionPane.showMessageDialog(this, "Datos modificados correctamente.");
            } else {
                registro.registrar(a);
                JOptionPane.showMessageDialog(this, "Avenger registrado.");
            }

            actualizarLista();
            modeloBusqueda.clear();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "ID, Nivel de Peligro y Pago deben ser numéricos.",
                    "Error de datos", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error en los datos ingresados: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void ordenarPorID() {
        List<Avenger> original = registro.obtenerTodos();
        List<Avenger> lista = new ArrayList<Avenger>(original);
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                Avenger a1 = lista.get(j);
                Avenger a2 = lista.get(j + 1);
                if (a1.getId() > a2.getId()) {
                    lista.set(j, a2);
                    lista.set(j + 1, a1);
                }
            }
        }

        mostrarLista(lista);
    }


    private void ordenarPorNivel() {
        List<Avenger> original = registro.obtenerTodos();
        List<Avenger> lista = new ArrayList<Avenger>(original);
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                Avenger a1 = lista.get(j);
                Avenger a2 = lista.get(j + 1);
                if (a1.getNivelPeligrosidad() > a2.getNivelPeligrosidad()) {
                    lista.set(j, a2);
                    lista.set(j + 1, a1);
                }
            }
        }

        mostrarLista(lista);
    }

    private void ordenarPorCosto() {
        List<Avenger> original = registro.obtenerTodos();
        List<Avenger> lista = new ArrayList<Avenger>(original);
        for (int i = 0; i < lista.size() - 1; i++) {
            for (int j = 0; j < lista.size() - 1 - i; j++) {
                Avenger a1 = lista.get(j);
                Avenger a2 = lista.get(j + 1);
                if (a1.getPagoMensual() > a2.getPagoMensual()) {
                    lista.set(j, a2);
                    lista.set(j + 1, a1);
                }
            }
        }

        mostrarLista(lista);
    }


    private void buscarAvenger() {
        String metodo = comboBox1.getSelectedItem().toString();
        List<Avenger> lista = registro.obtenerTodos();
        List<Avenger> encontrados = new ArrayList<Avenger>();
        if (metodo.equalsIgnoreCase("ID")) {
            String entrada = JOptionPane.showInputDialog(this, "Ingresa el ID a buscar:");
            if (entrada == null) {
                return;
            }
            try {
                int idBuscado = Integer.parseInt(entrada.trim());
                for (Avenger a : lista) {
                    if (a.getId() == idBuscado) {
                        encontrados.add(a);
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El ID debe ser numérico.");
                return;
            }
        } else if (metodo.equalsIgnoreCase("Nombre")) {
            String entrada = JOptionPane.showInputDialog(this, "Ingresa el nombre a buscar:");
            if (entrada == null) {
                return;
            }
            String nombreBuscado = entrada.trim().toLowerCase();
            for (Avenger a : lista) {
                if (a.getNombre().toLowerCase().contains(nombreBuscado)) {
                    encontrados.add(a);
                }
            }
        }

        if (encontrados.isEmpty()) {
            modeloBusqueda.clear();
            modeloBusqueda.addElement("No se encontraron resultados.");
        } else {
            mostrarListaBusqueda(encontrados);
        }
    }


    private void actualizarLista() {
        List<Avenger> lista = registro.obtenerTodos();
        mostrarLista(lista);
    }


    private void mostrarLista(List<Avenger> lista) {
        modeloLista.clear();

        for (Avenger a : lista) {
            modeloLista.addElement(
                    "ID: " + a.getId() +
                            " | Nombre: " + a.getNombre() +
                            " | Mision: " + a.getMision() +
                            " | Peligro: " + a.getNivelPeligrosidad() +
                            " | Pago: $" + String.format("%.2f", a.getPagoMensual()) +
                            " | Fondo: $" + String.format("%.2f", a.getAporteFondo()) +
                            " | Impuesto: $" + String.format("%.2f", a.getImpuestoAnual()) +
                            " | Neto: $" + String.format("%.2f", a.getPagoNetoMensual())
            );
        }
    }


    private void mostrarListaBusqueda(List<Avenger> lista) {
        modeloBusqueda.clear();

        for (Avenger a : lista) {
            modeloBusqueda.addElement(
                    "ID: " + a.getId() +
                            " | Nombre: " + a.getNombre() +
                            " | Mision: " + a.getMision() +
                            " | Peligro: " + a.getNivelPeligrosidad() +
                            " | Pago: $" + String.format("%.2f", a.getPagoMensual()) +
                            " | Fondo: $" + String.format("%.2f", a.getAporteFondo()) +
                            " | Impuesto: $" + String.format("%.2f", a.getImpuestoAnual()) +
                            " | Neto: $" + String.format("%.2f", a.getPagoNetoMensual())
            );
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Ventana v = new Ventana();
                v.setVisible(true);
            }
        });
    }
}
