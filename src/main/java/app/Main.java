package app;

import controller.EmberController;
import model.Ember;
import view.EmberGUI;

import javax.swing.*;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new EmberGUI().setVisible(true);
        });


        EmberController controller = new EmberController();

        List<Ember> emberek = controller.beolvas("szoveg.txt");
        System.out.println("1. feladat: a fájl beolvasva!");

        System.out.println("2. feladat: szavak száma: " + controller.beolvasottSzavakSzama(emberek));

        System.out.println("3. feladat: leghosszabb beolvasott szó: " + controller.leghosszabbBeolvasottSzo(emberek).getNev());

        System.out.println("4. feladat: Paraméterben megadott betű hányszor fordul elő?: " + controller.betuSzam(emberek,"Levente", 'e'));

        System.out.println("5. feladat: " + controller.elsoUtolsonKivulKeveres(emberek));
        //ITT VMIT ELRONTOTTAM BELEBONYOLODTAM

        System.out.print("6. feladat: különböző betűk: ");
        Set<Character> halmaz = controller.kulonbozoBetuk(emberek);
        boolean elso = true;
        for (char  c : halmaz) {
            if (!elso) System.out.print(", ");
            System.out.print(c);
            elso = false;

        }
        System.out.println("");
        System.out.print("7. feladat: ");
        String kiiras = "betűk száma: " +
                controller.betukSzamokkalKulcsErtekpar(emberek).entrySet().stream()
                .map(e -> e.getKey() + ":" + e.getValue())
                        .collect(Collectors.joining(", "));
        System.out.println(kiiras);
    }
}
