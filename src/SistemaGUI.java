import javax.swing.*;
import java.awt.event.*;

public class SistemaGUI extends JFrame {
    private JButton crearFiguraButton;
    private JTextArea textListaFiguras;
    private JPanel contenedor;
    private JComboBox cbTipoFigura;

    private String tipoFigura;

    public SistemaGUI() {

        setContentPane(contenedor);
        DialogoCrearFiguras df = new DialogoCrearFiguras();
        crearFiguraButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                    df.setDialog(tipoFigura);
            }
        });
        cbTipoFigura.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                System.out.println(e.getItem().toString());
                tipoFigura = e.getItem().toString();
            }
        });
        cbTipoFigura.addComponentListener(new ComponentAdapter() {
        });
    }
}
