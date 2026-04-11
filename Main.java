import javax.swing.*;
import java.awt.*; // Import necessário para o Layout
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Removi o 'public' para funcionar no mesmo arquivo que a classe Main
class TelaSoma {
    private JPanel panel1;
    private JTextField txtN1;
    private JTextField txtN2;
    private JButton btnSoma;
    private JLabel lblSoma;

    public TelaSoma() {
        // --- INICIALIZAÇÃO MANUAL (Substituindo o $$$setupUI$$$) ---
        panel1 = new JPanel();
        txtN1 = new JTextField(10);
        txtN2 = new JTextField(10);
        btnSoma = new JButton("Somar");
        lblSoma = new JLabel("Resultado");

        panel1.add(new JLabel("N1:"));
        panel1.add(txtN1);
        panel1.add(new JLabel("N2:"));
        panel1.add(txtN2);
        panel1.add(btnSoma);
        panel1.add(lblSoma);
        // ----------------------------------------------------------

        JFrame frame = new JFrame("Soma");
        frame.setContentPane(panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);

        btnSoma.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int n1 = Integer.parseInt(txtN1.getText());
                    int n2 = Integer.parseInt(txtN2.getText());
                    int soma = n1 + n2;
                    lblSoma.setText(Integer.toString(soma));
                } catch (NumberFormatException ex) {
                    lblSoma.setText("Digite apenas números!");
                }
            }
        });
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}

public class Main {
    public static void main(String[] args) {
        // É boa prática iniciar Swing dentro da Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new TelaSoma());
    }
}