import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ventana {
    private JPanel principal;
    private JButton btnAtender;
    private JButton btnAgregar;
    private JTextArea txtListado;
    private JSpinner spiPrioridad;
    private JTextField txtNombre;
    private JTextField txtSintomas;
    Clinica cl=new Clinica();

    public Ventana() {
        SpinnerNumberModel snm = new SpinnerNumberModel(50,1,100,2);
        spiPrioridad.setModel(snm);
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int p = Integer.parseInt(spiPrioridad.getValue().toString());
                String nombre = txtNombre.getText();
                String sintomas = txtSintomas.getText();
                Paciente pa = new Paciente(p, nombre, sintomas);
                cl.acolar(pa);
                llenarTextArea();
            }
        });
        btnAtender.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Paciente eliminar = cl.desencolar();
                    JOptionPane.showMessageDialog(null,"Elemento atendido" + eliminar);
                    llenarTextArea();
                } catch (Exception ex) {
                  JOptionPane.showMessageDialog(null,
                          ex.getMessage());
                }
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public void llenarTextArea(){
        txtListado.setText("");
        ArrayList<Paciente> lista = cl.listarPacientes();
        //Collections.sort(lista);
        for (Paciente pacientes: lista){
            txtListado.append(pacientes.toString());
        }
    }
}
