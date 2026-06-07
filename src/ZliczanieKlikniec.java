import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ZliczanieKlikniec {

    private int licznik = 0;
    private JLabel etykieta;

    public ZliczanieKlikniec() {
        JFrame ramka = new JFrame("Zliczanie kliknięć");
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelGlowny = new JPanel();
        etykieta = new JLabel(String.format("Liczba kliknięć: %d", licznik));
        JButton przycisk = new JButton("Kliknij mnie");
        przycisk.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                licznik++;
//               etykieta.setText("Liczba kliknięć: " + licznik);
                etykieta.setText(String.format("Liczba kliknięć: %d", licznik));
            }
        });
        panelGlowny.add(etykieta);
        panelGlowny.add(przycisk);
        ramka.add(panelGlowny);
        ramka.pack();
        ramka.setVisible(true);
    }

    public static void main(String[] args) {
//        ZliczanieKlikniec licznikKlikniec = new ZliczanieKlikniec();
        new ZliczanieKlikniec();
    }
}