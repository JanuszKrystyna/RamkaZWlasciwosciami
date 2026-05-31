import javax.swing.*;
import java.awt.*;

public class RamkaZWlasciwosciami {
    public static void main(String[] args) {
        JFrame ramka = new JFrame();
        // Ustawienie tytułu
        ramka.setTitle("Aplikacja z ustawionymi właściwościami");
        // Ustawienie minimalnej wielkości okna (wymaga importu java.awt.Dimension)
        ramka.setMinimumSize(new Dimension(500, 200));
        // Ustawienie koloru tła (dla Content Pane)
        ramka.getContentPane().setBackground(Color.LIGHT_GRAY);
        //definicja koloru tła
        Color kolorTla = new Color(10,250,10);
        //Użycie koloru tła
        ramka.getRootPane().setBackground(kolorTla);
        // Zakaz zmiany rozmiaru przez użytkownika
//        ramka.setResizable(false);
        // Ustawienie położenia okna na środku ekranu
        ramka.setLocationRelativeTo(null);
        // Ustawienie operacji zamykania
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Wymuszenie ustalenia ostatecznego rozmiaru (jeśli nie użyto setSize)
        ramka.pack();
        // Ustawienie widoczności
        ramka.setVisible(true);
    }
}