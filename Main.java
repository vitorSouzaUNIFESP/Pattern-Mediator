import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// =======================
// Mediador
// =======================
interface Mediador {
    void enviarTexto(String texto, Janela origem);
}

// =======================
// Mediador Concreto
// =======================
class MediadorConcreto implements Mediador {

    private Janela janela1;
    private Janela janela2;

    public void setJanela1(Janela janela1) {
        this.janela1 = janela1;
    }

    public void setJanela2(Janela janela2) {
        this.janela2 = janela2;
    }

    @Override
    public void enviarTexto(String texto, Janela origem) {
        if (origem == janela1) {
            janela2.receberTexto(texto);
        } else {
            janela1.receberTexto(texto);
        }
    }
}


// Janela

class Janela extends JFrame {

    private JTextField campoEntrada;
    private JTextField campoSaida;
    private JButton botaoEnviar;

    private Mediador mediador;

    public Janela(String titulo, Mediador mediador) {
        super(titulo);

        this.mediador = mediador;

        configurarComponentes();
        configurarJanela();
    }

    private void configurarComponentes() {

        campoEntrada = new JTextField(20);
        campoSaida = new JTextField(20);
        campoSaida.setEditable(false);

        botaoEnviar = new JButton("Enviar");

        botaoEnviar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String texto = campoEntrada.getText();
                mediador.enviarTexto(texto, Janela.this);
            }
        });

        setLayout(new GridLayout(3, 1, 5, 5));

        add(campoEntrada);
        add(campoSaida);
        add(botaoEnviar);
    }

    private void configurarJanela() {
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public void receberTexto(String texto) {
        campoSaida.setText(texto);
    }
}


// Classe Principal

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            MediadorConcreto mediador = new MediadorConcreto();

            Janela janela1 = new Janela("Janela 1", mediador);
            Janela janela2 = new Janela("Janela 2", mediador);

            mediador.setJanela1(janela1);
            mediador.setJanela2(janela2);

            janela1.setLocation(200, 200);
            janela2.setLocation(550, 200);

            janela1.setVisible(true);
            janela2.setVisible(true);
        });
    }
}