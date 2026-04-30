package controller;

import model.Ember;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class EmberController {

    /*

            BEOLVASÁS (1.-ES FELADAT)

     */

    public List<Ember> beolvas(String fajlnev) {
        List<Ember> emberek = new ArrayList<>();
        try {
            String sor = Files.readAllLines(Path.of(fajlnev)).get(0);
            String[] rekordok = sor.split(";");

            for (String rekord : rekordok) {
                String[] adatok = rekord.split(",");
                for (String nev : adatok) {
                    nev = nev.trim();
                    if (!nev.isEmpty()) {
                        emberek.add(new Ember(nev));
                    }
                }

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return emberek;
    }

    /*

            BEOLVASOTT SZAVAK SZÁMA (2.-ES FELADAT)

     */

    public int beolvasottSzavakSzama(List<Ember> lista) {
        return lista.size();
    }

    /*

            LEGHOSSZABB BEOLVASOTT SZÓ (3.-AS FELADAT)

     */

    public Ember leghosszabbBeolvasottSzo(List<Ember> lista) {
        Ember max = lista.get(0);

        for (Ember e : lista) {
            if (e.getNev().length() > max.getNev().length()) {
                max = e;
            }
        }

        return max;
    }

    /*

            PARAMÉTERBEN MEGADOTT SZÓBAN EGY BETŰ HÁNYSZOR FORDUL ELŐ (4.-ES FELADAT)

     */
    public int betuSzam(List<Ember> lista, String szo, char betu) {
        int db = 0;
        for (int i = 0; i < szo.length(); i++) {
            if (szo.charAt(i) == betu) {
                db++;
            }
        }

        return db;
    }

    /*

            BETŰKEVERŐ (5.-ÖS FELADAT)

     */

    public List<String> elsoUtolsonKivulKeveres(List<Ember> lista) {
        List<String> eredmeny = new ArrayList<>();
        for (Ember e : lista) {

            String szo = e.getNev();
            if (szo.length() <= 3) {
                eredmeny.add(szo);
            }
            char elso = szo.charAt(0);
            char utolso = szo.charAt(szo.length() -1);

            List<Character> kozep = new ArrayList<>();
            for (int i = 0; i < szo.length() -1; i++) {
                kozep.add(szo.charAt(i));
            }

            Collections.shuffle(kozep);

            StringBuilder sb = new StringBuilder();
            sb.append(elso);

            for (char c : kozep) {
                sb.append(c);
            }

            sb.append(utolso);

            eredmeny.add(sb.toString());
        }

        return eredmeny;
    }

    /*

            HÁNY SZÓ VAN ÖSSZESEN? (6.-ÖS FELADAT)

     */

    public Set<Character> kulonbozoBetuk(List<Ember> lista) {

        Set<Character> betuk = new TreeSet<>();

        for (Ember e : lista) {

            String szoveg = e.getNev();

            if (szoveg != null) {
                for (int i = 0; i < szoveg.length(); i++) {
                    betuk.add(szoveg.charAt(i));
                }
            }

        }
        return  betuk;
    }

    public Map<Character, Integer> betukSzamokkalKulcsErtekpar(List<Ember> lista) {
        Map<Character, Integer> map = new TreeMap<>();

        for (Ember e : lista) {
            String szoveg = e.getNev();

            if (szoveg != null) {
                for (int i = 0; i < szoveg.length(); i++) {
                    char c = Character.toLowerCase(szoveg.charAt(i));
                    map.put(c, map.getOrDefault(c, 0) +1);
                }
            }
        }
        return  map;
    }





}
