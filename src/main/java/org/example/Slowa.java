package org.example;

import java.util.List;

public class Slowa {

    public String pierwszaPolowa(String tekst) {
        return tekst.substring(0, tekst.length() / 2);
    }

    public String drugaPolowa(String tekst) {
        return tekst.substring(tekst.length() / 2);
    }

    public char zleSpakowanyZnak(String tekst) {
        String pierwsza = pierwszaPolowa(tekst);
        String druga = drugaPolowa(tekst);

        for (int i = 0; i < pierwsza.length(); i++) {
            for (int j = 0; j < druga.length(); j++) {
                if (pierwsza.charAt(i) == druga.charAt(j)) {
                    return pierwsza.charAt(i);
                }
            }
        }

        return 0;
    }

    public int priorytet(char znak) {
        if (znak >= 'a' && znak <= 'z') {
            return znak - 'a' + 1;
        }
        return znak - 'A' + 27;
    }

    public int sumaPriorytetow(List<String> linie) {
        int suma = 0;
        for (String tekst : linie) {
            char zly = zleSpakowanyZnak(tekst);
            suma += priorytet(zly);
        }
        return suma;
    }
}
