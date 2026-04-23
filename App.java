// LP2-14 - 30/06
// Nome: Davi Emanuel Moreira Sollar

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class App extends JFrame {

    private JLabel jlabel[] = new JLabel[3];
    private JTextField jtext[] = new JTextField[3];
    private JButton jbutton[] = new JButton[4];

    public App() {
        FlowLayout layout = new FlowLayout();
        layout.setAlignment(FlowLayout.CENTER);

        JPanel fundo = (JPanel) this.getContentPane();
        fundo.setLayout(new BorderLayout());

        JPanel sul = new JPanel(layout);
        JPanel centro = new JPanel();
        centro.setLayout(
                new BoxLayout(centro, BoxLayout.Y_AXIS));

        jlabel[0] = new JLabel("Número");
        jlabel[1] = new JLabel("Matrícula");
        jlabel[2] = new JLabel("Nome");
        jtext[0] = new JTextField();
        jtext[1] = new JTextField();
        jtext[2] = new JTextField();
        jbutton[0] = new JButton("Create");
        jbutton[1] = new JButton("Read");
        jbutton[2] = new JButton("Update");
        jbutton[3] = new JButton("Delete");

        jlabel[0].setLabelFor(jtext[0]);
        jlabel[1].setLabelFor(jtext[1]);
        jlabel[2].setLabelFor(jtext[2]);

        centro.add(jlabel[0]);
        centro.add(jtext[0]);
        centro.add(jlabel[1]);
        centro.add(jtext[1]);
        centro.add(jlabel[2]);
        centro.add(jtext[2]);

        sul.add(jbutton[0]);
        sul.add(jbutton[1]);
        sul.add(jbutton[2]);
        sul.add(jbutton[3]);

        fundo.add(sul, BorderLayout.SOUTH);
        fundo.add(centro, BorderLayout.CENTER);

        ButtonHandler buttonHandler = new ButtonHandler();

        jbutton[0].addActionListener(buttonHandler);
        jbutton[1].addActionListener(buttonHandler);
        jbutton[2].addActionListener(buttonHandler);
        jbutton[3].addActionListener(buttonHandler);
    }

    private class ButtonHandler implements ActionListener {
        ArrayList<String> aux = new ArrayList<>();

        @Override
        public void actionPerformed(ActionEvent event) {
            JButton j = (JButton) event.getSource();
            ArrayList<String> terms = new ArrayList<>();
            CRUD crud = new CRUD("dados.csv");

            if (j.getText() == "Create") {
                for (int i = 0; i < jlabel.length; i++) {
                    terms.add(jtext[i].getText());
                    jtext[i].setText("");
                }
                crud.create(terms);
                JOptionPane.showMessageDialog(App.this,
                        "Registro criado com sucesso!", "Create", JOptionPane.INFORMATION_MESSAGE);
            } else if (j.getText() == "Read") {
                String result[] = crud.read(jtext[2].getText());

                for (int i = 0; i < jlabel.length; i++) {
                    jtext[i].setText(result[i]);
                    jtext[i].setEnabled(false);
                }

                for (int i = 0; i < jbutton.length; i++) {
                    if (jbutton[i].getText() != "Read") {
                        jbutton[i].setVisible(false);
                    } else {
                        jbutton[i].setText("Return");
                    }
                }

                JOptionPane.showMessageDialog(App.this,
                        "Registro encontrado com sucesso!", "Read", JOptionPane.INFORMATION_MESSAGE);
            } else if (j.getText() == "Update") {
                for (int i = 0; i < jlabel.length; i++) {
                    aux.add(jtext[i].getText());
                    jtext[i].setText("");
                }

                for (int i = 0; i < jbutton.length; i++) {
                    if (jbutton[i].getText() == "Read") {
                        jbutton[i].setText("Return");
                    } else if (jbutton[i].getText() == "Update") {
                        jbutton[i].setText("Send");
                    } else {
                        jbutton[i].setVisible(false);
                    }
                }
            } else if (j.getText() == "Send") {
                for (int i = 0; i < jlabel.length; i++) {
                    terms.add(jtext[i].getText());
                    jtext[i].setText("");
                }
                aux.addAll(terms);
                crud.update(aux);

                for (int i = 0; i < jbutton.length; i++) {
                    jbutton[i].setVisible(true);
                }

                jbutton[0].setText("Create");
                jbutton[1].setText("Read");
                jbutton[2].setText("Update");
                jbutton[3].setText("Delete");

                JOptionPane.showMessageDialog(App.this,
                        "Registro alterado com sucesso!", "Update", JOptionPane.INFORMATION_MESSAGE);
            } else if (j.getText() == "Delete") {
                for (int i = 0; i < jlabel.length; i++) {
                    terms.add(jtext[i].getText());
                    jtext[i].setText("");
                }
                crud.delete(terms);
                JOptionPane.showMessageDialog(App.this,
                        "Registro deletado com sucesso!", "Delete", JOptionPane.INFORMATION_MESSAGE);
            } else if (j.getText() == "Return" || j.getText() == "Cancel") {
                for (int i = 0; i < jlabel.length; i++) {
                    jtext[i].setText("");
                    jtext[i].setEnabled(true);
                }

                for (int i = 0; i < jbutton.length; i++) {
                    jbutton[i].setVisible(true);
                }

                jbutton[0].setText("Create");
                jbutton[1].setText("Read");
                jbutton[2].setText("Update");
                jbutton[3].setText("Delete");
            }

        }

    }

    public static void main(String[] args) {
        App janela = new App();
        janela.setBounds(600, 300, 340, 200);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }

}
